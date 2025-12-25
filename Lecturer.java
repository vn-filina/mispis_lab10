public class Lecturer extends ResearchAssociate {

    public Lecturer() {
        super();
    }

    public void startTeaching(Course course) { }

    public void finishTeaching(Course course) { }


    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }
}
