public class Main {
    public static void main(String[] args) {

        // Membuat objek Goblin
        Goblin goblin = new Goblin("Goblin Hijau", 50);

        // Membuat objek Dragon
        Dragon dragon = new Dragon("Dragon Merah", 300, 100);

        // Memanggil method monsterSound milik Goblin
        goblin.monsterSound();

        // Memanggil method monsterSound milik Dragon
        dragon.monsterSound();
    }
}