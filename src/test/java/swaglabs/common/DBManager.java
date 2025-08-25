package swaglabs.common;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBManager {

    private static Connection conn;

    public static void initDB() {
        try {
        	Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://localhost:5432/SwagLabs"; 
            String user = "postgres";  
            String password = "1234";  

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to PostgreSQL");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Insert into valid_login (variables passed in)
    public static void insertValidLogin(String username, String password) {
        try {
            String sql = "INSERT INTO valid_login (username, password) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into valid_login: " + username);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Insert into invalid_login (variables passed in)
    public static void insertInvalidLogin(String username, String password) {
        try {
            String sql = "INSERT INTO invalid_login (username, password) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into invalid_login: " + username);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Insert into test_details (variables passed in)
    public static void insertTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public static void insertSidebarTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO sidebar_test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void insertInventoryPageTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO inventorypage_test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void insertCheckoutPageTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO checkoutpage_test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public static void insertSystemTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO system_test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public static void insertEndToEndPageTestDetails(String scenario, String result) {
        try {
            String sql = "INSERT INTO end_to_end_test_details (test_scenario, result) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenario);
            pstmt.setString(2, result);
            pstmt.executeUpdate();
            System.out.println("✅ Inserted into test_details: " + scenario);
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    
    
    public static void closeDB() {
    	try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
}
