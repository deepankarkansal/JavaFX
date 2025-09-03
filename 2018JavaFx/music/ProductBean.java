package tableview.export.excel.music;

public class ProductBean
{
	int pid;
	float price;
	String pname;
	String dop;
	public ProductBean(){}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getDop() {
		return dop;
	}
	public void setDop(String dop) {
		this.dop = dop;
	}
	public ProductBean(int pid, float price, String pname, String dop) {
		super();
		this.pid = pid;
		this.price = price;
		this.pname = pname;
		this.dop = dop;
	}
	
	

}
