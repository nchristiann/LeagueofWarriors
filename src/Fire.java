import java.util.Random;

public class Fire extends Spell {
    public FireAbilityType type;

    public Fire() {
        Random random = new Random();
        int r = random.nextInt(1, 6);
        if (r == 1) {
            this.type = FireAbilityType.IGNITE;
            this.setDamage(30);
            this.setManaCost(25);
            this.setName("Ignite");
        } else if (r == 2) {
            this.type = FireAbilityType.SCORCH;
            this.setDamage(12);
            this.setManaCost(6);
            this.setName("Scorch");
        } else if (r == 3) {
            this.type = FireAbilityType.PYROBLAST;
            this.setDamage(40);
            this.setManaCost(40);
            this.setName("Pyroblast");
        } else if (r == 4) {
            this.type = FireAbilityType.SOLAR_FLARE;
            this.setDamage(50);
            this.setManaCost(45);
            this.setName("Solar Flare");
        } else if (r == 5) {
            this.type = FireAbilityType.FIRESTORM;
            this.setDamage(23);
            this.setManaCost(19);
            this.setName("Firestorm");
        }
    }
}
