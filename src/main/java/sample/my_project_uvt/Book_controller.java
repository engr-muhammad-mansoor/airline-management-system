package sample.my_project_uvt;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import javax.swing.*;
import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Book_controller implements Connectable{


   // private MySQLSettings settings;





    public Book_controller() {

    }
    @FXML
    private Button buttonMenu;
    @FXML
    private Button buttonPassagers;

    @FXML
    private TextField email_text;

    @FXML
    private TextField flight_text;

    @FXML
    private TextField id_text;

    @FXML
    private TextField name_text;

    @FXML
    private TextField phone_text;

    List<flights> listM;

    int index=-1;
    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;



    @FXML
    public void userChangeMenu(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("MENU.fxml");

    }
    public void userChangePassagers(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("passagers.fxml");

    }


    public boolean Validation(String input)
    {

        String ValidEmailRegex="[A-Z0-9._%+-]+@[A-Z0-9.-]+.[A-Z]{2,6}$";
        Pattern emailPat = Pattern.compile(ValidEmailRegex,Pattern.CASE_INSENSITIVE);
        Matcher matcher = emailPat.matcher(input);
        return matcher.find();

    }






    @FXML
    public  void add_user(ActionEvent event)
    {

        String ID=id_text.getText();
        Integer.parseInt(ID);
        String NAME=name_text.getText();
        String EMAIL=email_text.getText();
        String FLIGHT_ID=flight_text.getText();
        String PHONE = phone_text.getText();



        Boolean result = Validation(EMAIL);
        System.out.println(result);
        if(result==true) {
            try {


                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/passengers", "your_username", "your_password");
                // CheckConnectionTo();
                pst = conn.prepareStatement("insert into `passengers`(ID,NAME,EMAIL,FLIGHT_ID,PHONE)values(?,?,?,?,?)");
                pst.setString(1, ID);
                pst.setString(2, NAME);
                pst.setString(3, EMAIL);
                pst.setString(4, FLIGHT_ID);
                pst.setString(5, PHONE);


                int status = pst.executeUpdate();
                if (status == 1) {

                    DisplayText();
                    //JOptionPane.showMessageDialog(null,"RECORD ADDEDDDDD");
                    id_text.setText("");
                    name_text.setText("");
                    email_text.setText("");
                    flight_text.setText("");
                    phone_text.setText("");


                }

            } catch (SQLException throwables) {

                Logger.getLogger(Book_controller.class.getName()).log(Level.SEVERE, null, throwables);
                //throwables.printStackTrace();
            }
        }
            else if(result==false) {

                //System.exit(0);
                JOptionPane.showMessageDialog(null, "INVALID EMAIL");
            }




//        try{
//            //Class.forName("com.mysql.jdbc.Driver");
//
//
//            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/passengers","root","");
//           // CheckConnectionTo();
//            pst=conn.prepareStatement("insert into `passengers`(ID,NAME,EMAIL,FLIGHT_ID,PHONE)values(?,?,?,?,?)");
//            pst.setString(1,ID);
//            pst.setString(2,NAME);
//            pst.setString(3,EMAIL);
//            pst.setString(4,FLIGHT_ID);
//            pst.setString(5,PHONE);
//
//
//
//            int status = pst.executeUpdate();
//            if(status==1){
//
//                DisplayText();
//                //JOptionPane.showMessageDialog(null,"RECORD ADDEDDDDD");
//                id_text.setText("");
//                name_text.setText("");
//                email_text.setText("");
//                flight_text.setText("");
//                phone_text.setText("");
//
//
//            }
//
//        } catch (SQLException throwables) {
//
//            Logger.getLogger(Book_controller.class.getName()).log(Level.SEVERE, null,throwables );
//            //throwables.printStackTrace();
//        }


    }

    @Override
    public void DisplayText() throws SQLException {

        JOptionPane.showMessageDialog(null,"GO AND CHECK THE DB");

    }



    @Override
    public void DeletedData() throws SQLException {

        JOptionPane.showMessageDialog(null,"DATA DELETED!");

    }
}
