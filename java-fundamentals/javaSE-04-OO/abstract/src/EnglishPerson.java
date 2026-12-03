public class EnglishPerson extends Person {
    public EnglishPerson(){
        super();
    }

    public EnglishPerson(String name) {
        super(name);
    }

    @Override
    public void greet() {
        System.out.println("Hello, My name is " + this.getName());
    }
}
