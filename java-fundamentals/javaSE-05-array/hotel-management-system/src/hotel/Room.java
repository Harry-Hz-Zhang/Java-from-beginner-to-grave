package hotel;

public class Room {
    private int id;
    private String type;
    private boolean status;

    public Room() { }
    public Room(int id, String type, boolean status) {
        this.id = id;
        this.type = type;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "[" + this.id + ", " + this.type + ", " + (this.status ? "占用" : "空闲") + "]";
    }
}
