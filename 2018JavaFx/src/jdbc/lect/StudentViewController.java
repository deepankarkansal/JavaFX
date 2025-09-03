package jdbc.lect;

import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class StudentViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> txtRoll;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPer;
    
    @FXML
    private Label result;

    PreparedStatement pst;
    Connection con;
    void doConnection()
    {
    	try{
    	Class.forName("com.mysql.jdbc.Driver");//load mysql driver
		
		con=DriverManager.getConnection("jdbc:mysql://localhost/jan2018java",data.uid,data.pwd);//establish connection
		System.out.println("Connected");
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    }
    @FXML
    void doSave(ActionEvent event)
    {
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("insert into studentss(rollno,sname,per,doa) values(?,?,?,current_date)");
			pst.setInt(1,Integer.parseInt(txtRoll.getSelectionModel().getSelectedItem()));
			pst.setString(2,txtName.getText());
			pst.setFloat(3,Float.parseFloat(txtPer.getText()));
			pst.executeUpdate();
			result.setText("Saved");
			fillRollNO();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

    }
    
    @FXML
    void doDelete(ActionEvent event) 
    {
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("delete from studentss where rollno=?");
			
			pst.setInt(1,Integer.parseInt(txtRoll.getSelectionModel().getSelectedItem()));
			
			
			int count=pst.executeUpdate();
			if(count==0)
				result.setText("Invalid Id");
			else
				result.setText(count+" Records Deleted");
			fillRollNO();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

    }

    @FXML
    void doSearch(ActionEvent event)
    {
    	System.out.println("1");
    	doSearch();
    }

    void doSearch()
    {
    	
    	if(txtRoll.getSelectionModel().getSelectedItem()==null)
    		return;
    	
    	
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("select * from studentss where rollno=?");
			pst.setInt(1, Integer.parseInt(txtRoll.getSelectionModel().getSelectedItem()));
			
			ResultSet rs=	pst.executeQuery();
			boolean jasus=true;
			while(rs.next())
			{
				jasus=false;
				int r=rs.getInt("rollno");
				float per=rs.getFloat("per");
				String name=rs.getString("sname");
				Date doa=rs.getDate("doa");
				System.out.println(r+"  "+per+"  "+name+"  "+doa);
				txtName.setText(name);
				txtPer.setText(String.valueOf(per));
			}
			if(jasus==true)
				result.setText("Invalid ID...");
		 
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    }
    @FXML
    void doShowAll(ActionEvent event) {
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("select * from studentss");
			ResultSet rs=	pst.executeQuery();
			while(rs.next())
			{
				int r=rs.getInt("rollno");
				float per=rs.getFloat("per");
				String name=rs.getString("sname");
				Date doa=rs.getDate("doa");
				System.out.println(r+"  "+per+"  "+name+"  "+doa);
				
			}
		 
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    }

    
    @FXML
    void doUpdate(ActionEvent event) {
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("update studentss set sname=?,per=? where rollno=?");
			
			pst.setInt(3,Integer.parseInt(txtRoll.getSelectionModel().getSelectedItem()));
			pst.setString(1,txtName.getText());
			pst.setFloat(2,Float.parseFloat(txtPer.getText()));
			
			int count=pst.executeUpdate();
			if(count==0)
				result.setText("Invalid Id");
			else
				result.setText("Updated");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    ArrayList<String>rolls;
    void fillRollNO()
    {
    	rolls=new ArrayList<String>();
    	txtRoll.getItems().clear();
    	try {
    		
    		//?: in parameters
			pst=con.prepareStatement("select distinct rollno from studentss");
			ResultSet rs=	pst.executeQuery();
			while(rs.next())
			{
				int r=rs.getInt("rollno");
				rolls.add(String.valueOf(r));
				
				
			}
			txtRoll.getItems().addAll(rolls);
		 
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    }
    @FXML
    void doFechRecord(MouseEvent event)
    {
    	System.out.println("######");
    	doSearch();
    }

    @FXML
    void initialize()
    {
        doConnection();
        fillRollNO();
    }
}









