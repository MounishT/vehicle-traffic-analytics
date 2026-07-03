package com.vta.service.impl;

import com.vta.service.interfaces.ReportExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportExportServiceImpl implements ReportExportService {

    @Override
    public byte[] exportToPdf(String title, String[] headers, List<String[]> data) {
        return new byte[0];
    }

    @Override
    public byte[] exportToExcel(String title, String[] headers, List<String[]> data) {
        return new byte[0];
    }

    @Override
    public byte[] exportToCsv(String[] headers, List<String[]> data) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.join(",", headers)).append("\n");
        for (String[] row : data) {
            sb.append(String.join(",", row)).append("\n");
        }
        return sb.toString().getBytes();
    }
}
