package lab_exam;

public class truck {
	private String platenum;
	private String driver;
	
	public truck(String platenum ,String driver) {
		
		this.platenum = platenum;
		this.driver = driver;
		
	}
	@Override
	public String toString() {
		return  platenum + " | " + driver; 
		
		
	}
	
}
