package routineRegister;

public class RoutineBean 
{
//	String Mobile;
	float cq,bq;
	int Day;
	public RoutineBean(){}
	public RoutineBean(float cq, float bq, int day) {
		super();
		this.cq = cq;
		this.bq = bq;
		Day = day;
	}
	public float getCq() {
		return cq;
	}
	public void setCq(float cq) {
		this.cq = cq;
	}
	public float getBq() {
		return bq;
	}
	public void setBq(float bq) {
		this.bq = bq;
	}
	public int getDay() {
		return Day;
	}
	public void setDay(int day) {
		Day = day;
	}
}
