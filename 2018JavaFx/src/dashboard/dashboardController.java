package dashboard;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.stage.Stage;


public class dashboardController 
{
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnComboApp;

    @FXML
    private Button btnMarksCardApp;

    @FXML
    private Hyperlink linkRealJava;
    
    
    @FXML
    void openRealJava(ActionEvent event) {
    	try {
            Desktop.getDesktop().browse(new URI("http://www.realJavaOnline.com"));
        } catch (Exception e1) {
            e1.printStackTrace();
        } 
    }
    @FXML
    void openComboApp(ActionEvent event) 
    {
    	try{
    		
			Parent root=FXMLLoader.load(getClass().getClassLoader().getResource("jdbc/lects/front.fxml")); 
			Scene scene = new Scene(root);
			
			Stage stage=new Stage();

			stage.setScene(scene);
			
			stage.show();

			//to hide the opened window
			 
			  /* Scene scene1=(Scene)btnComboApp.getScene();
			   scene1.getWindow().hide();*/
			 

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}


    }

    @FXML
    void openMarksCardApp(ActionEvent event) 
    {
    	try{
    		
			Parent root=FXMLLoader.load(getClass().getClassLoader().getResource("marks/card/MarksCard.fxml")); 
			Scene scene = new Scene(root);
			Stage stage=new Stage();
			stage.setScene(scene);
			stage.show();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

    }

    @FXML
    void initialize() 
    {
        
    }
}
