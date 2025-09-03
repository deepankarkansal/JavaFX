    	

package filechooser;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

public class fileChooserUIController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView prev;

    @FXML
    private Label path;

    Connection con;
    PreparedStatement pst;
    
    @FXML
    private Button btnSave;
    
    String filePath;
    
    File file;
    @FXML
    void doChoice(ActionEvent event) {

    	FileChooser chooser=new FileChooser();
    	    	
    	chooser.setTitle("Select Profile Pic:");
    	
    	chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("All Images", "*.*"),
                new FileChooser.ExtensionFilter("JPG", "*.jpg"),
                new FileChooser.ExtensionFilter("PNG", "*.png")
            );
    	 file=chooser.showOpenDialog(null);
    	filePath=file.getAbsolutePath();
    	path.setText(filePath);
    	
    	try {
    		FileInputStream fis=new FileInputStream(file);
			prev.setImage(new Image(fis));
		} 
    	catch (FileNotFoundException e) {	e.printStackTrace();}

    }

    @FXML
    public void doSave(ActionEvent event )
    {
    	try {
				pst=con.prepareStatement("insert into pics_table values(?,?)");
				pst.setString(1, filePath);
				
				//File image=new File(filePath);
				FileInputStream stream=new FileInputStream(file);
				pst.setBinaryStream(2, (InputStream) stream, (int)(file.length()));
				pst.executeUpdate();
				path.setText("Record Saved...");
			} 
    	catch (Exception e) {e.printStackTrace();}
    	
    }
    public void doReadImages(ActionEvent event )
    {
    	try {
				pst=con.prepareStatement("select * from pics_table");
				
				ResultSet rs=pst.executeQuery();
				rs.next();
				java.sql.Blob bl= rs.getBlob(1);	
			byte[] ary=	bl.getBytes(1, (int)bl.length());
				
			ByteArrayInputStream ba=new ByteArrayInputStream(ary);
			prev.setImage(new Image(ba));
				
				
				
			} 
    	catch (Exception e) {e.printStackTrace();}
    	
    }
    void doConnect()
    {
    	try {
			
    		Class.forName("com.mysql.jdbc.Driver");
    		con=DriverManager.getConnection("jdbc:mysql://localhost/jan2018java","root","bce");
    		System.out.println("Connection established");
 		}
    	catch (Exception e) 
    	{	e.printStackTrace();	}
    	
    }
    @FXML
    void initialize()
    {
    	doConnect();
    }
}
