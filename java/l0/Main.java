import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

		University university = new University();

		System.out.print("University faculty name: ");
		Faculty faculty = new Faculty(sc.nextLine());
		university.addFaculty(faculty);

		System.out.print("Institute name: ");
		String instituteName = sc.nextLine();
		System.out.print("Institute address: ");
		String instituteAddress = sc.nextLine();
		Institute institute = new Institute(instituteName, instituteAddress);
		faculty.addInstitute(institute);

		System.out.print("Dean name: ");
		String deanName = sc.nextLine();
		System.out.print("Dean email: ");
		String deanEmail = sc.nextLine();
		System.out.print("Dean position: ");
		String deanPosition = sc.nextLine();
		AdministrativeEmployee dean = new AdministrativeEmployee(1001, deanName, deanEmail, deanPosition);
		faculty.setDean(dean);

		System.out.print("Researcher name: ");
		String researcherName = sc.nextLine();
		System.out.print("Researcher email: ");
		String researcherEmail = sc.nextLine();
		System.out.print("Researcher field of study: ");
		String fieldOfStudy = sc.nextLine();
		ResearchAssociate researcher = new ResearchAssociate(2001, researcherName, researcherEmail, fieldOfStudy);
		researcher.attachToInstitute(institute);

		System.out.print("Project name: ");
		String projectName = sc.nextLine();
		Date start = parseDate(df, "2026-01-10");
		Date end = parseDate(df, "2026-12-20");
		Project project = new Project(projectName, start, end);

		System.out.print("Hours on project: ");
		int hoursOnProject = Integer.parseInt(sc.nextLine());
		researcher.joinProject(project, hoursOnProject);

		System.out.print("Lecturer name: ");
		String lecturerName = sc.nextLine();
		System.out.print("Lecturer email: ");
		String lecturerEmail = sc.nextLine();
		Lecturer lecturer = new Lecturer(3001, lecturerName, lecturerEmail, "Computer Science");
		lecturer.attachToInstitute(institute);

		System.out.print("Course name: ");
		String courseName = sc.nextLine();
		System.out.print("Course weekly hours: ");
		float weeklyHours = Float.parseFloat(sc.nextLine());
		Course course = new Course(101, courseName, weeklyHours);
		lecturer.addCourse(course);

		System.out.println();
		System.out.println("=== University information system ===");
		System.out.println("Faculty: " + faculty.getName());
		System.out.println("Institute: " + institute.getName() + " (" + institute.getAddress() + ")");
		System.out.println("Dean: " + dean.getName() + ", " + dean.getPosition() + ", " + dean.getEmail());
		System.out.println("Researcher: " + researcher.getName() + ", field: " + researcher.getFieldOfStudy());
		System.out.println("Project: " + project.getName() + ", hours: " + hoursOnProject);
		System.out.println("Lecturer: " + lecturer.getName());
		System.out.println("Course: " + course.getId() + " " + course.getName() + ", weekly hours: " + course.getHours());
		System.out.println("Employees total: " + university.getEmployeeCount());
		System.out.println("(Employee.counter = " + Employee.counter + ")");

		sc.close();
	}

	private static Date parseDate(SimpleDateFormat df, String value) {
		try {
			return df.parse(value);
		} catch (ParseException e) {
			return new Date();
		}
	}
}
