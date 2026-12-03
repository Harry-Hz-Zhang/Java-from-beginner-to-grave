public class Computer implements Usb {
    @Override
    public void read() {
        System.out.println("Computer read");
    }
    @Override
    public void write() {
        System.out.println("Computer write");
    }
}
