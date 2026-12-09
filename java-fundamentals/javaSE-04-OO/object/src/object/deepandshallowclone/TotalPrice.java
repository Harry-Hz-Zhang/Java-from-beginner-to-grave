package object.deepandshallowclone;

public class TotalPrice implements Cloneable {
    private int number;

    public TotalPrice(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public TotalPrice clone() throws CloneNotSupportedException {
        return (TotalPrice) super.clone();
    }

    @Override
    public String toString() {
        return "TotalPrice{number=" + number + '}';
    }
}
