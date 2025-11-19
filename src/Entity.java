import java.util.ArrayList;
import java.util.List;
import java.util.Random;

abstract class Entity implements Battle, Element<Entity> {
    boolean immuneFire;
    boolean immuneIce;
    boolean immuneEarth;

    public int health;
    public int mana;

    public int maxHealth;
    public int maxMana;

    public List<Spell> abilities;

    public Entity(int health, int mana){
        this.health = health;
        this.mana = mana;
        this.maxHealth = 100;
        this.maxMana = 100;
        this.abilities = new ArrayList<Spell>();
        this.immuneFire = false;
        this.immuneIce = false;
        this.immuneEarth = false;
        setAbilities();
    }

    public void setAbilities(){
        Random random = new Random();
        int num_abilities = random.nextInt(3, 7);

        if(Entity.this instanceof Enemy){
            for(int i = 0; i < num_abilities; i++){
                int ability = random.nextInt(0, 3);
                switch(ability){
                    case 0:
                        abilities.add(new Fire());
                        break;
                    case 1:
                        abilities.add(new Ice());
                        break;
                    case 2:
                        abilities.add(new Earth());
                        break;
                }
            }
        }
        else {
            for (int i = 0; i < num_abilities; i++) {
                int ability = random.nextInt(0, 3);
                switch (ability) {
                    case 0:
                        abilities.add(new Fire());
                        break;
                    case 1:
                        abilities.add(new Ice());
                        break;
                    case 2:
                        abilities.add(new Earth());
                        break;
                }
            }
        }
    }

    public void regenreateHealth(int amount){
        health += amount;
        if(health > maxHealth)
            health = maxHealth;
    }

    public int useAbility(int index, Entity target){
        Spell spell = abilities.get(index);
        abilities.remove(index);
        if(mana < spell.getManaCost())
            return -1;
        this.mana -= spell.getManaCost();
        int damage = target.accept(spell);

        return damage;
    }

    public void regenreateMana(int amount){
        mana += amount;
        if(mana > maxMana)
            mana = maxMana;
    }

    public void clearAbilities(){
        abilities.clear();
    }

    @Override
    public int accept(Visitor<Entity> visitor){
        return visitor.visit(this);
    }

}
