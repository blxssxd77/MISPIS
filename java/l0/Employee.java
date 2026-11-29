public abstract class Employee {
	private int ssNo;
	private String name;
	private String email;
	public static int counter;
	public Faculty leads;

	public Employee(int ssNo, String name, String email) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
		counter++;
	}

	public int getSsNo() {
		return ssNo;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
