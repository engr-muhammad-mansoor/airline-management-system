package sample.my_project_uvt;
//import com.mysql.jdbc.Driver;
//import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MySqlConnect  {


    Connection conn = null;
    public  static  Connection ConnectDb(){

        try {
            String url = "jdbc:mysql://localhost:3306/flights";
            String username = "your_username"; // Replace with your MySQL username
            String password = "your_password"; // Replace with your MySQL password

            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);
            JOptionPane.showMessageDialog(null, "Connection Established");
            JOptionPane.showMessageDialog(null,"ConnectionEstablished");

            return conn;


        }catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
            return null;
        }
    }

    public static ObservableList<flights>getDatauser(){

        Connection conn = ConnectDb();
        ObservableList<flights>list= FXCollections.observableArrayList();


        try{

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM flights");
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
                list.add(new flights(Integer.parseInt(rs.getString("id")),rs.getString("source"),rs.getString("destination"),rs.getString("takeof"),rs.getString("company")));

            }

        }catch (Exception e )
        {

        }

        return list;
    }



}
