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

package com.krista.extensions.database.jdbc.service;

import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Singleton;
import java.util.*;

/**
 * Service class to handle column mapping configurations for different Excel sheet types.
 * This service provides mapping configurations for various sheet formats like Stock Status, SCM Report, and CRP.
 */
@Service
@Singleton
public class MappingService {

    private static final Logger logger = LoggerFactory.getLogger(MappingService.class);

    /**
     * Get column mapping based on the sheet type
     *
     * @param sheetName The name of the sheet type ("Stock Status", "SCM Report", or "CRP")
     * @return List of mapping entries with Excel Column Index, Table Column Name, and Data Type
     * @throws IllegalArgumentException if sheet name is not supported
     */
    public List<Map<String, Object>> getMappingForSheet(String sheetName) {
        if (sheetName == null || sheetName.trim().isEmpty()) {
            throw new IllegalArgumentException("Sheet name is required");
        }

        logger.info("Getting mapping for sheet: {}", sheetName);

        switch (sheetName.trim()) {
            case "Stock Status":
                return getStockStatusMapping();
            case "SCM Report":
                return getSCMReportMapping();
            case "CRP":
                return getCRPMapping();
            default:
                throw new IllegalArgumentException("Unsupported sheet type: " + sheetName +
                        ". Supported types are: Stock Status, SCM Report, CRP");
        }
    }

