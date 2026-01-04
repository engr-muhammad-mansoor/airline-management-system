package sample.my_project_uvt;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;


import javax.swing.*;
import java.io.IOException;
public class LogIn {

    public LogIn() {

    }

    @FXML
    private Button button;
    @FXML
    private Label wrongLogIn;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;


    @FXML
    public void userLogIn(ActionEvent event) throws IOException {
        //checkLogin();
        HelloApplication m = new HelloApplication();

        boolean password2 = false;

        int count=0;



        String username_valid = username.getText();

        try{

            checkUser(username_valid,count);
            //System.out.println(count);

        }
        catch(Exception e){
            //wrongLogIn.setText("A PROBLEM OCCURED : "+e);
            System.out.println("A problem occured "+e);

        }

//        for(int i=0;i<username_valid.length();i++)
//        {
//            if(Character.isDigit(username_valid.charAt(i)))tul
//            {
//                count++;
//            }
//        }

        if(count>0)
        {
            JOptionPane.showMessageDialog(null,"FORMAT NAME : WRONG");
            //System.exit(0);
            m.changeScene("hello-view.fxml");
        }
        else {

            try{

                password2=password.getText().equals("dummy_password"); // Replace with your actual password
                checkpass(password2);
                m.changeScene("MENU.fxml");
            }
            catch(Exception e){
                //wrongLogIn.setText("A PROBLEM OCCURED : "+e);
                System.out.println("A problem occured "+e);


            }
        }



//        else if(username.getText().equals("tulcan") && password.getText().toString().equals("123")) {
//            wrongLogIn.setText("Success!");
//            m.changeScene("MENU.fxml");
//        }
//
        if(username.getText().isEmpty() && password.getText().isEmpty()) {

            wrongLogIn.setText("Please enter your data.");
        }
//
//
//        else{
//            wrongLogIn.setText("Wrong username or password!");
//        }

    }
    static  void checkpass(boolean password2) throws LogInException {
        if(!password2)
        {
            throw new LogInException(" WRONG PASSWORD ");
        }
    }

    public void checkUser(String username_valid, int count2) throws UserNameFormatException {

        count2=0;
        for(int i=0;i<username_valid.length();i++)
        {
            if(Character.isDigit(username_valid.charAt(i)))
            {
                count2+=1;
                throw new UserNameFormatException(" USERNAME FORMAT : WRONG ");

            }


        }




    }



}