import java.util.ArrayList;
import java.util.Random;

public class Enemy extends Entity{
    public int playerStrength;
    public Enemy(int health, int mana){
        super(health, mana);
        Random random = new Random();
        int rand = random.nextInt(0, 3);
        switch(rand){
            case 0:
                immuneFire = true;
                break;
            case 1:
                immuneIce = true;
                break;
            case 2:
                immuneEarth = true;
                break;
        }
    }

    public int getDamage(){
        Random random = new Random();
        int r = random.nextInt(0, 2);
        if(r == 0){
            return random.nextInt(18,31);
        }
        else{
            return random.nextInt(8,13) * 2;
        }
    }

    public void recieveDamage(int damage){
        Random random = new Random();
        int r = random.nextInt(0, 2);
        if(r == 0){
            health -= damage;
        }
        else{
            health -= damage * 2;
        }
    }
}
