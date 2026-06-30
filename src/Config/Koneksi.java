package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    
    private static Connection conn;
    
    public static Connection getConnection(){
        if(conn == null){
            try {
              String url = "jdbc:mysql://localhost:3306/javadb";
              String user = "root";
              String password = "lian140207";
              
              conn = DriverManager.getConnection(url, user, password);
              
            } catch (Exception e) {
              System.out.println("Gagal terhubung ke database");
              e.printStackTrace();
            }
        
            }
            return conn;
        }
}
