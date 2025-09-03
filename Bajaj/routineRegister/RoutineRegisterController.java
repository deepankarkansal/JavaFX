package routineRegister;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import billLog.BillBean;
import customerRegistration.data;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import routineRegister.RoutineBean;

public class RoutineRegisterController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField txtMob;

    @FXML
    private ComboBox<String> comboMon;

    @FXML
    private ComboBox<String> comboYear;

    @FXML
    private TableView<RoutineBean> tbl;

    @FXML
    private Label lblEx;

    ObservableList<RoutineBean> list;
    File sound;
    
    @FXML
    void doNew(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboMon.setValue(null);
    	comboYear.setValue(null);
    	txtMob.setText(null);
    	tbl.getColumns().clear();
    	lblEx.setVisible(false);
    }
    
    @FXML
    void doexport(ActionEvent event) 
    {
    	try {
    		sound=new File("button-19.wav");
    		playSound(sound);
		writeExcel();
		lblEx.setText("Exported...");
		lblEx.setVisible(true);
	} catch (Exception e) {
		// TODO Auto-generated catch block
//		e.printStackTrace();
	}
    }
    public void writeExcel() throws Exception {
        Writer writer = null;
        try {
        	FileChooser chooser=new FileChooser();
	    	
        	chooser.setTitle("Select Path:");
        	
        	chooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("All Files", "*.*")
                    
                );
        	 File file=chooser.showSaveDialog(null);
        	String filePath=file.getAbsolutePath();
        	if(!(filePath.endsWith(".csv")||filePath.endsWith(".CSV")))
        	{
        		lblEx.setText(".csv Extension Required...");
        		lblEx.setVisible(true);
        		return;
        	}
        	 file = new File(filePath);
        	 
        	 
        	 
            writer = new BufferedWriter(new FileWriter(file));
            String text="Cow Quantity,Buffalo Qunatity,Day\n";
            writer.write(text);
            for (RoutineBean p : list)
            {
				text = p.getCq()+ "," + p.getBq()+ "," + p.getDay()+"\n";
                writer.write(text);
            }
        } catch (Exception ex) {
//            ex.printStackTrace();
        }
        finally {
           
            writer.flush();
             writer.close();
        }
    }

    @FXML
    void getShow(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	TableColumn<RoutineBean, Float> cq1=new TableColumn<RoutineBean, Float>("Cow Quantity");
    	cq1.setCellValueFactory(new PropertyValueFactory<>("cq"));
    	cq1.setMinWidth(100);
    	
    	TableColumn<RoutineBean, Float> bq1=new TableColumn<RoutineBean, Float>("Buffalo Quantity");
    	bq1.setCellValueFactory(new PropertyValueFactory<>("bq"));
    	bq1.setMinWidth(100);
    	
    	TableColumn<RoutineBean, Integer> d=new TableColumn<RoutineBean, Integer>("Day");
    	d.setCellValueFactory(new PropertyValueFactory<>("Day"));
    	d.setMinWidth(100);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(cq1,bq1,d);
    	
    	list=FXCollections.observableArrayList();				
   		try {
   			  pst=con.prepareStatement("select * from routinelog where Mobile=? and Month=? and Year=?");
   			  pst.setString(1, txtMob.getText());
   			  pst.setInt(2, Integer.parseInt(comboMon.getValue()));
   			pst.setInt(3, Integer.parseInt(comboYear.getValue()));
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				float cq=rs.getFloat("cq");
   				float bq=rs.getFloat("bq");
   				int dt=rs.getInt("Day");
   				RoutineBean bean=new RoutineBean(cq,bq,dt);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
//   			e.printStackTrace();
   		}
   		tbl.setItems(null);
   		tbl.setItems(list);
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
    void initialize() 
    {
    	doConnection();
    	ArrayList<String> month=new ArrayList<String>(Arrays.asList("1","2","3","4","5","6","7","8","9","10","11","12"));
        comboMon.getItems().addAll(month);
        ArrayList<String> year=new ArrayList<String>(Arrays.asList("2018","2019","2020","2021"));
        comboYear.getItems().addAll(year);
    }
}
