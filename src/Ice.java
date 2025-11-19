import java.util.Random;


public class Ice extends Spell {
    public IceAbilityType type;
    public Ice() {
        Random random = new Random();
        int r = random.nextInt(1, 6);
        if(r == 1){
            this.type = IceAbilityType.FROSTBITE;
            this.setDamage(30);
            this.setManaCost(25);
            this.setName("Frostbite");
        }
        else if(r == 2){
            this.type = IceAbilityType.ICE_SHARD;
            this.setDamage(12);
            this.setManaCost(6);
            this.setName("Ice Shard");
        }
        else if(r == 3){
            this.type = IceAbilityType.BLIZZARD;
            this.setDamage(40);
            this.setManaCost(40);
            this.setName("Blizzard");

        }
        else if(r == 4){
            this.type = IceAbilityType.FROZEN_TOMB;
            this.setDamage(50);
            this.setManaCost(45);
            this.setName("Frozen Tomb");
        }
        else if(r == 5){
            this.type = IceAbilityType.PIllAR_OF_FROST;
            this.setDamage(23);
            this.setManaCost(19);
            this.setName("Pillar of Frost");
        }
    }

}
