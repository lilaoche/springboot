package com.example.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;

public class ExcelUtil {
    /**
     * 导出Excel
     */
    public static <T> void exportExcel(HttpServletResponse response, String fileName,
                                       String[] headers, String[] columns, List<T> dataList) throws IOException {
        // 创建工作簿
        Workbook workbook = new XSSFWorkbook();
        // 创建工作表
        Sheet sheet = workbook.createSheet("角色数据");

        // 创建表头
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }

        // 填充数据
        for (int i = 0; i < dataList.size(); i++) {
            Row dataRow = sheet.createRow(i + 1);
            T data = dataList.get(i);
            try {
                for (int j = 0; j < columns.length; j++) {
                    // 使用反射获取字段值
                    java.lang.reflect.Field field = data.getClass().getDeclaredField(columns[j]);
                    field.setAccessible(true);
                    Object value = field.get(data);
                    Cell cell = dataRow.createCell(j);
                    cell.setCellValue(value != null ? value.toString() : "");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition",
                "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8") + ".xlsx");

        // 输出文件
        OutputStream os = response.getOutputStream();
        workbook.write(os);
        os.flush();
        os.close();
        workbook.close();
    }
}