// Superclass Monster
public class Monster {

    // atribut protected agar bisa diwarisi subclass
    protected String name;
    protected int baseHp;

    // Constructor untuk mengisi name dan baseHp
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    // Method suara monster
    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}