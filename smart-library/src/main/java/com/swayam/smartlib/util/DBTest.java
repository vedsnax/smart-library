package com.swayam.smartlib.util;

import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        Connection conn = DBUtil.getConnection();
        if (conn != null) {
            System.out.println("✅ Database Connected Successfully!");
        } else {
            System.out.println("❌ Failed to Connect.");
        }
    }
}
