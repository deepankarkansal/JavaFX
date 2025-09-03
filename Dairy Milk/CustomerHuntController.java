package customerhunt;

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
import java.util.ResourceBundle;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import billLog.BillBean;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import tableview.lect.ProductBean;

public class CustomerHuntController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> comboArea;
    
    @FXML
    private ImageView imgLog;

    @FXML
    private ComboBox<String> comboName;

    @FXML
    private TableView<CustomerBean> tbl;
    
    @FXML
    private Button btnExcel;

    @FXML
    private Label lblExcel;
    
    ObservableList<CustomerBean> list;

    File sound;
    @FXML
    void imgSetter(MouseEvent event) 
    {
    	imgLog.setFitWidth(90);
    	imgLog.setFitHeight(85);
    }
    @FXML
    void imgGetter(MouseEvent event)
    {
    	imgLog.setFitWidth(79);
    	imgLog.setFitHeight(68);
    }
    @FXML
    void export(ActionEvent event)
    {
    	try {
        		sound=new File("button-19.wav");
        		playSound(sound);
			writeExcel();
			lblExcel.setText("Exported...");
			lblExcel.setVisible(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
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
        		lblExcel.setVisible(true);
        		return;
        	}
        	 file = new File(filePath);
        	 
        	 
        	 
            writer = new BufferedWriter(new FileWriter(file));
            String text="Mobile,Name,Address,Area,City,Cow Quantity,Rate,Buffalo Qunatity,Rate,Date of Start,Status\n";
            writer.write(text);
            for (CustomerBean p : list)
            {
				text = p.getMobile()+ "," + p.getCname()+ "," + p.getAddress()+ "," + p.getArea()+","+p.getCity()+","+p.getCq()+","+p.getCp()+","+p.getBq()+","+p.getBp()+","+p.getDos()+","+p.getStatus()+"\n";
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
    void doFetchArea(ActionEvent event) 
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboName.getSelectionModel().clearSelection();
    	TableColumn<CustomerBean,String> mob=new TableColumn<CustomerBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> name=new TableColumn<CustomerBean, String>("Customer Name");
    	name.setCellValueFactory(new PropertyValueFactory<>("Cname"));
    	name.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> add=new TableColumn<CustomerBean, String>("Address");
    	add.setCellValueFactory(new PropertyValueFactory<>("Address"));
    	add.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> area=new TableColumn<CustomerBean, String>("Area");
    	area.setCellValueFactory(new PropertyValueFactory<>("Area"));
    	area.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> ct=new TableColumn<CustomerBean, String>("City");
    	ct.setCellValueFactory(new PropertyValueFactory<>("City"));
    	ct.setMinWidth(50);
    	
    	TableColumn<CustomerBean,Float> cq=new TableColumn<CustomerBean, Float>("Cow");
    	cq.setCellValueFactory(new PropertyValueFactory<>("cq"));
    	cq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> cp=new TableColumn<CustomerBean, Float>("Price");
    	cp.setCellValueFactory(new PropertyValueFactory<>("cp"));
    	cp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bq=new TableColumn<CustomerBean, Float>("Buffalo");
    	bq.setCellValueFactory(new PropertyValueFactory<>("bq"));
    	bq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bp=new TableColumn<CustomerBean, Float>("Price");
    	bp.setCellValueFactory(new PropertyValueFactory<>("bp"));
    	bp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,String> dos=new TableColumn<CustomerBean, String>("Start Date");
    	dos.setCellValueFactory(new PropertyValueFactory<>("dos"));
    	dos.setMinWidth(25);
    	
    	TableColumn<CustomerBean,Integer> st=new TableColumn<CustomerBean, Integer>("Status");
    	st.setCellValueFactory(new PropertyValueFactory<>("Status"));
    	st.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,name,add,area,ct,cq,cp,bq,bp,dos,st);
    	
    	list=getArea();
    	tbl.setItems(list);
    }
    ObservableList<CustomerBean> getArea()
    {
    	list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from customers where Area=?");
   			  pst.setString(1, comboArea.getValue());
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String name=rs.getString("Cname");
   				String mob=rs.getString("Mobile");
   				String add=rs.getString("Address");
   				String area=rs.getString("Area");
   				String city=rs.getString("City");
   				float cq=rs.getFloat("cq");
   				float cp=rs.getFloat("cp");
   				float bq=rs.getFloat("bq");
   				float bp=rs.getFloat("bp");
   				Date dt=rs.getDate("dos");
   				String dos=dt.toString();
   				int st=rs.getInt("Status");
   				CustomerBean bean=new CustomerBean(mob,name,add,area,city,cq,cp,bq,bp,dos,st);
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
    
  /*  @FXML
    void doFetchComboName(KeyEvent event) 
    {
    	comboName.getItems().clear();
    	try
    	{
    		pst=con.prepareStatement("select Cname from customers where Cname like 'A%'");
    		ResultSet rs=pst.executeQuery();
    		while(rs.next())
    		{
    			comboName.getItems().add(rs.getString("Cname"));
    		}
    	}
    	catch(SQLException e){e.printStackTrace();}
    }*/

    @FXML
    void fetchAll(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboName.getSelectionModel().clearSelection();
    	comboArea.getSelectionModel().clearSelection();
    	TableColumn<CustomerBean,String> mob=new TableColumn<CustomerBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> name=new TableColumn<CustomerBean, String>("Customer Name");
    	name.setCellValueFactory(new PropertyValueFactory<>("Cname"));
    	name.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> add=new TableColumn<CustomerBean, String>("Address");
    	add.setCellValueFactory(new PropertyValueFactory<>("Address"));
    	add.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> area=new TableColumn<CustomerBean, String>("Area");
    	area.setCellValueFactory(new PropertyValueFactory<>("Area"));
    	area.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> ct=new TableColumn<CustomerBean, String>("City");
    	ct.setCellValueFactory(new PropertyValueFactory<>("City"));
    	ct.setMinWidth(50);
    	
    	TableColumn<CustomerBean,Float> cq=new TableColumn<CustomerBean, Float>("Cow");
    	cq.setCellValueFactory(new PropertyValueFactory<>("cq"));
    	cq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> cp=new TableColumn<CustomerBean, Float>("Price");
    	cp.setCellValueFactory(new PropertyValueFactory<>("cp"));
    	cp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bq=new TableColumn<CustomerBean, Float>("Buffalo");
    	bq.setCellValueFactory(new PropertyValueFactory<>("bq"));
    	bq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bp=new TableColumn<CustomerBean, Float>("Price");
    	bp.setCellValueFactory(new PropertyValueFactory<>("bp"));
    	bp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,String> dos=new TableColumn<CustomerBean, String>("Start Date");
    	dos.setCellValueFactory(new PropertyValueFactory<>("dos"));
    	dos.setMinWidth(25);
    	
    	TableColumn<CustomerBean,Integer> st=new TableColumn<CustomerBean, Integer>("Status");
    	st.setCellValueFactory(new PropertyValueFactory<>("Status"));
    	st.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,name,add,area,ct,cq,cp,bq,bp,dos,st);
    	
    	list=getAll();
    	tbl.setItems(list);
    }
    ObservableList<CustomerBean> getAll()
    {
    	list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from customers");
   			 
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String name=rs.getString("Cname");
   				String mob=rs.getString("Mobile");
   				String add=rs.getString("Address");
   				String area=rs.getString("Area");
   				String city=rs.getString("City");
   				float cq=rs.getFloat("cq");
   				float cp=rs.getFloat("cp");
   				float bq=rs.getFloat("bq");
   				float bp=rs.getFloat("bp");
   				Date dt=rs.getDate("dos");
   				String dos=dt.toString();
   				int st=rs.getInt("Status");
   				CustomerBean bean=new CustomerBean(mob,name,add,area,city,cq,cp,bq,bp,dos,st);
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
    void fetchByName(ActionEvent event)
    {
    	try
    	{
    		sound=new File("button-19.wav");
    		playSound(sound);
    	}
    	catch(Exception e){}
    	comboArea.getSelectionModel().clearSelection();
    	TableColumn<CustomerBean,String> mob=new TableColumn<CustomerBean, String>("Mobile");
    	mob.setCellValueFactory(new PropertyValueFactory<>("Mobile"));
    	mob.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> name=new TableColumn<CustomerBean, String>("Customer Name");
    	name.setCellValueFactory(new PropertyValueFactory<>("Cname"));
    	name.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> add=new TableColumn<CustomerBean, String>("Address");
    	add.setCellValueFactory(new PropertyValueFactory<>("Address"));
    	add.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> area=new TableColumn<CustomerBean, String>("Area");
    	area.setCellValueFactory(new PropertyValueFactory<>("Area"));
    	area.setMinWidth(50);
    	
    	TableColumn<CustomerBean,String> ct=new TableColumn<CustomerBean, String>("City");
    	ct.setCellValueFactory(new PropertyValueFactory<>("City"));
    	ct.setMinWidth(50);
    	
    	TableColumn<CustomerBean,Float> cq=new TableColumn<CustomerBean, Float>("Cow");
    	cq.setCellValueFactory(new PropertyValueFactory<>("cq"));
    	cq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> cp=new TableColumn<CustomerBean, Float>("Price");
    	cp.setCellValueFactory(new PropertyValueFactory<>("cp"));
    	cp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bq=new TableColumn<CustomerBean, Float>("Buffalo");
    	bq.setCellValueFactory(new PropertyValueFactory<>("bq"));
    	bq.setMinWidth(5);
    	
    	TableColumn<CustomerBean,Float> bp=new TableColumn<CustomerBean, Float>("Price");
    	bp.setCellValueFactory(new PropertyValueFactory<>("bp"));
    	bp.setMinWidth(5);
    	
    	TableColumn<CustomerBean,String> dos=new TableColumn<CustomerBean, String>("Start Date");
    	dos.setCellValueFactory(new PropertyValueFactory<>("dos"));
    	dos.setMinWidth(25);
    	
    	TableColumn<CustomerBean,Integer> st=new TableColumn<CustomerBean, Integer>("Status");
    	st.setCellValueFactory(new PropertyValueFactory<>("Status"));
    	st.setMinWidth(2);
    	
    	tbl.getColumns().clear();
    	tbl.getColumns().addAll(mob,name,add,area,ct,cq,cp,bq,bp,dos,st);
    	
    	list=getName();
    	tbl.setItems(list);
    }
    ObservableList<CustomerBean> getName()
    {
    	list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from customers where Cname=?");
   			  pst.setString(1, comboName.getValue());
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				String name=rs.getString("Cname");
   				String mob=rs.getString("Mobile");
   				String add=rs.getString("Address");
   				String area=rs.getString("Area");
   				String city=rs.getString("City");
   				float cq=rs.getFloat("cq");
   				float cp=rs.getFloat("cp");
   				float bq=rs.getFloat("bq");
   				float bp=rs.getFloat("bp");
   				Date dt=rs.getDate("dos");
   				String dos=dt.toString();
   				int st=rs.getInt("Status");
   				CustomerBean bean=new CustomerBean(mob,name,add,area,city,cq,cp,bq,bp,dos,st);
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
	void doConnect()
	{
		try 
		{
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3309/milkman assistant","root","bce");
//			System.out.println("Connection Est...");
		} 
		catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
	}

    @FXML
    void initialize() 
    {
        doConnect();
        try
        {
        	pst=con.prepareStatement("select distinct Area from customers order by Area");
        	ResultSet rs=pst.executeQuery();
        	while(rs.next())
        	{
        		comboArea.getItems().add(rs.getString("Area"));
        	}
        }
        catch(SQLException e){e.printStackTrace();}
        try
        {
        	pst=con.prepareStatement("select distinct Cname from customers order by Cname");
        	ResultSet rs=pst.executeQuery();
        	while(rs.next())
        	{
        		comboName.getItems().add(rs.getString("Cname"));
        	}
        }
        catch(SQLException e){e.printStackTrace();}
    }
}
