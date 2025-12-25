public class Main {
    public static void main(String[] args) {
        AdministrativeEmployee admin = new AdministrativeEmployee();
        admin.setSsNo(1001);
        admin.setName("Anna");
        admin.setEmail("anna@uni.edu");

        ResearchAssociate ra = new ResearchAssociate();
        ra.setSsNo(2001);
        ra.setName("Margarita");
        ra.setEmail("rita@uni.edu");
        ra.setFieldOfStudy("Computer Science");

        Lecturer lecturer = new Lecturer();
        lecturer.setSsNo(1212);
        lecturer.setName("Ivan");
        lecturer.setEmail("ivan@uni.edu");
        lecturer.setFieldOfStudy("Physics");

        Faculty faculty = new Faculty();
        faculty.setName("Faculty of Computer Science");
        faculty.setDean(admin);

        Institute institute = new Institute();
        institute.setName("Voronezh State University");
        institute.setAddress("Universitetskaya Square 1");
        institute.setResearchAssociate(ra);
        faculty.addInstitute(institute);

        Course course = new Course();
        course.setId(101);
        course.setName("Design of information systems");
        course.setHours(72.0f);

        Project project = new Project();
        project.setName("AI Lab Project");
        project.setHours(200);

        Participation participation = new Participation();
        participation.setHours(120);
        participation.setParticipant(ra);
        participation.setProject(project);

        System.out.println("Admin: ssNo=" + admin.getSsNo() + ", name=" + admin.getName() + ", email=" + admin.getEmail());
        System.out.println("ResearchAssociate: ssNo=" + ra.getSsNo() + ", name=" + ra.getName()
                + ", email=" + ra.getEmail() + ", field=" + ra.getFieldOfStudy());
        System.out.println("Lecturer: ssNo=" + lecturer.getSsNo() + ", name=" + lecturer.getName()
                + ", email=" + lecturer.getEmail() + ", field=" + lecturer.getFieldOfStudy());
        System.out.println("Faculty: name=" + faculty.getName());
        System.out.println("Institute: name=" + institute.getName() + ", address=" + institute.getAddress());
        System.out.println("Course: id=" + course.getId() + ", name=" + course.getName() + ", hours=" + course.getHours());
        System.out.println("Project: name=" + project.getName());
        System.out.println("Participation: hours=" + participation.getHours());

        faculty.addInstitute(institute);
        faculty.removeInstitute(institute);

        institute.hireResearchAssociate(ra);
        project.startProject();
        project.finishProject();

        institute.hireLecturer(lecturer);
        lecturer.startTeaching(course);
        lecturer.finishTeaching(course);
        institute.fireLecturer();

    }
}
