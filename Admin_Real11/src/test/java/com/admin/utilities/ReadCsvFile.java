package com.admin.utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class ReadCsvFile {

    public static List<List<String>> readCSV(String fileName) {
        List<List<String>> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Split the line by comma and add to list
                String[] values = line.split(",");
                List<String> row = new ArrayList<>();
                for (String val : values) {
                    row.add(val.trim());
                }
                data.add(row);
            }
        } catch (Exception e) {
            // You can add better error handling here
        }

        return data;
    }

    public static String getCellValue(String fileName, int rowNo, int cellNo) {
        List<List<String>> data = readCSV(fileName);

        try {
            return data.get(rowNo).get(cellNo);
        } catch (Exception e) {
            return "";
        }
    }

    public static int getRowCount(String fileName) {
        List<List<String>> data = readCSV(fileName);
        return data.size();
    }

    public static int getColCount(String fileName) {
        List<List<String>> data = readCSV(fileName);
        return data.isEmpty() ? 0 : data.get(0).size();
    }
}
