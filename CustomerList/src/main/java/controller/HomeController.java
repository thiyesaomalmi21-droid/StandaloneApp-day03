package controller;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {

    @FXML
    private JFXButton btnOpenEmployeeTablle;

    @FXML
    void actionOpenEmployeetable(ActionEvent event) {


        try {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("/view/customer.fxml"));
            stage.setScene(new Scene(fxmlLoader.load()));
            stage.show();

            Stage currentStage=(Stage)btnOpenEmployeeTablle.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

}
