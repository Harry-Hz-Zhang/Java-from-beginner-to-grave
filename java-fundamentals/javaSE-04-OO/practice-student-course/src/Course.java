public class Course {
    private final String name;
    private final String id;
    private final String college;
    private final String teacher;
    private final int credits;

    public Course(String name, String id, String college, String teacher, int credits) {
        this.name = name;
        this.id = id;
        this.college = college;
        this.teacher = teacher;
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "课程名称：" + name
                + "，课程编号：" + id
                + "，所属学院：" + college
                + "，授课老师：" + teacher
                + "，课程学分：" + credits;
    }
}
