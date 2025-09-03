package lable.textbox;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.ImageView;

public class lable_textbox_button_imgController 
{
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField txtA;

    @FXML
    private TextField txtB;

    @FXML
    private TextField txtResult;
    @FXML
    private Button btnSum;

    @FXML
    private Button btnMulti;
    
    @FXML
    private ImageView errA;

    @FXML
    void doCrack(ActionEvent event) 
    {
    	TextInputDialog dialog = new TextInputDialog("");
		dialog.setTitle("Security...");
		
		dialog.setContentText("Please enter your Password:");

		// Traditional way to get the response value.
		Optional<String> result = dialog.showAndWait();
		if(result.isPresent())
		{
			//doAlert(result.get());
			if(result.get().equals("786"))
			{
				btnSum.setDisable(false);
				btnMulti.setDisable(false);
			}
		}
    }
    void doAlert(String msg)
    {
    	Alert alert=new Alert(AlertType.INFORMATION);
    	alert.setTitle("Alert..");
    	alert.setContentText(msg);
    	alert.show();
    }
    @FXML
    void doExit(ActionEvent event) 
    {
    	Alert confirm=new Alert(AlertType.CONFIRMATION);
    	confirm.setTitle("Closing..");
    	confirm.setContentText("R U sure?");
    	Optional<ButtonType> res= confirm.showAndWait();
    	if(res.get()==ButtonType.OK)
    			System.exit(1);
    	
    		
    }

    @FXML
    void doMulti(ActionEvent event) {
    	String sva=txtA.getText();
    	float fva=Float.parseFloat(sva);
    	
    	float fvb=Float.parseFloat(txtB.getText());
    	float sum=fva*fvb;
    	txtResult.setText(String.valueOf(sum));
    	//txtResult.setText(sum+"");
    }

    @FXML
    void doNew(ActionEvent event) {
    		txtA.setText("");
    		txtB.setText("");
    }

    @FXML
    void doSum(ActionEvent event) 
    {
    	if(txtA.getText().equals("")||txtB.getText().equals(""))
    	{
    		//doAlert("Fill Data Plz...");
    		errA.setVisible(true);
    	}
    	else
    	{
    		errA.setVisible(false);
    	String sva=txtA.getText();
    	float fva=Float.parseFloat(sva);
    	
    	float fvb=Float.parseFloat(txtB.getText());
    	float sum=fva+fvb;
    	txtResult.setText(String.valueOf(sum));
    	//txtResult.setText(sum+"");
    	}

    }

    @FXML
    void initialize() {
       
    }
}
