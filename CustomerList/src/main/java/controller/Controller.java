package controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerModel;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Controller  implements Initializable {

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
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnDlt;

    @FXML
    private JFXButton btnUpdt;

    @FXML
    void reloadAction(ActionEvent event) {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        slaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));

        try {
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/Thogkade","root","1234");
//            System.out.println(connection);

            Statement statement=connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * FROM Customer");
//            System.out.println(resultSet);

            ArrayList<CustomerModel> customerModelArrayList=new ArrayList<>();

            while (resultSet.next()){
                customerModelArrayList.add(
                        new CustomerModel(
                                resultSet.getString(1),
                                resultSet.getString(2),
                                resultSet.getString(3),
                                resultSet.getDouble(4)
                        )
                );
            }
//            System.out.println(customerModelArrayList);
            employeeTable.setItems(FXCollections.observableArrayList(customerModelArrayList));



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        reloadAction(new ActionEvent());
    }

    @FXML
    void addAction(ActionEvent event) {
        String id=txtId.getText();
        String name=txtName.getText();
        String city=txtCity.getText();
        double salary=Double.parseDouble(txtSalary.getText());

        System.out.println(id +"," +name +"," +city+"," + salary);


        try {
            Connection  connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Thogkade","root","1234");
            Statement statement=connection.createStatement();
            statement.executeUpdate("INSERT INTO Customer VALUES "+"("+id+",'"+name+"',"+"'"+city+"',"+salary+");");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    @FXML
    void actionDelete(ActionEvent event) {
        String id=txtId.getText();

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Thogkade","root","1234");
            Statement statement=connection.createStatement();
            statement.executeUpdate("DELETE FROM Customer WHERE id = "+id +";");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @FXML
    void actionUpdate(ActionEvent event) {
        String name=txtName.getText();
        String id=txtId.getText();
        try {
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/Thogkade","root","1234");
            Statement statement=connection.createStatement();
            statement.executeUpdate("UPDATE Customer SET name ="+"'"+name+"'" +"WHERE id = "+id+";" );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}