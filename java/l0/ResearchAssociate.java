import java.util.Vector;

public class ResearchAssociate extends Employee {
	private String fieldOfStudy;
	public Vector<Institute> institutes = new Vector<Institute>();
	public Vector<Participation> participations = new Vector<Participation>();

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
	}

	public String getFieldOfStudy() {
		return fieldOfStudy;
	}

	public void joinProject(Project project, int hours) {
		if (project == null) {
			return;
		}
		Participation participation = new Participation(hours, this, project);
		participations.add(participation);
		project.participations.add(participation);
	}

	public void attachToInstitute(Institute institute) {
		if (institute == null) {
			return;
		}
		if (!institutes.contains(institute)) {
			institutes.add(institute);
		}
		institute.addResearcher(this);
	}

	public Vector<Institute> getInstitutes() {
		return institutes;
	}

	public Vector<Participation> getParticipations() {
		return participations;
	}
}
