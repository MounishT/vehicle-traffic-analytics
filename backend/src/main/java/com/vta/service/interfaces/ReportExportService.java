package com.vta.service.interfaces;

import com.vta.enums.ReportFormat;

import java.util.List;
import java.util.Map;

public interface ReportExportService {
    byte[] exportToPdf(String title, String[] headers, List<String[]> data);
    byte[] exportToExcel(String title, String[] headers, List<String[]> data);
    byte[] exportToCsv(String[] headers, List<String[]> data);
}
