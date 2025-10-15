package Db_base;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL="jdbc:mysql://127.0.0.1:3306/shopping_project";
    private static final String USERNAME="root";
    private static final String PASSWORD="Csjeeva@3102";


   public static Connection getConnection(){
       Connection conn=null;
       try{
           Class.forName("com.mysql.jdbc.Driver");
           conn= DriverManager.getConnection(URL,USERNAME,PASSWORD);
       }catch(Exception e){
           e.printStackTrace();
       }
       return conn;
   }

}
