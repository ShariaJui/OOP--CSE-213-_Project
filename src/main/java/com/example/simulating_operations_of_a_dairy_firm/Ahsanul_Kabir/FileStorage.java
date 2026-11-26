
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    private static final String DATA_FOLDER = "dairy_data";

    public static void saveRecords(String fileName, ArrayList<String> records) {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    public static ArrayList<String> loadRecords(String fileName) {

        ArrayList<String> records = new ArrayList<>();

        File file = new File(DATA_FOLDER, fileName);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                records.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }

        return records;
    }

    public static void appendRecord(String fileName, String record) {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {

            writer.write(record);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error adding record: " + e.getMessage());
        }
    }
}
