import java.util.Vector;

public class Institute {
	private String name;
	private String address;
	public Faculty faculty;
	public Vector<ResearchAssociate> researchers = new Vector<ResearchAssociate>();

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public void addResearcher(ResearchAssociate researcher) {
		if (researcher != null && !researchers.contains(researcher)) {
			researchers.add(researcher);
		}
	}

	public Vector<ResearchAssociate> getResearchers() {
		return researchers;
	}
}
