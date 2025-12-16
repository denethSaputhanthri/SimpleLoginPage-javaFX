package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class loginFormController {

    Stage stage= new Stage();

    public TextField txtUserName;
    public PasswordField txtPassword;

    public void btnLoginOnAction(ActionEvent actionEvent) {
        String nameText = txtUserName.getText();
        String passwordText = txtPassword.getText();
        System.out.println("User Name :"+nameText);
        System.out.println("Password  :"+passwordText );

        if ("Deneth".equals(nameText) && "1234".equals(passwordText)) {
            System.out.println("Vaild User");
            try {
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/dashboard.fxml"))));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            stage.show();
        }else{
            System.out.println("Invailed User");
          //Alert Box
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invailed user");
            alert.setContentText("Please Enter Vaild User Name And Password");
            alert.showAndWait();

            txtUserName.setText("");
            txtPassword.setText("");
        }
    }
}