    /**
     * Retrieves the mapping configuration for Stock Status sheet.
     * Provides a complete mapping for all 43 columns (A to AQ) with data types.
     *
     * @return list of mapping entries for Stock Status columns
     */
    private List<Map<String, Object>> getStockStatusMapping() {
        logger.debug("Creating Stock Status mapping configuration");

        List<Map<String, Object>> mappingData = new ArrayList<>();

        // Add all 43 column mappings based on the Excel structure with data types
        mappingData.add(createMappingEntry("A", "branch", "INT"));
        mappingData.add(createMappingEntry("B", "branch_des", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("C", "part_num", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("D", "description", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("E", "g_l_class", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("F", "prod_type", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("G", "prod_sub_type", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("H", "cust_sup_owned", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("I", "brand_owner", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("J", "primary_uom", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("K", "qty_on_hand", "DECIMAL"));
        mappingData.add(createMappingEntry("L", "qty_on_hold", "DECIMAL"));
        mappingData.add(createMappingEntry("M", "so_commitment", "DECIMAL"));
        mappingData.add(createMappingEntry("N", "wo_commitment", "DECIMAL"));
        mappingData.add(createMappingEntry("O", "qty_inspect_transit", "DECIMAL"));
        mappingData.add(createMappingEntry("P", "qty_available", "DECIMAL"));
        mappingData.add(createMappingEntry("Q", "std_cost", "DECIMAL"));
        mappingData.add(createMappingEntry("R", "curr_code", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("S", "ext_value", "DECIMAL"));
        mappingData.add(createMappingEntry("T", "qty_po", "DECIMAL"));
        mappingData.add(createMappingEntry("U", "qty_wo", "DECIMAL"));
        mappingData.add(createMappingEntry("V", "location", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("W", "lot", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("X", "hold_code", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("Y", "supplier_lot_num", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("Z", "memo_lot_1", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("AA", "memo_lot_2", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("AB", "memo_lot_3", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("AC", "based_on_date", "DATE"));
        mappingData.add(createMappingEntry("AD", "lot_effective_date", "DATE"));
        mappingData.add(createMappingEntry("AE", "lot_expiry_date", "DATE"));
        mappingData.add(createMappingEntry("AF", "last_receipt_prod_date", "DATE"));
        mappingData.add(createMappingEntry("AG", "fg_using_component", "VARCHAR(2000)"));
        mappingData.add(createMappingEntry("AH", "qty_on_hand_alt", "DECIMAL"));
        mappingData.add(createMappingEntry("AI", "qty_on_hold_alt", "DECIMAL"));
        mappingData.add(createMappingEntry("AJ", "qty_avail_alt", "DECIMAL"));
        mappingData.add(createMappingEntry("AK", "uom_alt", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("AL", "pallet_count", "DECIMAL"));
        mappingData.add(createMappingEntry("AM", "cust_vendor_part_num", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("AN", "legacy_item_num", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("AO", "stack_limit", "DECIMAL"));
        mappingData.add(createMappingEntry("AP", "flammable", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("AQ", "last_activity", "DATE"));

        logger.debug("Created Stock Status mapping with {} columns", mappingData.size());
        return mappingData;
    }

    /**
     * Retrieves the mapping configuration for SCM Report sheet.
     * Provides a complete mapping for all 85 columns (A to CG) with data types.
     *
     * @return list of mapping entries for SCM Report columns
     */
    private List<Map<String, Object>> getSCMReportMapping() {
        logger.debug("Creating SCM Report mapping configuration");

        List<Map<String, Object>> mappingData = new ArrayList<>();

        // Add all 85 column mappings based on the SCM Report structure with data types
        mappingData.add(createMappingEntry("A", "item", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("B", "peg", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("C", "s_n_d", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("D", "where_used", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("E", "item_cat", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("F", "legacy_item", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("G", "description", "VARCHAR(250)"));
        mappingData.add(createMappingEntry("H", "2nd_description", "VARCHAR(250)"));
        mappingData.add(createMappingEntry("I", "item_notes", "VARCHAR(250)"));
        mappingData.add(createMappingEntry("J", "default_buyer", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("K", "days_until_short", "INT"));
        mappingData.add(createMappingEntry("L", "lead_time", "INT"));
        mappingData.add(createMappingEntry("M", "uom", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("N", "late_delivery", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("O", "expedite_msgs", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("P", "past_due_msgs", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("Q", "cancel_msgs", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("R", "defer_msgs", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("S", "defer_msgs", "VARCHAR(50)"));  // Second defer_msgs as per your mapping
        mappingData.add(createMappingEntry("T", "on_hold", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("U", "expired", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("V", "expires_before_consumed", "VARCHAR(100)"));
        mappingData.add(createMappingEntry("W", "in_inspection", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("X", "other_holds", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("Y", "awaiting_results", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("Z", "reserved_inventory", "DECIMAL"));
        mappingData.add(createMappingEntry("AA", "possible_return", "DECIMAL"));
        mappingData.add(createMappingEntry("AB", "lot_not_effective", "DECIMAL"));
        mappingData.add(createMappingEntry("AC", "external_available", "INT"));
        mappingData.add(createMappingEntry("AD", "external_hold", "DECIMAL"));
        mappingData.add(createMappingEntry("AE", "external_expired", "DECIMAL"));
        mappingData.add(createMappingEntry("AF", "ext_not_effective", "DECIMAL"));
        mappingData.add(createMappingEntry("AG", "beginning_balance", "DECIMAL"));

        // Daily shortage columns (30 days)
        mappingData.add(createMappingEntry("AH", "curr_shortage_daily1", "DECIMAL"));
        mappingData.add(createMappingEntry("AI", "curr_shortage_daily2", "DECIMAL"));
        mappingData.add(createMappingEntry("AJ", "curr_shortage_daily3", "DECIMAL"));
        mappingData.add(createMappingEntry("AK", "curr_shortage_daily4", "DECIMAL"));
        mappingData.add(createMappingEntry("AL", "curr_shortage_daily5", "DECIMAL"));
        mappingData.add(createMappingEntry("AM", "curr_shortage_daily6", "DECIMAL"));
        mappingData.add(createMappingEntry("AN", "curr_shortage_daily7", "DECIMAL"));
        mappingData.add(createMappingEntry("AO", "curr_shortage_daily8", "DECIMAL"));
        mappingData.add(createMappingEntry("AP", "curr_shortage_daily9", "DECIMAL"));
        mappingData.add(createMappingEntry("AQ", "curr_shortage_daily10", "DECIMAL"));
        mappingData.add(createMappingEntry("AR", "curr_shortage_daily11", "DECIMAL"));
        mappingData.add(createMappingEntry("AS", "curr_shortage_daily12", "DECIMAL"));
        mappingData.add(createMappingEntry("AT", "curr_shortage_daily13", "DECIMAL"));
        mappingData.add(createMappingEntry("AU", "curr_shortage_daily14", "DECIMAL"));
        mappingData.add(createMappingEntry("AV", "curr_shortage_daily15", "DECIMAL"));
        mappingData.add(createMappingEntry("AW", "curr_shortage_daily16", "DECIMAL"));
        mappingData.add(createMappingEntry("AX", "curr_shortage_daily17", "DECIMAL"));
        mappingData.add(createMappingEntry("AY", "curr_shortage_daily18", "DECIMAL"));
        mappingData.add(createMappingEntry("AZ", "curr_shortage_daily19", "DECIMAL"));
        mappingData.add(createMappingEntry("BA", "curr_shortage_daily20", "DECIMAL"));
        mappingData.add(createMappingEntry("BB", "curr_shortage_daily21", "DECIMAL"));
        mappingData.add(createMappingEntry("BC", "curr_shortage_daily22", "DECIMAL"));
        mappingData.add(createMappingEntry("BD", "curr_shortage_daily23", "DECIMAL"));
        mappingData.add(createMappingEntry("BE", "curr_shortage_daily24", "DECIMAL"));
        mappingData.add(createMappingEntry("BF", "curr_shortage_daily25", "DECIMAL"));
        mappingData.add(createMappingEntry("BG", "curr_shortage_daily26", "DECIMAL"));
        mappingData.add(createMappingEntry("BH", "curr_shortage_daily27", "DECIMAL"));
        mappingData.add(createMappingEntry("BI", "curr_shortage_daily28", "DECIMAL"));
        mappingData.add(createMappingEntry("BJ", "curr_shortage_daily29", "DECIMAL"));
        mappingData.add(createMappingEntry("BK", "curr_shortage_daily30", "DECIMAL"));

        // Weekly shortage columns (10 weeks)
        mappingData.add(createMappingEntry("BL", "curr_shortage_weekly1", "DECIMAL"));
        mappingData.add(createMappingEntry("BM", "curr_shortage_weekly2", "DECIMAL"));
        mappingData.add(createMappingEntry("BN", "curr_shortage_weekly3", "DECIMAL"));
        mappingData.add(createMappingEntry("BO", "curr_shortage_weekly4", "DECIMAL"));
        mappingData.add(createMappingEntry("BP", "curr_shortage_weekly5", "DECIMAL"));
        mappingData.add(createMappingEntry("BQ", "curr_shortage_weekly6", "DECIMAL"));
        mappingData.add(createMappingEntry("BR", "curr_shortage_weekly7", "DECIMAL"));
        mappingData.add(createMappingEntry("BS", "curr_shortage_weekly8", "DECIMAL"));
        mappingData.add(createMappingEntry("BT", "curr_shortage_weekly9", "DECIMAL"));
        mappingData.add(createMappingEntry("BU", "curr_shortage_weekly10", "DECIMAL"));

        // Monthly shortage columns (10 months)
        mappingData.add(createMappingEntry("BV", "curr_shortage_monthly1", "DECIMAL"));
        mappingData.add(createMappingEntry("BW", "curr_shortage_monthly2", "DECIMAL"));
        mappingData.add(createMappingEntry("BX", "curr_shortage_monthly3", "DECIMAL"));
        mappingData.add(createMappingEntry("BY", "curr_shortage_monthly4", "DECIMAL"));
        mappingData.add(createMappingEntry("BZ", "curr_shortage_monthly5", "DECIMAL"));
        mappingData.add(createMappingEntry("CA", "curr_shortage_monthly6", "DECIMAL"));
        mappingData.add(createMappingEntry("CB", "curr_shortage_monthly7", "DECIMAL"));
        mappingData.add(createMappingEntry("CC", "curr_shortage_monthly8", "DECIMAL"));
        mappingData.add(createMappingEntry("CD", "curr_shortage_monthly9", "DECIMAL"));
        mappingData.add(createMappingEntry("CE", "curr_shortage_monthly10", "DECIMAL"));

        // Final summary columns
        mappingData.add(createMappingEntry("CF", "total_consumption", "DECIMAL"));
        mappingData.add(createMappingEntry("CG", "total_for_open_pos", "DECIMAL"));

        logger.debug("Created SCM Report mapping with {} columns (A to CG)", mappingData.size());
        return mappingData;
    }

    /**
     * Retrieves the mapping configuration for CRP (Contract Price) sheet.
     * Provides a complete mapping for all 23 columns (A to W) with data types.
     *
     * @return list of mapping entries for CRP columns
     */
    private List<Map<String, Object>> getCRPMapping() {
        logger.debug("Creating CRP mapping configuration");

        List<Map<String, Object>> mappingData = new ArrayList<>();

        // Add all 23 column mappings based on the CRP Detail table structure with data types
        mappingData.add(createMappingEntry("A", "document_number", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("B", "business_unit", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("C", "base_curr", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("D", "brand_name", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("E", "cust_ship_to_1", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("F", "cust_ship_to_2", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("G", "parten_item_1", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("H", "parten_item_2", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("I", "component_item", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("J", "component_description", "TEXT"));
        mappingData.add(createMappingEntry("K", "effecive_from", "DATE"));
        mappingData.add(createMappingEntry("L", "effecive_thru", "DATE"));
        mappingData.add(createMappingEntry("M", "contract_price_upload", "DECIMAL"));
        mappingData.add(createMappingEntry("N", "upload_currency", "VARCHAR(10)"));
        mappingData.add(createMappingEntry("O", "multiplier_exchange_rate", "INTEGER"));
        mappingData.add(createMappingEntry("P", "devisor_exchange_rate", "INTEGER"));
        mappingData.add(createMappingEntry("Q", "contract_description_1", "TEXT"));
        mappingData.add(createMappingEntry("R", "contract_description_2", "TEXT"));
        mappingData.add(createMappingEntry("S", "brand_1", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("T", "brand_2", "VARCHAR(255)"));
        mappingData.add(createMappingEntry("U", "cost_meth", "VARCHAR(50)"));
        mappingData.add(createMappingEntry("V", "bom_as_of_date", "DATE"));
        mappingData.add(createMappingEntry("W", "setup_by", "INTEGER"));

        logger.debug("Created CRP mapping with {} columns (A to W)", mappingData.size());
        return mappingData;
    }

    /**
     * Creates a mapping entry with Excel column, table column, and data type.
     *
     * @param excelColumn the Excel column letter (e.g., "A", "AA")
     * @param tableColumn the database table column name
     * @param dataType the SQL data type (e.g., "VARCHAR(255)", "DECIMAL")
     * @return a map containing the mapping entry
     */
    private Map<String, Object> createMappingEntry(String excelColumn, String tableColumn, String dataType) {
        Map<String, Object> entry = new HashMap<>();
        entry.put("Excel Column Index", excelColumn);
        entry.put("Table Column Name", tableColumn);
        entry.put("Data Type", dataType);
        return entry;
    }

    /**
     * Retrieves the list of supported sheet types.
     *
     * @return list of supported sheet type names
     */
    public List<String> getSupportedSheetTypes() {
        return Arrays.asList("Stock Status", "SCM Report", "CRP");
    }
}
