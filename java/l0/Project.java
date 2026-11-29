import java.util.Date;
import java.util.Vector;

public class Project {
	private String name;
	private Date start;
	private Date end;
	public Vector<Participation> participations = new Vector<Participation>();

	public Project(String name, Date start, Date end) {
		this.name = name;
		this.start = start;
		this.end = end;
	}

	public String getName() {
		return name;
	}

	public Date getStart() {
		return start;
	}

	public Date getEnd() {
		return end;
	}

	public Vector<Participation> getParticipations() {
		return participations;
	}
}
