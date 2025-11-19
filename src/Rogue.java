import java.util.Random;

public class Rogue extends Character{
    public Rogue(String name, int currentExperience, int level){
        super(name, currentExperience, level);
        this.immuneEarth = true;
        this.strength = 4 * level;
        this.dexterity = 6 * level;
        this.charisma = 2 * level;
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
