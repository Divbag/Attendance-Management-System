/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package attendanemanagement;

import java.sql.*;


/**
 *
 * @author MacBook
 */
public class ConnectionDb {
    Connection con = null;
    public Connection callConnection(){
        try{
            Class.forName("java.sql.DriverManager");
            con=java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/Attendance_Management","root","root");
            return con;
        }catch(Exception ex){
            System.out.println("------"+ex.getMessage());
        }
        return con;
    }
}
    

