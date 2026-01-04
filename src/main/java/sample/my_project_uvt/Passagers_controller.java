package sample.my_project_uvt;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import sample.my_project_uvt.Database.MySQLSettings;


import javax.swing.*;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.List;
import java.util.ResourceBundle;


public class Passagers_controller implements Initializable {




    public Passagers_controller(){

    }
    @FXML
    private Button buttonMenu;
    @FXML
    private Button buttonBook;

    @FXML
    private Button delete_button;


    @FXML
    private TableColumn<flights, String> col_email;

    @FXML
    private TableColumn<flights, String> col_flight;

    @FXML
    private TableColumn<flights, Integer> col_id;

    @FXML
    private TableColumn<flights, String> col_name;

    @FXML
    private TableColumn<flights, String> col_phone;

    @FXML
    private TableView<passengers>table_users;

    @FXML
    private TextField show_id;


    //ObservableList<passengers> listM;
    List<passengers> listM;

    int index = -1;
    Connection conn = null;
    ResultSet rs=null;
    PreparedStatement pst = null;


    @FXML
    public void userChangeBook(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("Book.fxml");

    }
    public void userChangeMenu(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("MENU.fxml");

    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        MySQLSettings settings = new MySQLSettings("localhost","3306","your_username","your_password","passengers","AMS_");
        MySqlPassengers mySQL= new MySqlPassengers(settings) {

            @Override
            public void defaultTables() {
                execute("CREATE TABLE IF NOT EXISTS `passengers` (`ID` int(11) NOT NULL auto_increment," +
                        "`NAME` VARCHAR(30) NOT NULL default 'none'," +
                        "`EMAIL` VARCHAR(30) NOT NULL," +
                        "`FLIGHT_ID` VARCHAR(30) NOT NULL," +
                        "`PHONE` VARCHAR(30) NOT NULL," +
                        "PRIMARY KEY (`id`));");


            }
        };

        col_id.setCellValueFactory(new PropertyValueFactory<flights, Integer>("ID"));
        col_name.setCellValueFactory(new PropertyValueFactory<flights, String>("NAME"));
        col_email.setCellValueFactory(new PropertyValueFactory<flights, String>("EMAIL"));
        col_flight.setCellValueFactory(new PropertyValueFactory<flights, String>("FLIGHT_ID"));
        col_phone.setCellValueFactory(new PropertyValueFactory<flights,String>("PHONE"));

        //listM = MySqlConnect.getDatauser();
        //listM = (ObservableList<passengers>) mySQL.getDataUser();
        listM = mySQL.getDataUser();
        table_users.setItems(FXCollections.observableList(listM));
        //table_user.setItems(FXCollections.observableList(listM));
    }

    @FXML
    public void getSelected (MouseEvent event) {



        index = table_users.getSelectionModel().getSelectedIndex();
        if (index < 1) {
            return;
        }
        show_id.setText(col_id.getCellData(index).toString());
    }

    public void deletedata() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/passengers","your_username","your_password");
       String sql="delete from`passengers` where ID=?";

       try{

           pst=conn.prepareStatement(sql);
           pst.setString(1,show_id.getText());
           pst.execute();

           JOptionPane.showMessageDialog(null,"DATA DELETED");


       } catch (Exception e) {
           JOptionPane.showMessageDialog(null,e);
       }

    }




}

