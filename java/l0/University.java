import java.util.Vector;

public class University {
	public Vector<Faculty> faculties = new Vector<Faculty>();

	public void addFaculty(Faculty faculty) {
		if (faculty != null && !faculties.contains(faculty)) {
			faculties.add(faculty);
			faculty.university = this;
		}
	}

	public int getEmployeeCount() {
		return Employee.counter;
	}

	public Vector<Faculty> getFaculties() {
		return faculties;
	}
}
