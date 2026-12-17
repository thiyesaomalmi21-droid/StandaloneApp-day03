package controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.*;
import java.util.ArrayList;

public class Controller {

    @FXML
    private JFXButton ReloadBtn;

    @FXML
    private TableColumn cityColumn;

    @FXML
    private TableView employeeTable;

    @FXML
    private TableColumn idColumn;

    @FXML
    private TableColumn nameColumn;

    @FXML
    private TableColumn slaryColumn;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtId;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    void reloadAction(ActionEvent event) {
        try {
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/Thogkade","root","1234");
            System.out.println(connection);

            Statement statement=connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * FROM Customer");
            System.out.println(resultSet);



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}