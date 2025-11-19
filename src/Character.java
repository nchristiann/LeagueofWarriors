abstract class Character extends Entity{
    private String name;
    private int currentExperience;
    private int level;
    public int strength;
    public int dexterity;
    public int charisma;

    public Character(String name, int currentExperience, int level){
        super(1000, 100);
        this.name = name;
        this.currentExperience = currentExperience;
        this.level = level;
        this.strength = 0;
        this.dexterity = 0;
        this.charisma = 0;
    }

    public String getName(){
        return name;
    }

    public int getLevel(){
        return level;
    }

    public int getCurrentExperience(){
        return currentExperience;
    }

    public void setCurrentExperience(int currentExperience){
        this.currentExperience = currentExperience;
    }

    public void setLevel(int level){
        this.level = level;
    }
}
