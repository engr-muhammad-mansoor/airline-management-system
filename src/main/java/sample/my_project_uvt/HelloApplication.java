package sample.my_project_uvt;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Stage stg;

    @Override
    public void start(Stage primaryStage) throws Exception{

        stg = primaryStage;
        primaryStage.setResizable(false);
       Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
       // Parent root = FXMLLoader.load(getClass().getClassLoader().getResource("sample/my_project_uvt/hello-view.fxml"));
        primaryStage.setTitle("Airline");
        primaryStage.setScene(new Scene(root, 700, 500));
        //primaryStage.show();
        stg.show();
    }

    public void changeScene(String fxml) throws IOException {

        Parent pane = FXMLLoader.load(getClass().getResource(fxml));
        stg.getScene().setRoot(pane);
    }


    public static void main(String[] args) {
        launch(args);
    }
}
