package org.harry.simple;

public class Client {
    public static void main(String[] args) {
        weapon w1 = WeaponFactory.get("TANK");
        w1.attack();

        weapon w2 = WeaponFactory.get("FIGHTER");
        w2.attack();

        weapon w3 = WeaponFactory.get("DAGGER");
        w3.attack();
    }
}
