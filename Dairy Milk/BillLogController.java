package billLog;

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

import customerRegistration.data;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ZoomEvent;
import javafx.stage.FileChooser;
import music.ProductBean;

public class BillLogController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> comboMonth;

    @FXML
    private ComboBox<String> comboYear;

    @FXML
    private RadioButton chkPaid;

    @FXML
    private ToggleGroup doPayment;

    @FXML
    private RadioButton chkPend;

    @FXML
    private TextField txtMob;
    
    @FXML
    private ImageView imgLog;
    
    @FXML
    private Button btnfetchMY;
    
    @FXML
    private Button btnfetchPP;
    
    @FXML
    private Button btnExcel;
    
    @FXML
    private Button btnfetchMob;

    @FXML
    private Label lblExcel;
    
    @FXML
    private TableView<BillBean> tbl;
    
    ObservableList<BillBean> list;

    File sound;
    
    @FXML
    void btnLarger(MouseEvent event)
    {
    	btnfetchMY.setMinHeight(35);
    	btnfetchMY.setMinWidth(85);
    }
    @FXML
    void btnLarger1(MouseEvent event)
    {
    	btnfetchPP.setMinHeight(35);
    	btnfetchPP.setMinWidth(85);
    }
    @FXML
    void btnLarger2(MouseEvent event)
    {
    	btnfetchMob.setMinHeight(35);
    	btnfetchMob.setMinWidth(85);
    }
    @FXML
    void btnLarger3(MouseEvent event)
    {
    	btnExcel.setMinHeight(40);
    	btnExcel.setMinWidth(125);
    }
    @FXML
    void btnSmaller(MouseEvent event)
    {
    	btnfetchMY.setMinHeight(29);
    	btnfetchMY.setMinWidth(76);
    }
    @FXML
    void btnSmaller1(MouseEvent event)
    {
    	btnfetchPP.setMinHeight(29);
    	btnfetchPP.setMinWidth(76);
    }
    @FXML
    void btnSmaller2(MouseEvent event)
    {
    	btnfetchMob.setMinHeight(29);
    	btnfetchMob.setMinWidth(76);
    }
    @FXML
    void btnSmaller3(MouseEvent event)
    {
    	btnExcel.setMinHeight(29);
    	btnExcel.setMinWidth(114);
    }

    @FXML
    void imgSetter(MouseEvent event) 
    {
    	imgLog.setFitWidth(65);
    	imgLog.setFitHeight(65);
    }
    @FXML
    void imgGetter(MouseEvent event)
    {
    	imgLog.setFitWidth(50);
    	imgLog.setFitHeight(50);
    }

    @FXML
    void exportToExcel(ActionEvent event)
    {
    	try {
        		sound=new File("button-19.wav");
        		playSound(sound);
			writeExcel();
			lblExcel.setText("Exported...");
			lblExcel.setVisible(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
        		lblExcel.setText(".csv Extension Required...");
        		return;
        	}
        	 file = new File(filePath);
        	 
        	 
        	 
            writer = new BufferedWriter(new FileWriter(file));
            String text="Mobile,Cow Quantity,Buffalo Qunatity,Cow Bill,Buffalo Bill,Total,Status,Month,Year\n";
            writer.write(text);
            for (BillBean p : list)
            {
				text = p.getMobile()+ "," + p.getCqt()+ "," + p.getBqt()+ "," + p.getCbill()+","+p.getBbill()+","+p.getTotal()+","+p.getReceive()+","+p.getMonth()+","+p.getYear()+"\n";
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
    void doFetchMonthYear(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	chkPaid.setSelected(false);
    	chkPend.setSelected(false);
    	txtMob.setText("");
    	TableColumn<BillBean,String> mob=new TableColumn<BillBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<BillBean,Float> cqt=new TableColumn<BillBean, Float>("Cow Total");
    	cqt.setCellValueFactory(new PropertyValueFactory<>("cqt"));
    	cqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bqt=new TableColumn<BillBean, Float>("Buffalo Total");
    	bqt.setCellValueFactory(new PropertyValueFactory<>("bqt"));
    	bqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> cbill=new TableColumn<BillBean, Float>("Cow Bill");
    	cbill.setCellValueFactory(new PropertyValueFactory<>("cbill"));
    	cbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bbill=new TableColumn<BillBean, Float>("Buffalo Bill");
    	bbill.setCellValueFactory(new PropertyValueFactory<>("bbill"));
    	bbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> tot=new TableColumn<BillBean, Float>("Total Bill");
    	tot.setCellValueFactory(new PropertyValueFactory<>("Total"));
    	tot.setMinWidth(5);
    	
    	TableColumn<BillBean,Integer> rc=new TableColumn<BillBean, Integer>("Status");
    	rc.setCellValueFactory(new PropertyValueFactory<>("Receive"));
    	rc.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> mon=new TableColumn<BillBean, Integer>("Month");
    	mon.setCellValueFactory(new PropertyValueFactory<>("Month"));
    	mon.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> year=new TableColumn<BillBean, Integer>("Year");
    	year.setCellValueFactory(new PropertyValueFactory<>("Year"));
    	year.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,cqt,bqt,cbill,bbill,tot,rc,mon,year);
    	
    	list=getByMonYear();
    	tbl.setItems(list);
    }
    ObservableList<BillBean> getByMonYear()
    {
    	 list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from billhistory where Month=? and Year=?");
   			  pst.setString(1, comboMonth.getValue());
   			pst.setString(2, comboYear.getValue());
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String mob=rs.getString("Mobile");
   				
   				float cqt=rs.getFloat("cqt");
   				float bqt=rs.getFloat("bqt");
   				float cbill=rs.getFloat("cbill");
   				float bbill=rs.getFloat("bbill");
   				float tot=rs.getInt("Total");
   				int rec=rs.getInt("Receive");
   				int mt=rs.getInt("Month");
   				int year=rs.getInt("Year");
   				BillBean bean=new BillBean(mob,cqt,bqt,cbill,bbill,tot,rec,mt,year);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		
   		return list;
    }
    
    @FXML
    void fetchByMobile(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboMonth.getSelectionModel().clearSelection();
    	comboYear.getSelectionModel().clearSelection();
    	chkPaid.setSelected(false);
    	chkPend.setSelected(false);
    	TableColumn<BillBean,String> mob=new TableColumn<BillBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<BillBean,Float> cqt=new TableColumn<BillBean, Float>("Cow Total");
    	cqt.setCellValueFactory(new PropertyValueFactory<>("cqt"));
    	cqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bqt=new TableColumn<BillBean, Float>("Buffalo Total");
    	bqt.setCellValueFactory(new PropertyValueFactory<>("bqt"));
    	bqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> cbill=new TableColumn<BillBean, Float>("Cow Bill");
    	cbill.setCellValueFactory(new PropertyValueFactory<>("cbill"));
    	cbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bbill=new TableColumn<BillBean, Float>("Buffalo Bill");
    	bbill.setCellValueFactory(new PropertyValueFactory<>("bbill"));
    	bbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> tot=new TableColumn<BillBean, Float>("Total Bill");
    	tot.setCellValueFactory(new PropertyValueFactory<>("Total"));
    	tot.setMinWidth(5);
    	
    	TableColumn<BillBean,Integer> rc=new TableColumn<BillBean, Integer>("Status");
    	rc.setCellValueFactory(new PropertyValueFactory<>("Receive"));
    	rc.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> mon=new TableColumn<BillBean, Integer>("Month");
    	mon.setCellValueFactory(new PropertyValueFactory<>("Month"));
    	mon.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> year=new TableColumn<BillBean, Integer>("Year");
    	year.setCellValueFactory(new PropertyValueFactory<>("Year"));
    	year.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,cqt,bqt,cbill,bbill,tot,rc,mon,year);
    	
    	list=getByMobile();
    	tbl.setItems(list);
    }
    ObservableList<BillBean> getByMobile()
    {
    	list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from billhistory where Mobile=?");
   			  pst.setString(1, txtMob.getText());
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String mob=rs.getString("Mobile");
   				
   				float cqt=rs.getFloat("cqt");
   				float bqt=rs.getFloat("bqt");
   				float cbill=rs.getFloat("cbill");
   				float bbill=rs.getFloat("bbill");
   				float tot=rs.getInt("Total");
   				int rec=rs.getInt("Receive");
   				int mt=rs.getInt("Month");
   				int year=rs.getInt("Year");
   				BillBean bean=new BillBean(mob,cqt,bqt,cbill,bbill,tot,rec,mt,year);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		
   		return list;
    }

    @FXML
    void deSelectPaid(MouseEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	if(event.getClickCount()==2)
    		chkPaid.setSelected(false);
    }

    @FXML
    void deSelectPending(MouseEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	if(event.getClickCount()==2)
    		chkPend.setSelected(false);
    }
    @FXML
    void fetchByReceive(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboMonth.getSelectionModel().clearSelection();
    	comboYear.getSelectionModel().clearSelection();
    	txtMob.setText("");
    	TableColumn<BillBean,String> mob=new TableColumn<BillBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<BillBean,Float> cqt=new TableColumn<BillBean, Float>("Cow Total");
    	cqt.setCellValueFactory(new PropertyValueFactory<>("cqt"));
    	cqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bqt=new TableColumn<BillBean, Float>("Buffalo Total");
    	bqt.setCellValueFactory(new PropertyValueFactory<>("bqt"));
    	bqt.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> cbill=new TableColumn<BillBean, Float>("Cow Bill");
    	cbill.setCellValueFactory(new PropertyValueFactory<>("cbill"));
    	cbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> bbill=new TableColumn<BillBean, Float>("Buffalo Bill");
    	bbill.setCellValueFactory(new PropertyValueFactory<>("bbill"));
    	bbill.setMinWidth(5);
    	
    	TableColumn<BillBean,Float> tot=new TableColumn<BillBean, Float>("Total Bill");
    	tot.setCellValueFactory(new PropertyValueFactory<>("Total"));
    	tot.setMinWidth(5);
    	
    	TableColumn<BillBean,Integer> rc=new TableColumn<BillBean, Integer>("Status");
    	rc.setCellValueFactory(new PropertyValueFactory<>("Receive"));
    	rc.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> mon=new TableColumn<BillBean, Integer>("Month");
    	mon.setCellValueFactory(new PropertyValueFactory<>("Month"));
    	mon.setMinWidth(2);
    	
    	TableColumn<BillBean,Integer> year=new TableColumn<BillBean, Integer>("Year");
    	year.setCellValueFactory(new PropertyValueFactory<>("Year"));
    	year.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,cqt,bqt,cbill,bbill,tot,rc,mon,year);
    	
    	list=getByStatus();
    	tbl.setItems(list);
    }
    ObservableList<BillBean> getByStatus()
    {
    	list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from billhistory where Receive=?");
   			  if(chkPaid.isSelected())
   				  pst.setInt(1, 1);
   			  else
   			  {
   				  pst.setInt(1, 0);
   				  chkPend.setSelected(true);
   			  }
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String mob=rs.getString("Mobile");
   				
   				float cqt=rs.getFloat("cqt");
   				float bqt=rs.getFloat("bqt");
   				float cbill=rs.getFloat("cbill");
   				float bbill=rs.getFloat("bbill");
   				float tot=rs.getInt("Total");
   				int rec=rs.getInt("Receive");
   				int mt=rs.getInt("Month");
   				int year=rs.getInt("Year");
   				BillBean bean=new BillBean(mob,cqt,bqt,cbill,bbill,tot,rec,mt,year);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		
   		return list;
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
        comboMonth.getItems().addAll(month);
        ArrayList<String> year=new ArrayList<String>(Arrays.asList("2018","2019","2020","2021"));
        comboYear.getItems().addAll(year);
    }
}
