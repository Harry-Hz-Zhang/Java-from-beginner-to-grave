public class Student {
    private final String name;
    private final String id;
    private Course course;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public boolean enroll(Course course) {
        if (course == null || this.course != null) {
            return false;
        }

        this.course = course;
        return true;
    }

    public void dropCourse() {
        this.course = null;
    }

    public void printCourseInfo() {
        System.out.println("学生：" + name + "，学号：" + id);

        if (course == null) {
            System.out.println("未选课");
            return;
        }

        System.out.println(course);
    }
}
