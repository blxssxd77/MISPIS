import java.util.Vector;

public class Faculty {
	private String name;
	public Employee dean;
	public University university;
	public Vector<Institute> institutes = new Vector<Institute>();

	public Faculty(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void addInstitute(Institute institute) {
		if (institute != null && !institutes.contains(institute)) {
			institutes.add(institute);
			institute.faculty = this;
		}
	}

	public void setDean(Employee dean) {
		this.dean = dean;
		if (dean != null) {
			dean.leads = this;
		}
	}

	public Employee getDean() {
		return dean;
	}

	public Vector<Institute> getInstitutes() {
		return institutes;
	}
}
