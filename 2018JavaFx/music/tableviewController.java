package tableview.export.excel.music;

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


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;


public class tableviewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> comboProduct;

    @FXML
    private TextField txtPname;

    @FXML
    private TableView<ProductBean> tbl;

    ObservableList<ProductBean> list;
    
    URL url;
	Media media;
	MediaPlayer mediaplayer;
	AudioClip audio;
    void playSong()
    {
    	
    	url=getClass().getResource("crash.mp3");
		media=new Media(url.toString());
		mediaplayer=new MediaPlayer(media);
		mediaplayer.play();
    }
    void playSound(){
    	url=getClass().getResource("crash.wav");
		audio=new AudioClip(url.toString());
		audio.play();
    }
    
    @FXML
    void doComboFetch(ActionEvent event)
    {
    	playSound();
    	
    	TableColumn<ProductBean, Integer> pid=new TableColumn<ProductBean, Integer>("Product ID");//Dikhava Title
    	pid.setCellValueFactory(new PropertyValueFactory<>("pid"));//bean field name
    	
    	TableColumn<ProductBean, String> pnameCol=new TableColumn<ProductBean, String>("Product Name");
    	pnameCol.setCellValueFactory(new PropertyValueFactory<>("pname"));//field name in bean
    	pnameCol.setMinWidth(100);
    	
    	
    	TableColumn<ProductBean, Float> priceCol=new TableColumn<ProductBean, Float>("Product Price");
    	priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));//field name in bean
    	priceCol.setMinWidth(100);
    	
    	
    	TableColumn<ProductBean, String> dopCol=new TableColumn<ProductBean, String>("Date of Purchase");
    	dopCol.setCellValueFactory(new PropertyValueFactory<>("dop"));//field name in bean
    	dopCol.setMinWidth(100);
    	
    						tbl.getColumns().clear();
    	tbl.getColumns().addAll(pid,pnameCol,priceCol,dopCol);
    	
    	
    	 list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from products_table where pname=?");
   			  pst.setString(1, comboProduct.getValue());
   			 
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				int pidd=rs.getInt("pid");
   				float price=rs.getFloat("price");
   				String pname=rs.getString("pname");
   				Date dop=rs.getDate("dop");
   				
   				String dopp=dop.toString();
   				
   				ProductBean bean=new ProductBean(pidd, price,pname, dopp);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
    						//tbl.setItems(null);
    	tbl.setItems(list);
    }

    @FXML
    void doPnameFetch(ActionEvent event)
    {
    	
    }
   
    //==================
    @FXML
    void doExport(ActionEvent event)
    {
    	try {
			writeExcel();
			txtPname.setText("Exported to excel..");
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
        		txtPname.setText("file name should have .csv extension");
        		return;
        	}
        	 file = new File(filePath);
        	 
        	 
        	 
            writer = new BufferedWriter(new FileWriter(file));
            String text="product id,product name,price,date of purchase\n";
            writer.write(text);
            for (ProductBean p : list)
            {
				text = p.getPid()+ "," + p.getPname()+ "," + p.getPrice()+ "," + p.getDop()+"\n";
                writer.write(text);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        finally {
           
            writer.flush();
             writer.close();
        }
    }

    //=============================
    
    @FXML
    void doAllFetch(ActionEvent event) 
    {
    	playSound();
    	TableColumn<ProductBean, Integer> pid=new TableColumn<ProductBean, Integer>("Product ID");//Dikhava Title
    	pid.setCellValueFactory(new PropertyValueFactory<>("pid"));//bean field name
    	
    	TableColumn<ProductBean, String> pnameCol=new TableColumn<ProductBean, String>("Product Name");
    	pnameCol.setCellValueFactory(new PropertyValueFactory<>("pname"));//field name in bean
    	pnameCol.setMinWidth(100);
    	
    	
    	TableColumn<ProductBean, Float> priceCol=new TableColumn<ProductBean, Float>("Product Price");
    	priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));//field name in bean
    	priceCol.setMinWidth(100);
    	
    	
    	TableColumn<ProductBean, String> dopCol=new TableColumn<ProductBean, String>("Date of Purchase");
    	dopCol.setCellValueFactory(new PropertyValueFactory<>("dop"));//field name in bean
    	dopCol.setMinWidth(100);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(pid,pnameCol,priceCol,dopCol);
    	
    	 list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from products_table");
   			 
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				int pidd=rs.getInt("pid");
   				float price=rs.getFloat("price");
   				String pname=rs.getString("pname");
   				Date dop=rs.getDate("dop");
   				
   				String dopp=dop.toString();
   				
   				ProductBean bean=new ProductBean(pidd, price,pname, dopp);
   				list.add(bean);
   			}
   			
   			} 
   		catch (SQLException e) 
   		{
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		
    	
    	tbl.setItems(list);

    }	

    
    Connection con;
	PreparedStatement pst;
	void doConnect()
	{
		try 
		{
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jan2018java","root","bce");
			System.out.println("Connection Est...");
		} 
		catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
	}

    @FXML
    void initialize() {
        doConnect();
        ArrayList<String> ary=new ArrayList<String>(Arrays.asList("Mouse","Laptop","Keyboard","Books"));
        comboProduct.getItems().addAll(ary);
        comboProduct.getSelectionModel().select(0);
    }
}
