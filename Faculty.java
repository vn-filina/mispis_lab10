import java.util.ArrayList;
import java.util.List;

public class Faculty {

	private String name;
	private Employee dean;

	private final List<Institute> institutes;

	public Faculty() {
		this.institutes = new ArrayList<>();
	}

	public Faculty(String name, Employee dean) {
		this.name = name;
		this.dean = dean;
		this.institutes = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Employee getDean() {
		return dean;
	}

	public void setDean(Employee dean) {
		this.dean = dean;
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	public void addInstitute(Institute institute) {
		this.institutes.add(institute);
	}

	public void removeInstitute(Institute institute) {
		institutes.remove(institute);
	}



	@Override
	public String toString() {
		return "Faculty{" +
				"name='" + name + '\'' +
				", dean=" + (dean != null ? dean.getName() : "null") +
				", institutesCount=" + institutes.size() +
				'}';
	}
}
