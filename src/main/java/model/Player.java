package model;

import java.util.LinkedList;

public class Player {

    private int x;
    private int y;
    private int health;
    private LinkedList<Item> inventory;
    private LinkedList<Weapon> weapons;

    public Player(int x, int y, int health, LinkedList<Item> inventory) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.inventory = inventory;
    }

    public void move(char dir) {
        switch (dir) {
            case 'w':
                y++;
                break;
            case 'a':
                x--;
                break;
            case 's':
                y--;
                break;
            case 'd':
                x++;
                break;
            default:
                break;
        }
    }
    
    public void heal(Item item) {
        health+=item.getValue();
    }

    public boolean isDead() {
        return health<=0;
    }

    public void takeDamage() {
        // TODO - implement Player.takeDamage
        throw new UnsupportedOperationException();
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public LinkedList<Item> getInventory() {
        return inventory;
    }

    public void setInventory(LinkedList<Item> inventory) {
        this.inventory = inventory;
    }
}