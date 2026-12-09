package object;

public class Student {
    private String name;
    private int age;
    public Student() { }
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Student student) {
            return name.equals(student.name) && age == student.age;
        }
        return false;
    }
}
