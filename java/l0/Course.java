import java.util.Vector;

public class Course {
	private int id;
	private String name;
	private float hours;
	public Vector<Lecturer> lecturers = new Vector<Lecturer>();

	public Course(int id, String name, float hours) {
		this.id = id;
		this.name = name;
		this.hours = hours;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public float getHours() {
		return hours;
	}

	public Vector<Lecturer> getLecturers() {
		return lecturers;
	}
}
