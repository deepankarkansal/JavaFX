package billCollection;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import customerRegistration.data;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class BillCollectionController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> comboMon;

    @FXML
    private ComboBox<String> comboYear;

    @FXML
    private ComboBox<String> comboMob;
    
    @FXML
    private TextField txtTot;

    @FXML
    private Label lblmsg;
    File sound;
    @FXML
    void donew(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboMob.setValue(null);
    	comboMon.setValue(null);
    	comboYear.setValue(null);
    	txtTot.setText(null);
    	lblmsg.setVisible(false);
    }
    void playSound(File sound123)
    {
    	try 
    	{
    		Clip clip = AudioSystem.getClip();
    		clip.open(AudioSystem.getAudioInputStream(sound123));
    		clip.start();
//    		Thread.sleep(clip.getMicrosecondLength()/1000);
		} 
    	catch (Exception e)
    	{
			e.printStackTrace();
		}
    }

    @FXML
    void doupdate(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	try
    	{
    		pst=con.prepareStatement("select Receive from billhistory where Month=? and Year=? and Mobile=?");
    		pst.setInt(1, Integer.parseInt(comboMon.getValue()));
    		pst.setInt(2, Integer.parseInt(comboYear.getValue()));
    		pst.setString(3,comboMob.getValue());
    		ResultSet rs=pst.executeQuery();
    		rs.next();
    		int rc=rs.getInt("Receive");/*System.out.println(rc);*/
    		if(rc==0)
    		{
    			try{
    			pst=con.prepareStatement("update customers set Status=1 where Mobile=? ");
    			pst.setString(1,comboMob.getValue());
    			pst.executeUpdate();
    			pst=con.prepareStatement("update billhistory set Receive=1 where Month=? and Year=? and Mobile=?");
    			pst.setInt(1, Integer.parseInt(comboMon.getValue()));
        		pst.setInt(2, Integer.parseInt(comboYear.getValue()));
        		pst.setString(3,comboMob.getValue());
        		pst.executeUpdate();}
    			catch(SQLException e){e.printStackTrace();}
    			lblmsg.setText("Payment Successfull...");
        		lblmsg.setVisible(true);
    		}
    		else
    		{
    			pst=con.prepareStatement("update customers set Status=1 where Mobile=?");
    			pst.setString(1,comboMob.getValue());
    			pst.executeUpdate();
        		lblmsg.setText("Already Paid...");
        		lblmsg.setVisible(true);
    		}
    	}
    	catch(SQLException e){e.printStackTrace();}
    }

    @FXML
    void getTotalBill(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	try
    	{
    		pst=con.prepareStatement("select Total from billhistory where Month=? and Year=? and Mobile=?");
    		pst.setInt(1, Integer.parseInt(comboMon.getValue()));
    		pst.setInt(2, Integer.parseInt(comboYear.getValue()));
    		pst.setString(3,comboMob.getValue());
    		ResultSet rs=pst.executeQuery();
    		rs.next();
    		float tot=rs.getFloat("Total");
    		txtTot.setText(String.valueOf(tot));
    	}
    	catch(SQLException e){e.printStackTrace();}
    }
    Connection con;
    PreparedStatement pst;
    void doConnection()
    {
    	try{
    	Class.forName("com.mysql.jdbc.Driver");//load mysql driver
		
		con=DriverManager.getConnection("jdbc:mysql://localhost:3309/milkman assistant",data.uid,data.pwd);//establish connection
//		System.out.println("Connected");
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    }

    @FXML
    void initialize()
    {
    	doConnection();
    	 try
         {
         	pst=con.prepareStatement("select Mobile from customers where Mobile");
         	ResultSet rs=pst.executeQuery();
         	while(rs.next())
         	{
         		comboMob.getItems().add(rs.getString("Mobile"));
         	}
         }
         catch(SQLException e){e.printStackTrace();}
    	ArrayList<String> month=new ArrayList<String>(Arrays.asList("1","2","3","4","5","6","7","8","9","10","11","12"));
        comboMon.getItems().addAll(month);
        ArrayList<String> year=new ArrayList<String>(Arrays.asList("2018","2019","2020","2021"));
        comboYear.getItems().addAll(year);
    }
}
