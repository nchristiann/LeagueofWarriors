import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Game {
    static boolean gameIsRunning = true;
    private static Game instance;
    static ArrayList<Account> accounts;
    static Grid grid;
    public static int isTest;

    private Game(){
    }

    public static void run() throws Exception {
        accounts = JsonInput.deserializeAccounts();
        LoginPage lp = new LoginPage();
        lp.setVisible(true);

        //characterSelection(selectedAccount);
    }

    public static void startGame(Character character, Account selectedAccount) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int level = 5;
        character.health = 100;
        character.mana = 100;
        if(isTest == 1){
            grid = Grid.generateTestMap();
        }
        else
            grid = Grid.generateMap(level, level);

        GridPage gp = new GridPage(character, selectedAccount);
        gp.setVisible(true);


    }

    public static void main(String[] args) {
        try {
            run();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static Game getInstance(int isTest){
        Game.isTest = isTest;
        if(instance == null){
            instance = new Game();
        }
        return instance;
    }

}