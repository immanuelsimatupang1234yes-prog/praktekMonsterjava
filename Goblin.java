// Goblin mewarisi Monster
public class Goblin extends Monster {

    // Constructor Goblin
    public Goblin(String name, int baseHp) {

        // Memanggil constructor milik class Monster
        // untuk mengisi atribut name dan baseHp
        super(name, baseHp);
    }

    // Override method monsterSound
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}