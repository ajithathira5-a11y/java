package oops;

class dfsdg
{
	private String stname = "asa";
	private int stid= 43;
	
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	public int getStid() {
		return stid;
	}
	public void setStid(int stid) {
		this.stid = stid;
	}
	
	
}

public class geter {

	public static void main(String[] args) {
		
		dfsdg ob = new dfsdg();
		ob.setStname("cscs");
		System.out.println(ob.getStname());
		

	}

}
