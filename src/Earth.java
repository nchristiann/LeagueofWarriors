import java.util.Random;

public class Earth extends Spell {
    public EarthAbilityType type;

    public Earth() {
        Random random = new Random();
        int r = random.nextInt(1, 6);
        if (r == 1) {
            this.type = EarthAbilityType.SHAI_HULUD;
            this.setDamage(30);
            this.setManaCost(25);
            this.setName("Shai Hulud");
        } else if (r == 2) {
            this.type = EarthAbilityType.GRASPING_VINES;
            this.setDamage(12);
            this.setManaCost(6);
            this.setName("Grasping Vines");
        } else if (r == 3) {
            this.type = EarthAbilityType.EARTHQUAKE;
            this.setDamage(40);
            this.setManaCost(40);
            this.setName("Earthquake");
        } else if (r == 4) {
            this.type = EarthAbilityType.TERRA_FORM;
            this.setDamage(50);
            this.setManaCost(45);
            this.setName("Terra Form");
        } else if (r == 5) {
            this.type = EarthAbilityType.INSECT_SWARM;
            this.setDamage(23);
            this.setManaCost(19);
            this.setName("Insect Swarm");
        }
    }
}
