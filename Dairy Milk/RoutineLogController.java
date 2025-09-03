package routineLog;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Optional;
import java.util.ResourceBundle;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import customerRegistration.data;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;

public class RoutineLogController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ListView<String> listName;
    
    @FXML
    private DatePicker dor;

    @FXML
    private ListView<String> listAdd;

    @FXML
    private TextField txtCdq;

    @FXML
    private TextField txtBdq;

    @FXML
    private TextField txtMobile;

    @FXML
    private TextField txtCvq;

    @FXML
    private TextField txtBvq;

    @FXML
    private CheckBox chkSkip;

    @FXML
    private Label lblIns;
    
    Connection con;
    PreparedStatement pst;
    File sound;
    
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
    void doDelOthers(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	
    	
   	try
   	{
    	int i=0,j=0;
    	ObservableList<String> s= listAdd.getItems();
    	ObservableList<String> s1=listAdd.getSelectionModel().getSelectedItems();
    	ArrayList<String> all=new ArrayList<String>(s);
    	ArrayList<String> sel=new ArrayList<String>(s1);
    	
    	while(!all.equals(sel) && j!=sel.size())
    	{
//    		System.out.println(s);
    		for(String string:all)
    		{
    			if(sel.contains(string))
    			{
    				i++;
    				j++;
    			}
    			else
    			{
//    				System.out.println(i);
    				listName.getItems().remove(i);
    				listAdd.getItems().remove(i);
    			}
//    			System.out.println(s1);
    		}
    	}
//    	System.out.println(sel+" "+s);
     }
    catch(Exception e){e.printStackTrace();}
   	/*finally{System.out.println("Array List="+sel);
}*/
    	listName.getSelectionModel().clearSelection();
    	listAdd.getSelectionModel().clearSelection();
    }
    
    @FXML
    void doClose(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	Alert alert=new Alert(AlertType.CONFIRMATION);
    	alert.setTitle("CLOSING CUTOMER'S REGISTERATION...");
    	alert.setContentText("Are you sure ?");
    	Optional<ButtonType> res=alert.showAndWait();
    	if(res.get()==ButtonType.OK)
    		System.exit(1);
    }

    @FXML
    void doInsert(ActionEvent event)
    {
    	LocalDate local=dor.getValue();
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    		pst=con.prepareStatement("insert into routinelog values(?,?,?,?,?,?)");
    		pst.setString(1, txtMobile.getText());
    		pst.setFloat(2, Float.parseFloat(txtCvq.getText()));
    		pst.setFloat(3, Float.parseFloat(txtBvq.getText()));
    		pst.setInt(4, local.getMonthValue());
    		pst.setInt(5, local.getYear());
    		pst.setInt(6, local.getDayOfMonth());
    		pst.execute();
    		lblIns.setVisible(true);
    	}
    	catch(Exception e)
    	{}
    	int indx=listName.getSelectionModel().getSelectedIndex();
    	listName.getItems().remove(indx);
    	listAdd.getItems().remove(indx);
    	chkSkip.setSelected(false);
		txtBvq.setText("0");
		txtCvq.setText("0");
		txtBdq.setText("");
		txtCdq.setText("");
		txtMobile.setText("");
    }
    
    @FXML
    void doSelectAdd(MouseEvent event) 
    {
		lblIns.setVisible(false);
    	ObservableList<Integer> indx=listAdd.getSelectionModel().getSelectedIndices();
    	for(Integer integer:indx)
    	{
    		listName.getSelectionModel().select(integer);
    	}
    	if(event.getClickCount()==2)
    	{
    		chkSkip.setSelected(false);
    		txtBvq.setText("0");
    		txtCvq.setText("0");
  
    		try{
    	    	sound=new File("button-19.wav");
    	    	playSound(sound);}
    	    	catch(Exception e){}
    		listName.getSelectionModel().clearSelection();
    		listAdd.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    		ObservableList<Integer> indx1=listAdd.getSelectionModel().getSelectedIndices();
        	for(Integer integer:indx1)
        	{
        		listName.getSelectionModel().select(integer);
        	}
    		String s=listAdd.getSelectionModel().getSelectedItem();
    		try 
    		{
    			pst=con.prepareStatement("select cq,bq,Mobile from customers where Address=?");
    			pst.setString(1, s);
    			ResultSet rs=pst.executeQuery();
    			rs.next();
    			txtMobile.setText(rs.getString("Mobile"));
    			txtCdq.setText(String.valueOf(rs.getFloat("cq")));
    			txtBdq.setText(String.valueOf(rs.getFloat("bq")));
    		} 
    		catch (SQLException e) 
    		{}
    	}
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
    void doSelectName(MouseEvent event) 
    {
		lblIns.setVisible(false);
    	ObservableList<Integer> indx1=listName.getSelectionModel().getSelectedIndices();
    	for(Integer integer:indx1)
    	{
    		listAdd.getSelectionModel().select(integer);
    	}
    	if(event.getClickCount()==2)
    	{
    		chkSkip.setSelected(false);
    		txtBvq.setText("0");
    		txtCvq.setText("0");
    		try{
    	    	sound=new File("button-19.wav");
    	    	playSound(sound);
    	    	}
    	    catch(Exception e){}
    		listAdd.getSelectionModel().clearSelection();
    		listName.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    		ObservableList<Integer> indx=listName.getSelectionModel().getSelectedIndices();
        	for(Integer integer:indx)
        	{
        		listAdd.getSelectionModel().select(integer);
        	}
    		String s=listName.getSelectionModel().getSelectedItem();
    		try 
    		{
    			pst=con.prepareStatement("select cq,bq,Mobile from customers where Cname=?");
    			pst.setString(1, s);
    			ResultSet rs=pst.executeQuery();
    			rs.next();
    			txtMobile.setText(rs.getString("Mobile"));
    			txtCdq.setText(String.valueOf(rs.getFloat("cq")));
    			txtBdq.setText(String.valueOf(rs.getFloat("bq")));
    		} 
    		catch (SQLException e) 
    		{e.printStackTrace();}
    	}
    }

    @FXML
    void doSkip(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	if(chkSkip.isSelected())
    	{
    		txtCvq.setText("-"+txtCdq.getText());
    		txtBvq.setText("-"+txtBdq.getText());
    	}
    	else if(!chkSkip.isSelected())
    	{
    		txtCvq.setText("0");
    		txtBvq.setText("0");
    	}
    }
    
    @FXML
    void doNew(ActionEvent event)
    {
    	try 
    	{
    		lblIns.setVisible(false);
    		sound=new File("button-19.wav");
    		playSound(sound);
    		listName.getItems().clear();
    		listAdd.getItems().clear();
			pst=con.prepareStatement("select Cname,Address from customers where Mobile");
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				listName.getItems().add(rs.getString("Cname"));
				listAdd.getItems().add(rs.getString("Address"));
			}
		}
    	catch(SQLException e) 
    	{}
    	txtCvq.setText("0");
    	txtBvq.setText("0");
    	listAdd.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    	listName.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    	txtCdq.setText("");
    	txtBdq.setText("");
    	txtMobile.setText("");
    	dor.setValue(null);
    	chkSkip.setSelected(false);
    }

    @FXML
    void initialize() 
    {
    	doConnection();
    	
    	try 
    	{
			pst=con.prepareStatement("select Cname,Address from customers where Mobile");
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				listName.getItems().add(rs.getString("Cname"));
				listAdd.getItems().add(rs.getString("Address"));
			}
		}
    	catch(SQLException e) 
    	{}
    	txtCvq.setText("0");
    	txtBvq.setText("0");
    	listAdd.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    	listName.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }
}
