package lab_exam;

public class item {
	private String code;
	private String name;
	private int qty;
	
	public item(String code,String name,int qty) {
		this.code = code;
		this.name = name;
		this.qty = qty;
		
		
	}
	@Override
	public String toString() {
		return code + " | " + name +"    |" + qty;
		
		
	}
	
	
}
