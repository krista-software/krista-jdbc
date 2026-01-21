/*
 * Jdbc Extension for Krista
 * Copyright (C) 2025 Krista Software
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>. 
 */

package com.krista.extensions.database.jdbc.utils;

import app.krista.model.base.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Utility class to extract JAR files from ZIP archives
 */
public class ZipJarExtractor {
    private static final Logger log = LoggerFactory.getLogger(ZipJarExtractor.class);

    /**
     * Extract the first JAR file found in a ZIP archive to a temporary location
     *
     * @param zipFile     The ZIP file containing the JAR
     * @param mediaClient The media client to convert Krista File to java.io.File
     * @return Path to the extracted JAR file
     * @throws Exception if extraction fails
     */
    public static java.io.File extractJarFromZip(File zipFile, Object mediaClient) throws Exception {
        log.info("Extracting JAR file from ZIP: {}", zipFile.getFileName());

        // Convert Krista File to java.io.File
        java.io.File localZipFile;

        try {
            // Use reflection to call mediaClient.toJavaFile(zipFile)
            localZipFile = (java.io.File) mediaClient.getClass()
                    .getMethod("toJavaFile", File.class)
                    .invoke(mediaClient, zipFile);
        } catch (Exception e) {
            throw new Exception("Failed to convert ZIP file to local file: " + e.getMessage(), e);
        }

        if (localZipFile == null || !localZipFile.exists()) {
            throw new Exception("ZIP file not found or not accessible: " + zipFile.getFileName());
        }

        // Create temporary directory for extraction
        Path tempDir = Files.createTempDirectory("jdbc_driver_");
        log.debug("Created temporary directory: {}", tempDir);

        try (FileInputStream fis = new FileInputStream(localZipFile);
             ZipInputStream zis = new ZipInputStream(fis)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                String entryName = entry.getName();

                // Look for JAR files (skip directories and non-JAR files)
                if (!entry.isDirectory() && entryName.toLowerCase().endsWith(".jar")) {
                    log.info("Found JAR file in ZIP: {}", entryName);

                    // Extract the JAR file to temporary location
                    String jarFileName = Paths.get(entryName).getFileName().toString();
                    Path jarPath = tempDir.resolve(jarFileName);

                    try (FileOutputStream fos = new FileOutputStream(jarPath.toFile())) {
                        byte[] buffer = new byte[8192];
                        int bytesRead;
                        while ((bytesRead = zis.read(buffer)) != -1) {
                            fos.write(buffer, 0, bytesRead);
                        }
                    }

                    log.info("Extracted JAR file to: {}", jarPath);

                    // Return the extracted JAR file
                    java.io.File extractedJar = jarPath.toFile();
                    if (extractedJar.exists() && extractedJar.length() > 0) {
                        return extractedJar;
                    } else {
                        throw new Exception("Extracted JAR file is empty or corrupted: " + jarPath);
                    }
                }
                zis.closeEntry();
            }
        }

        throw new Exception("No JAR file found in the uploaded ZIP archive: " + zipFile.getFileName());
    }

    /**
     * Check if a file is a ZIP file based on its extension
     */
    public static boolean isZipFile(File file) {
        if (file == null || file.getFileName() == null) {
            return false;
        }
        String fileName = file.getFileName().toLowerCase();
        return fileName.endsWith(".zip");
    }

    /**
     * Check if a java.io.File is a ZIP file based on its extension
     */
    public static boolean isZipFile(java.io.File file) {
        if (file == null || file.getName() == null) {
            return false;
        }
        String fileName = file.getName().toLowerCase();
        return fileName.endsWith(".zip");
    }

    /**
     * Get a descriptive name for the extracted JAR file
     */
    public static String getExtractedJarDescription(File originalZipFile, java.io.File extractedJar) {
        return String.format("Extracted from %s: %s",
                originalZipFile.getFileName(),
                extractedJar.getName());
    }
}
