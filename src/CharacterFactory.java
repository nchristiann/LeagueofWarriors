public class CharacterFactory {
    public Character createCharacter(String name, int currentExperience, int level, String type){
        if(type.equals("Rogue")){
            return new Rogue(name, currentExperience, level);
        } else if(type.equals("Mage")){
            return new Mage(name, currentExperience, level);
        } else if(type.equals("Warrior")){
            return new Warrior(name, currentExperience, level);
        } else {
            throw new InvalidCommandException("Invalid character type");
        }
    }
}
