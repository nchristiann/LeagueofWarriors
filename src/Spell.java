public abstract class Spell implements Visitor<Entity> {
    private int  damage;
    private int manaCost;
    public String name;


    public Spell(){
        this.damage = 0;
        this.manaCost = 0;
        this.name = "Spell";
    }

    public Spell(int damage, int manaCost, String name){
        this.damage = damage;
        this.manaCost = manaCost;
        this.name = name;
    }

    public Spell(String name){
        super();
        this.name = name;
    }
    @Override
    public String toString(){
        String s = "Spell : " + name + " mana cost : " + manaCost + " damage : " + damage;
        return s;
    }

    public int getDamage(){
        return damage;
    }

    public int getManaCost(){
        return manaCost;
    }

    public String getName(){
        return name;
    }

    public void setDamage(int damage){
        this.damage = damage;
    }

    public void setManaCost(int manaCost){
        this.manaCost = manaCost;
    }

    public void setName(String name){
        this.name = name;
    }

    @Override
    public int visit(Entity entity) {
        if ((entity.immuneEarth && this instanceof Earth) ||
                (entity.immuneFire && this instanceof Fire) ||
                (entity.immuneIce && this instanceof Ice)) {
            return 0;
        }
        return damage;
    }
}
