/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnection {
    
    private static Connection connection;
    
    
    private static final String URL = "jdbc:mysql://localhost:3306/expense_tracker";
    private static final String USER = "root";
    private static final String PASSWORD = "Thet3mjoY$14";
    
    
    
    public static void createConnection() throws Exception{
        if(connection == null || connection.isClosed()){
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection(URL,USER,PASSWORD);
        }
    
    }
    
    public static ResultSet executeSearch(String query, Object... params) throws Exception{
        createConnection();
        PreparedStatement statement= connection.prepareStatement(query);
        
        for (int i = 0; i < params.length; i++){
            statement.setObject(i+ 1,params[i]);
        }
        return statement.executeQuery();
        
    }
    
    public static Integer executeIUD(String query, Object... params)throws Exception{
       createConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       
       for(int i =0; i < params.length; i++){
           statement.setObject(i+1,params[i]);
       }
       return statement.executeUpdate();
    }
    
}