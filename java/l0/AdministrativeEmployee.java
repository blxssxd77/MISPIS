public class AdministrativeEmployee extends Employee {
	private String position;

	public AdministrativeEmployee(int ssNo, String name, String email, String position) {
		super(ssNo, name, email);
		this.position = position;
	}

	public String getPosition() {
		return position;
	}
}
