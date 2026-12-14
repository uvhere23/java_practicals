package com.vehicle;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarChallanApp {

    private static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    private static final String USER = "root";
    private static final String PASSWORD = "3323 ";

    private record ChallanRow(
            int vehicleId,
            String brand,
            int chasisNumber,
            int totalChallans,
            String category,
            BigDecimal categoryAmount,
            BigDecimal totalAmount,
            String owner,
            String contact
    ) {}

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                System.out.println("\n=== Vehicle Challan System ===");
                System.out.println("1. Display car_challan_details table");
                System.out.println("2. Exit");
                System.out.print("Enter your choice: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number (1 or 2).");
                    scanner.next();
                    continue;
                }

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        fetchAllChallans();
                        break;
                    case 2:
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1 or 2.");
                        break;
                }
            }
        }
    }

    public static void fetchAllChallans() {
        String selectSql = "SELECT * FROM car_challan_details";
        List<ChallanRow> rows = new ArrayList<>();

        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(selectSql);
                ResultSet rs = pstmt.executeQuery()
        ) {
            while (rs.next()) {
                rows.add(new ChallanRow(
                        rs.getInt("vehicle_id"),
                        rs.getString("brand"),
                        rs.getInt("chasis_number"),
                        rs.getInt("total_challans"),
                        rs.getString("challan_category"),
                        rs.getBigDecimal("challan_category_amount"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("vehicle_owner"),
                        rs.getString("vehicle_owner_contact")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            return;
        }

        if (rows.isEmpty()) {
            System.out.println("\nNo records found in car_challan_details.");
            return;
        }

        printChallanTable(rows);
    }

    private static void printChallanTable(List<ChallanRow> rows) {
        String[] headers = {
                "ID", "Brand", "Chassis", "Challans",
                "Category", "Cat. Amt", "Total Amt", "Owner", "Contact"
        };

        List<String[]> data = new ArrayList<>(rows.size());
        for (ChallanRow r : rows) {
            data.add(new String[]{
                    String.valueOf(r.vehicleId()),
                    safe(r.brand()),
                    String.valueOf(r.chasisNumber()),
                    String.valueOf(r.totalChallans()),
                    safe(r.category()),
                    r.categoryAmount() != null ? r.categoryAmount().toPlainString() : "",
                    r.totalAmount() != null ? r.totalAmount().toPlainString() : "",
                    safe(r.owner()),
                    safe(r.contact())
            });
        }

        int[] widths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }
        for (String[] row : data) {
            for (int i = 0; i < row.length; i++) {
                if (row[i].length() > widths[i]) {
                    widths[i] = row[i].length();
                }
            }
        }

        String border = buildBorder(widths);

        System.out.println();
        System.out.println(border);
        System.out.println(formatRow(headers, widths));
        System.out.println(border);
        for (String[] row : data) {
            System.out.println(formatRow(row, widths));
        }
        System.out.println(border);
    }

    private static String buildBorder(int[] widths) {
        StringBuilder sb = new StringBuilder("+");
        for (int w : widths) {
            sb.append("-".repeat(w + 2)).append("+");
        }
        return sb.toString();
    }

    private static String formatRow(String[] values, int[] widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < values.length; i++) {
            sb.append(" ").append(padRight(values[i], widths[i])).append(" |");
        }
        return sb.toString();
    }

    private static String padRight(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        return text + " ".repeat(width - text.length());
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}