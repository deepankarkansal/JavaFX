package login;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import sms.SST_SMS;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    public PasswordField pass;

    @FXML
    private ImageView img;
    
    @FXML
    private Label lbl;

    @FXML
    private Button btn;
    File sound;

    @FXML
    void btnLarge(MouseEvent event) {
    	btn.setMinHeight(41);
    	btn.setMinWidth(101);
    }

    @FXML
    void btnSmall(MouseEvent event) {
    	btn.setMinHeight(31);
    	btn.setMinWidth(91);
    }

    @FXML
    void forgot(MouseEvent event) 
    {
        if(event.getClickCount()==2)
        {
        	lbl.setVisible(false);
	       	String m="Forgot Password , No Problem. Your Password is bce";
	       	
	       	String resp=SST_SMS.bceSunSoftSend("8872639295", m);
	       	System.out.println(resp);
	       	
	       	if(resp.indexOf("Exception")!=-1)
	       		System.out.println("Check Internet Connection");
	       	
	       	else
	       		if(resp.indexOf("successfully")!=-1)
	           		System.out.println("Sent");
	       		else
	       		System.out.println( "Invalid Number");
        }
        else if(event.getClickCount()==1)
        {
        	lbl.setVisible(true);
        }
    }

    @FXML
    void imgLarge(MouseEvent event) {
    	img.setFitHeight(203);
    	img.setFitWidth(203);
    }

    @FXML
    void imgSmall(MouseEvent event) {
    	img.setFitHeight(193);
    	img.setFitWidth(193);
    }
    
    void playSound(File sound123)
    {
    	try 
    	{
    		Clip clip = AudioSystem.getClip();
    		clip.open(AudioSystem.getAudioInputStream(sound123));
    		clip.start();
		} 
    	catch (Exception e)
    	{
			e.printStackTrace();
		}
    }
    @FXML
    void proceed(ActionEvent event)
    {
    	try
    	{
    		lbl.setVisible(false);
    		sound=new File("button-19.wav");
        	playSound(sound);
    	}
    	catch(Exception e){}
    	if(pass.getText().equals("bce"))
    	{
	    	try
	    	{
	    		Parent root=FXMLLoader.load(getClass().getClassLoader().getResource("milkmanDashboard/MilkmanDashboard.fxml"));
	    		Scene scene=new Scene(root);
	    		Stage stage=new Stage();
	    		stage.setScene(scene);
	    		stage.show();
	    		Scene s=(Scene)btn.getScene();
	    		s.getWindow().hide();
	    	}
	    	catch(Exception e)
	    	{
	    		e.printStackTrace();
	    	}
    	}
    }

    @FXML
    void initialize() {
      
    }
}
