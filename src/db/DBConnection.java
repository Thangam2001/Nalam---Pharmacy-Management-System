package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection=null;
    private static String USERNAME="root";
    private static String PASSWORD="root";
    private static String URL="jdbc:mysql://localhost:3306/nalamDB";

    public static Connection getCon(){
       try{
           connection= DriverManager.getConnection(URL,USERNAME,PASSWORD);
       }catch (SQLException e){
           e.printStackTrace();
       }
        return connection;
    }
}
