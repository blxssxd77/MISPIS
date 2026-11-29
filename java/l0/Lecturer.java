import java.util.Vector;

public class Lecturer extends ResearchAssociate {
	public Vector<Course> teaches = new Vector<Course>();

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email, fieldOfStudy);
	}

	public void addCourse(Course course) {
		if (course != null && !teaches.contains(course)) {
			teaches.add(course);
			course.lecturers.add(this);
		}
	}

	public Vector<Course> getTeaches() {
		return teaches;
	}
}
