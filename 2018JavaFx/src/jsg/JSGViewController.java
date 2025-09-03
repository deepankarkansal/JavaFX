package jsg;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import jdbc.lect.MysqlConnection;
import javafx.scene.control.Alert.AlertType;

public class JSGViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnHello;

    @FXML
    void doHello(ActionEvent event) {
    	Alert al=new Alert(AlertType.WARNING);
		al.setTitle("Title");
		al.setContentText("Hello Dear.... Content Text");
		al.setHeaderText("HeaderText");
		al.show();
    }

    @FXML
    void initialize() {
        assert btnHello != null : "fx:id=\"btnHello\" was not injected: check your FXML file 'JSGView.fxml'.";
        	
    }
}
