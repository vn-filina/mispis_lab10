public class ResearchAssociate extends Employee {

	private String fieldOfStudy;

	public ResearchAssociate() {
		super();
	}

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
	}

	public String getFieldOfStudy() {
		return fieldOfStudy;
	}

	public void setFieldOfStudy(String fieldOfStudy) {
		this.fieldOfStudy = fieldOfStudy;
	}

	@Override
	public String toString() {
		return "ResearchAssociate{" +
				"ssNo=" + getSsNo() +
				", name='" + getName() + '\'' +
				", email='" + getEmail() + '\'' +
				", fieldOfStudy='" + fieldOfStudy + '\'' +
				'}';
	}
}
