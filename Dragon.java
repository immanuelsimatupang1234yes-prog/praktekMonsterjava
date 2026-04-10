// Dragon mewarisi Monster
public class Dragon extends Monster {

    // atribut tambahan khusus Dragon
    private int fireDamage;

    // Constructor Dragon
    public Dragon(String name, int baseHp, int fireDamage) {

        // Memanggil constructor Monster
        super(name, baseHp);

        // Mengisi fireDamage milik Dragon
        this.fireDamage = fireDamage;
    }

    // Override method monsterSound
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api! Damage: " + fireDamage);
    }
}