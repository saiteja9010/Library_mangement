package LMS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseSetup {
    public static void main(String[] args) {
        // Notice the ";create=true" at the end. This builds the DB automatically.
        String url = "jdbc:derby://localhost:1527/LMS;create=true";
        String user = "haris";
        String password = "123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            System.out.println("Connected to Database!");

            // 1. Create the Schema
            try {
                stmt.execute("CREATE SCHEMA LIBRARY");
                System.out.println("Schema created.");
            } catch (Exception e) {
                System.out.println("Schema already exists, moving on...");
            }

            // 2. Create all the required tables
            stmt.execute("CREATE TABLE LIBRARY.PERSON (ID INT PRIMARY KEY, PNAME VARCHAR(100), PASSWORD VARCHAR(100), ADDRESS VARCHAR(200), PHONE_NO INT)");
            stmt.execute("CREATE TABLE LIBRARY.STAFF (S_ID INT PRIMARY KEY, TYPE VARCHAR(50), SALARY DOUBLE)");
            stmt.execute("CREATE TABLE LIBRARY.CLERK (C_ID INT PRIMARY KEY, DESK_NO INT)");
            stmt.execute("CREATE TABLE LIBRARY.LIBRARIAN (L_ID INT PRIMARY KEY, OFFICE_NO INT)");
            stmt.execute("CREATE TABLE LIBRARY.BORROWER (B_ID INT PRIMARY KEY)");
            stmt.execute("CREATE TABLE LIBRARY.BOOK (ID INT PRIMARY KEY, TITLE VARCHAR(200), AUTHOR VARCHAR(200), SUBJECT VARCHAR(200), IS_ISSUED BOOLEAN)");
            stmt.execute("CREATE TABLE LIBRARY.LOAN (L_ID INT PRIMARY KEY, BORROWER INT, BOOK INT, ISSUER INT, ISS_DATE TIMESTAMP, RECEIVER INT, RET_DATE TIMESTAMP, FINE_PAID BOOLEAN)");
            stmt.execute("CREATE TABLE LIBRARY.ON_HOLD_BOOK (REQ_ID INT PRIMARY KEY, BOOK INT, BORROWER INT, REQ_DATE DATE)");
            stmt.execute("CREATE TABLE LIBRARY.BORROWED_BOOK (BOOK INT, BORROWER INT)");

            System.out.println("Success! All tables have been created for the LMS project.");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to setup database. Is the Derby Network Server running?");
        }
    }
}