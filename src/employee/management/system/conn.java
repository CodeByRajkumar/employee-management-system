package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {
    Connection connection;
    Statement statement;
    public conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeemanagement","root","RAJkumar123#29");// do for your own url, user and password
            statement = connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
