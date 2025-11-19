import java.util.Random;

public class Mage extends Character{
    public Mage(String name, int currentExperience, int level){
        super(name, currentExperience, level);
        this.immuneIce = true;
        this.strength = 3 * level;
        this.dexterity = 3 * level;
        this.charisma = 8 * level;
    }

    public void recieveDamage(int damage){
        this.health -= damage;
    }

    public int getDamage(){
        Random random = new Random();
        int maxDamage = Math.max(1, strength + 1);
        return random.nextInt(1, maxDamage);
    }
}
