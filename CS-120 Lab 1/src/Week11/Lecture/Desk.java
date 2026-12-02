package Week11.Lecture;

import java.io.Serializable;
import java.util.Objects;

public class Desk implements Serializable {
    private static final long serialVersionUID = 1L;
    private String type;
    private String color;
    private int size;

    public Desk() {
        type = null;
        color = null;
        size = 0;
    }

    public Desk(String type, String color, int size) {
        this.type = type;
        this.color = color;
        setSize(size);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        if (size < 0){
            this.size = 0;
        }else {
            this.size = size;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Desk desk)) return false;
        return size == desk.size && Objects.equals((type + " ").toLowerCase(), (desk.type + " ").toLowerCase()) && Objects.equals((color + " ").toLowerCase(), (desk.color + " ").toLowerCase());
    }

    @Override
    public String toString() {
        return "Desk{" +
                "type='" + type + '\'' +
                ", color='" + color + '\'' +
                ", size=" + size +
                '}';
    }


}
