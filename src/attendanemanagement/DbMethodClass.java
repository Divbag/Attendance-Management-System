/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package attendanemanagement;

import java.sql.Connection;

/**
 *
 * @author MacBook
 */
class DbMethodClass {
        public Connection getConnection(){
        Connection con=null;
        try{
            Class.forName("java.sql.DriverManager");
            con=java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/attendance_management","root", "root");
            System.out.println("---in class--***"+con);
            return con;
        }catch(Exception e){
            System.out.println("-----"+e.getMessage());
                     
        }
        return con;
        }
}
