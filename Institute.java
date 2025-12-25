public class Institute {

	private String name;
	private String address;

	private ResearchAssociate researchAssociate;

	public Institute() {
	}

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public ResearchAssociate getResearchAssociate() {
		return researchAssociate;
	}

	public void setResearchAssociate(ResearchAssociate researchAssociate) {
		this.researchAssociate = researchAssociate;
	}

	public void hireResearchAssociate(ResearchAssociate ra) {
		this.researchAssociate = ra;
	}

	public void fireResearchAssociate() {
		this.researchAssociate = null;
	}

	public void hireLecturer(Lecturer lecturer) {
	}

	public void fireLecturer() {
	}


	public void startProject(Project project) {
		project.startProject();
	}

	public void finishProject(Project project) {
		project.finishProject();
	}


	public void startTeaching(Lecturer lecturer, Course course) {
		lecturer.startTeaching(course);
	}

	public void finishTeaching(Lecturer lecturer, Course course) {
		lecturer.finishTeaching(course);
	}



	@Override
	public String toString() {
		return "Institute{" +
				"name='" + name + '\'' +
				", address='" + address + '\'' +
				", researchAssociate=" + (researchAssociate != null ? researchAssociate.getName() : "null") +
				'}';
	}
}
