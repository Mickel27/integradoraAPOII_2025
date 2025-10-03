package model;

public class Food extends Item {
    private String name;
    private int value;

    public Food(String name, int value) {
        super(name, value);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}