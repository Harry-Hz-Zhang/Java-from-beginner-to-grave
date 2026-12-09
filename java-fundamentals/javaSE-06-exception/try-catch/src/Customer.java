public class Customer {
    private String name;
    private int age;

    public Customer() {};

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws IllegalNameException {
        if (name == null) {
            throw new IllegalNameException("no name");
        }
        if (name.isEmpty()) {
            throw new IllegalNameException("no name");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws IllegalAgeException {
        if (!(age >= 1 && age <= 100) ) {
            throw new IllegalAgeException("年龄非法");
        }
        this.age = age;
    }
}
