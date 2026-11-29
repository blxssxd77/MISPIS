public class Participation {
	private int hours;
	public ResearchAssociate researcher;
	public Project project;

	public Participation(int hours, ResearchAssociate researcher, Project project) {
		this.hours = hours;
		this.researcher = researcher;
		this.project = project;
	}

	public int getHours() {
		return hours;
	}

	public ResearchAssociate getResearcher() {
		return researcher;
	}

	public Project getProject() {
		return project;
	}
}
