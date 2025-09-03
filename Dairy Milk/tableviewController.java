package tableview.lect;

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

    
    @FXML
    void doComboFetch(ActionEvent event)
    {
    	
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
    	
    	ObservableList<ProductBean> list=getRecordsFromTableSome(comboProduct.getValue());
    						//tbl.setItems(null);
    	tbl.setItems(list);
    }

    @FXML
    void doPnameFetch(ActionEvent event)
    {
    	

    }
    ObservableList<ProductBean> getRecordsFromTableSome(String pnam)
   	{
   		ObservableList<ProductBean> list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from products_table where pname=?");
   			  pst.setString(1, pnam);
   			 
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				int pid=rs.getInt("pid");
   				float price=rs.getFloat("price");
   				String pname=rs.getString("pname");
   				Date dop=rs.getDate("dop");
   				
   				String dopp=dop.toString();
   				
   				ProductBean bean=new ProductBean(pid, price,pname, dopp);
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
    //=============================
    
    @FXML
    void doAllFetch(ActionEvent event) 
    {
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
    	
    	ObservableList<ProductBean> list=getRecordsFromTable();
    	tbl.setItems(list);

    }

    ObservableList<ProductBean> getRecordsFromTable()
   	{
   		ObservableList<ProductBean> list=FXCollections.observableArrayList();
   		
   		try {
   			  pst=con.prepareStatement("select * from products_table");
   			 
   			ResultSet rs=  pst.executeQuery();
   			while(rs.next())
   			{
   				int pid=rs.getInt("pid");
   				float price=rs.getFloat("price");
   				String pname=rs.getString("pname");
   				Date dop=rs.getDate("dop");
   				
   				String dopp=dop.toString();
   				
   				ProductBean bean=new ProductBean(pid, price,pname, dopp);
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
			con=DriverManager.getConnection("jdbc:mysql://localhost:3309/javafx","root","bce");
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
