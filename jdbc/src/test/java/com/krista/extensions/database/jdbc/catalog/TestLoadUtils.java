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

package com.krista.extensions.database.jdbc.catalog;

import com.krista.extensions.database.jdbc.excel.XlsReader;
import com.krista.extensions.database.jdbc.model.ExcelRow;
import com.krista.extensions.database.jdbc.model.LoadResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TestLoadUtils {

    private static final Logger logger = LoggerFactory.getLogger(TestLoadUtils.class);

    private static final String XLS_SAMPLE_1 = "open_orders_25-06-23.xls";
    private static final String XLS_SAMPLE_3 = "open_orders_25_07_08.xls";
    private static final Map<Integer, String> XLS_SAMPLE_1_MAPPING = new HashMap<>();
    private static final String XLS_SAMPLE_2 = "stock_status_report.xls";
    private static final Map<Integer, String> XLS_SAMPLE_2_MAPPING = new HashMap<>();

    static {
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(0, "Branch", 1, "order_no", 2, "order_type", 3, "line_no", 4, "customer_no", 5, "customer_name", 6, "customer_po", 7, "blanket_order", 8, "blanket_line_no", 9, "ship_to"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(10, "ship_to_name", 11, "city", 12, "state", 13, "order_date", 14, "request_date", 15, "request_date_fiscal_year", 16, "request_date_period", 17, "expected_rts_date", 18, "expected_rts_fiscal_year", 19, "expected_rts_period"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(20, "org_expected_rts", 21, "promised_date", 22, "part", 23, "description", 24, "customer_part", 25, "order_quantity", 26, "uom", 27, "order_quantity_primary", 28, "uom_primary", 29, "open_quantity"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(30, "backorder", 31, "backorder_quantity", 32, "external_value_backorder", 33, "shipped_quantity", 34, "pallet_count", 35, "location", 36, "lot_no", 37, "unit_price", 38, "pricing_uom", 39, "external_value"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(40, "next_job_no", 41, "next_job_start_date", 42, "next_job_open_quantity", 43, "next_job_completed_quantity", 44, "next_job_status", 45, "job_notes", 46, "next_sub_job_start_date", 47, "aging_cat_1", 48, "aging_cat_2", 49, "aging_cat_3"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(50, "aging_cat_4", 51, "aging_cat_5", 52, "aging_cat_6", 53, "current_customer_request_date", 54, "original_customer_request_date", 55, "expected_rts_date_2", 56, "promise_date_2", 57, "price_effective_date", 58, "canel_date", 59, "order_quantity_site"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(60, "backorder_quantity_site", 61, "open_quantity_hours_to_produce", 62, "order_quantity_alt", 63, "backorder_quantity_alt", 64, "shipped_quantity_alt", 65, "uom_alt", 66, "convesion_factor_site", 67, "open_quantity_site", 68, "backorder", 69, "pick_number"));
        XLS_SAMPLE_1_MAPPING.putAll(Map.of(70, "manufacturing_effective_days", 71, "order_line_references", 72, "npi_indicator"));

        XLS_SAMPLE_2_MAPPING.putAll(Map.of(0, "branch", 1, "branch_des", 2, "part_num", 3, "description", 4, "g_l_class", 5, "prod_type", 6, "prod_sub_type", 7, "cust_sup_owned", 8, "brand_owner", 9, "primary_uom"));
        XLS_SAMPLE_2_MAPPING.putAll(Map.of(10, "qty_on_hand", 11, "qty_on_hold", 12, "so_commitment", 13, "wo_commitment", 14, "qty_inspect_transit", 15, "qty_available", 16, "std_cost", 17, "curr_code", 18, "ext_value", 19, "qty_po"));
        XLS_SAMPLE_2_MAPPING.putAll(Map.of(20, "qty_wo", 21, "location", 22, "lot", 23, "hold_code", 24, "supplier_lot_num", 25, "memo_lot_1", 26, "memo_lot_2", 27, "memo_lot_3", 28, "based_on_date", 29, "lot_effective_date"));
        XLS_SAMPLE_2_MAPPING.putAll(Map.of(30, "lot_expiry_date", 31, "last_receipt_prod_date", 32, "fg_using_component", 33, "qty_on_hand_alt", 34, "qty_on_hold_alt", 35, "qty_avail_alt", 36, "uom_alt", 37, "pallet_count", 38, "cust_vendor_part_num", 39, "legacy_item_num"));
        XLS_SAMPLE_2_MAPPING.putAll(Map.of(40, "stack_limit", 41, "flammable", 42, "last_activity", 43, "fg_work_order", 44, "supplier_manufacturer_date"));
    }


    @Test
    public void testOpenOrder1() throws Exception {

        final LoadResult result = this.testXlsFile(XLS_SAMPLE_1, "Sheet1", 6, XLS_SAMPLE_1_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(429, result.getTotalRecords());


    }

    @Test
    public void testOpenOrder1WithFormulas() throws Exception {

        final LoadResult result = this.testXlsFileWithFormuals(XLS_SAMPLE_1, "Sheet1", 6, XLS_SAMPLE_1_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(429, result.getTotalRecords());


    }

    @Test
    public void testOpenOrder2WithFormulas() throws Exception {

        final LoadResult result = this.testXlsFileWithFormuals(XLS_SAMPLE_3, "Sheet1", 6, XLS_SAMPLE_1_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(400, result.getTotalRecords());


    }

    @Test
    public void testOpenOrder2() throws Exception {

        final LoadResult result = this.testXlsFile(XLS_SAMPLE_3, "Sheet1", 6, XLS_SAMPLE_1_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(400, result.getTotalRecords());

    }

    @Test
    public void testStockStatus() throws Exception {

        final LoadResult result = this.testXlsFile(XLS_SAMPLE_2, "Detail", 1, XLS_SAMPLE_2_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(4075, result.getTotalRecords());

    }

    @Test
    public void testStockStatusWithFormulas() throws Exception {

        final LoadResult result = this.testXlsFileWithFormuals(XLS_SAMPLE_2, "Detail", 1, XLS_SAMPLE_2_MAPPING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(4075, result.getTotalRecords());

    }

    public LoadResult testXlsFile(final String filename,
                                  final String sheetName,
                                  final int skip, Map<Integer, String> mapping) throws Exception {

        logger.debug("Testing with file: {}", filename);

        URL resource = getClass().getClassLoader().getResource(filename);
        Assertions.assertNotNull(resource);

        logger.debug("Got Resource url: {}", resource);

        Path path = Paths.get(resource.toURI());

        final LoadResult result = new LoadResult(UUID.randomUUID().toString());

        LoadAreaUtils.processXlsFile(path.toFile(), sheetName, mapping, skip, new XlsReader.ChunkCallback() {
            @Override
            public void handleChunk(List<ExcelRow> rows) {
                logger.debug("Adding {} rows to result", rows.size());
                logger.debug("First Row: {}", rows.stream().findFirst().get().getRowNumber());
                result.addTotalRecords(rows.size());
                for (final ExcelRow excelRow : rows) {
                    for (final String colName : excelRow.getColumnNames()) {
                        Assertions.assertTrue(mapping.containsValue(colName), String.format("Col %s was not found in mapping on row %d", colName, excelRow.getRowNumber()));
                    }
                }
            }
        }, 1000);


        return result;
    }


    public LoadResult testXlsFileWithFormuals(final String filename,
                                              final String sheetName,
                                              final int skip, Map<Integer, String> mapping) throws Exception {

        logger.debug("Testing parsing with formulas using file: {}", filename);

        URL resource = getClass().getClassLoader().getResource(filename);
        Assertions.assertNotNull(resource);

        logger.debug("Got Resource url: {}", resource);

        Path path = Paths.get(resource.toURI());

        final LoadResult result = new LoadResult(UUID.randomUUID().toString());

        LoadAreaUtils.processXlsFileWithFormulas(path.toFile(), sheetName, mapping, skip, new XlsReader.ChunkCallback() {
            @Override
            public void handleChunk(List<ExcelRow> rows) {
                logger.debug("Adding {} rows to result", rows.size());
                logger.debug("First Row: {}", rows.stream().findFirst().get().getRowNumber());
                result.addTotalRecords(rows.size());
                for (final ExcelRow excelRow : rows) {
                    for (final String colName : excelRow.getColumnNames()) {
                        Assertions.assertTrue(mapping.containsValue(colName), String.format("Col %s was not found in mapping on row %d", colName, excelRow.getRowNumber()));
                    }
                }
            }
        }, 1000);


        return result;
    }


}
