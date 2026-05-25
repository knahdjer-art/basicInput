package com.practiceapp.basicinput;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DataBaseHelper {
    private static final String URL = "jdbc:sqlite:localdata.db";

    public void createNewTable(){
        String sql = "CREATE TABLE IF NOT EXISTS inputs (id INTEGER PRIMARY KEY AUTOINCREMENT, user_text TEXT);";
        try(Connection conn = DriverManager.getConnection(URL)) {
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
        } catch(Exception e) {
            System.out.println("Error creating table");
        }
    }

    public void insertData(String text){
        String sql = "INSERT INTO inputs (user_text) VALUES (?);";
        try(Connection conn = DriverManager.getConnection(URL);java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, text);
                pstmt.executeUpdate();
                System.out.println("Saved: " + text);
        } catch(Exception e) {
            System.out.println("Error inserting data");
        }
    }
}

