public class Participation {

	private int hours;
	private ResearchAssociate participant;
	private Project project;

	public Participation() {
	}

	public Participation(int hours) {
		this.hours = hours;
	}

	public Participation(int hours, ResearchAssociate participant, Project project) {
		this.hours = hours;
		this.participant = participant;
		this.project = project;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public ResearchAssociate getParticipant() {
		return participant;
	}

	public void setParticipant(ResearchAssociate participant) {
		this.participant = participant;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	@Override
	public String toString() {
		return "Participation{" +
				"hours=" + hours +
				", participant=" + (participant != null ? participant.getName() : "null") +
				", project=" + (project != null ? project.getName() : "null") +
				'}';
	}
}
