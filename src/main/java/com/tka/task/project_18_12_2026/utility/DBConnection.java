package com.tka.task.project_18_12_2026.utility;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {

    private static String driverClass;
    private static String databaseUrl;
    private static String databaseName;
    private static String databaseUsername;
    private static String databasePassword;
    
    static {

        try {
            Properties properties = new Properties();

            FileInputStream fileInputStream =
                    new FileInputStream("db_infoVehicle.properties");

            properties.load(fileInputStream);
            fileInputStream.close();

            driverClass = properties.getProperty("driverClass");
            databaseUrl = properties.getProperty("databaseUrl");
            databaseName = properties.getProperty("databaseName");
            databaseUsername = properties.getProperty("databaseUsername");
            databasePassword = properties.getProperty("databasePassword");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {

        Connection connection = null;

        try {
            Class.forName(driverClass);

            connection = DriverManager.getConnection(
                    databaseUrl + databaseName,
                    databaseUsername,
                    databasePassword
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}