package lists.combos;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.input.MouseEvent;

public class lists_combosController 
 {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> comboo;

    @FXML
    private ListView<String> listt;

    @FXML
    private Label lblSelected;

    @FXML
    void doDelSelected(ActionEvent event) {
    	ObservableList<String>all=	listt.getSelectionModel().getSelectedItems();
    	listt.getItems().removeAll(all);
        
    }

    @FXML
    void doDelete(MouseEvent event) 
    {
    	if(event.getClickCount()==2)
    	{
    		int indx=listt.getSelectionModel().getSelectedIndex();
    		listt.getItems().remove(indx);
    	}
    }

    @FXML
    void doFill(ActionEvent event) {
    	//if(comboo.getSelectionModel().getSelectedIndex()==1)
    	listt.getItems().clear();
    	if(comboo.getSelectionModel().getSelectedItem().equals("Burger"))
    	{
    		listt.getItems().addAll("Allo Tiki","Veg Burger","Non-Veg Burger");
    	}
    	else
    		if(comboo.getSelectionModel().getSelectedItem().equals("Pizza"))
        	{
        		listt.getItems().add("Small Pizza");
        		listt.getItems().add("Med Pizza");
        		listt.getItems().add("Large Pizza");
        		
        	}
    }

    @FXML
    void doShow(ActionEvent event) 
    {
    ObservableList<String>all=	listt.getSelectionModel().getSelectedItems();
    
    ObservableList<Integer>ind=	listt.getSelectionModel().getSelectedIndices();
    System.out.println(ind.toString());
    
    //lblSelected.setText(all.toString());
    String al="";
    for (String string : all)
    {
		al=al+string+",";
	}
    	lblSelected.setText(al.substring(0,al.length()-1));
    }

    @FXML
    void initialize() {
    	listt.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        ArrayList<String> items=new ArrayList<String>(Arrays.asList("select","Burger","Pizza"));
        comboo.getItems().addAll(items);
        comboo.getSelectionModel().select(1);
    }
}
