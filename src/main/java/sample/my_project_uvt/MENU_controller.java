package sample.my_project_uvt;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import sample.my_project_uvt.Database.MySQL;
import sample.my_project_uvt.Database.MySQLSettings;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.List;
import java.util.ResourceBundle;
import java.sql.Connection;


public class MENU_controller implements Initializable {


    public MENU_controller()
    {

    }


    @FXML
    private Button buttonBook;
    @FXML
    private Button buttonPassagers;


    @FXML
    public void userChangeBook(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("Book.fxml");

    }
    public void userChangePassagers(ActionEvent event) throws IOException {
        HelloApplication m = new HelloApplication();
        m.changeScene("passagers.fxml");

    }

    @FXML
    private TableView<flights>table_user;
    @FXML
    private TableColumn<flights,Integer>col_id;
    @FXML
    private TableColumn<flights,String>col_source;
    @FXML
    private TableColumn<flights,String>col_destination;
    @FXML
    private TableColumn<flights,String>col_takeof;
    @FXML
    private TableColumn<flights,String>col_company;

   List<flights> listM;

    int index=-1;
    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    @Override
    public void initialize(URL url, ResourceBundle rb){
        MySQLSettings settings = new MySQLSettings("localhost","3306","your_username","your_password","flights","AMS_");
        MySQL mySQL= new MySQL(settings) {

            @Override
            public void defaultTables() {
                execute("CREATE TABLE IF NOT EXISTS `flights` (`id` int(11) NOT NULL auto_increment," +
                        "`source` VARCHAR(30) NOT NULL default 'none'," +
                        "`destination` VARCHAR(30) NOT NULL," +
                        "`takeoff` VARCHAR(30) NOT NULL," +
                        "`company` VARCHAR(30) NOT NULL," +
                        "PRIMARY KEY (`id`));");


            }
        };

        col_id.setCellValueFactory(new PropertyValueFactory<flights, Integer>("id"));
        col_source.setCellValueFactory(new PropertyValueFactory<flights, String>("source"));
        col_destination.setCellValueFactory(new PropertyValueFactory<flights, String>("destination"));
        col_takeof.setCellValueFactory(new PropertyValueFactory<flights, String>("takeof"));
        col_company.setCellValueFactory(new PropertyValueFactory<flights,String>("company"));


        //listM = MySqlConnect.getDatauser();
        listM = mySQL.getDataUser();
        table_user.setItems(FXCollections.observableList(listM));
        //ObservableList<flights>observableList = FXCollections.observableArrayList(new flights("21","Cluj-Napoca","Berlin","16/04/2022","WizzAir"));
        //table_user.setItems(observableList);

    }
}
