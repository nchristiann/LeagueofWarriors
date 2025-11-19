import java.util.Random;

public class Warrior extends Character{
    public Warrior(String name, int currentExperience, int level){
        super(name, currentExperience, level);
        this.immuneFire = true;
        this.strength = 6 * level;
        this.dexterity = 3 * level;
        this.charisma = 3 * level;
    }

    public void recieveDamage(int damage){
        this.health -= damage;
    }

    public int getDamage(){
        Random random = new Random();
        int maxDamage = Math.max( 1, strength + 1);
        return random.nextInt(1, maxDamage);
    }
}
