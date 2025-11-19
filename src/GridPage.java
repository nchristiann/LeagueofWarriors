import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.util.Random;

public class GridPage extends JFrame {
    public int size = 5;
    public Account currentAccount;
    public JButton[][] buttons;
    Character character;
    private JPanel panel;
    JPanel panel2 = new JPanel();
    int enemiesDefeated = 0;

    public GridPage(Character character, Account currentAccount) {
        this.currentAccount = currentAccount;
        setTitle("League of Warriros");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.size = Game.grid.getWidth();
        this.character = character;

        panel = new JPanel();
        panel.setLayout(new GridLayout(size, size));

        buttons = new JButton[10][10];
        setupWindow(size);
        updateGrid();

        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(4, 1));
        JButton button1 = new JButton("NORTH");
        JButton button2 = new JButton("SOUTH");
        JButton button3 = new JButton("EAST");
        JButton button4 = new JButton("WEST");

        button1.addActionListener(e -> handleMove("north"));
        button2.addActionListener(e -> handleMove("south"));
        button3.addActionListener(e -> handleMove("east"));
        button4.addActionListener(e -> handleMove("west"));

        panel1.add(button1);
        panel1.add(button2);
        panel1.add(button3);
        panel1.add(button4);

        panel2.setLayout(new GridLayout(4, 1));
        JLabel labelH = new JLabel("Health :" + character.health);
        JLabel labelM = new JLabel("Mana :" + character.mana);
        JLabel labelE = new JLabel("Experience :" + character.getCurrentExperience());
        JLabel labelL = new JLabel("Level :" + character.getLevel());

        panel2.add(labelH);
        panel2.add(labelM);
        panel2.add(labelE);
        panel2.add(labelL);


        add(panel);
        add(panel1, BorderLayout.SOUTH);
        add(panel2, BorderLayout.EAST);
        setVisible(true);
    }

    public void handleMove(String direction) {
        Cell currentCell = Game.grid.getCharacterCell();
        CellEntityType targetCell = null;
        Grid grid = Game.grid;

        try {
            switch (direction) {
                case "north":
                    if (currentCell.x > 0) {
                        targetCell = grid.get(currentCell.x - 1).get(currentCell.y).getType();
                        grid.goNorth();
                    }
                    else {
                        JOptionPane.showMessageDialog(this, "Invalid move");
                    }
                    break;
                case "west":
                    if (currentCell.y > 0) {
                        targetCell = grid.get(currentCell.x).get(currentCell.y - 1).getType();
                        grid.goWest();
                    }
                    else {
                        JOptionPane.showMessageDialog(this, "Invalid move");
                    }
                    break;
                case "south":
                    if (currentCell.x < grid.getWidth() - 1) {
                        targetCell = grid.get(currentCell.x + 1).get(currentCell.y).getType();
                        grid.goSouth();
                    }
                    else {
                        JOptionPane.showMessageDialog(this, "Invalid move");
                    }
                    break;
                case "east":
                    if (currentCell.y < grid.getWidth() - 1) {
                        targetCell = grid.get(currentCell.x).get(currentCell.y + 1).getType();
                        grid.goEast();
                    }
                    else {
                        JOptionPane.showMessageDialog(this, "Invalid move");
                    }
                    break;
                default:
                    System.out.println("Invalid command");
                    break;
            }
            currentCell = grid.getCharacterCell();
        }
        catch (InvalidMoveException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        if(targetCell !=null) {
            switch (targetCell) {
                case ENEMY:
                    handleCombat();
                    break;
                case SANCTUARY:
                    Random random = new Random();
                    int amount = random.nextInt(20,41);
                    int actualRegen = 100 - character.health;
                    character.regenreateHealth(amount);
                    character.regenreateMana(amount);
                    JOptionPane.showMessageDialog(this, "Regenerated " + actualRegen + " health and mana");
                    updatePanel2Info();
                    break;
                case PORTAL:
                    JOptionPane.showMessageDialog(this, "You have reached the portal");
                    size++;
                    if(size > 10) {
                        JOptionPane.showMessageDialog(this, "You have won the game");
                        EndPage endPage = new EndPage(enemiesDefeated, character,currentAccount );
                        System.exit(0);
                    }
                    Game.grid.reloadGrid(size, size);
                    setupWindow(size);
                    break;
            }
        }
        updateGrid();
    }

    public void updateGrid() {
        for(int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {
                Cell cell = Game.grid.get(i).get(j);

                if (cell.isVisited) {
                    switch (cell.getType()) {
                        case PLAYER:
                            buttons[i][j].setText("P");
                            buttons[i][j].setBackground(Color.GREEN);
                            break;
                        case ENEMY:
                            buttons[i][j].setText("E");
                            buttons[i][j].setBackground(Color.RED);
                            break;
                        case SANCTUARY:
                            buttons[i][j].setText("S");
                            buttons[i][j].setBackground(Color.BLUE);
                            break;
                        case PORTAL:
                            buttons[i][j].setText("O");
                            buttons[i][j].setBackground(Color.YELLOW);
                            break;
                        case VOID:
                            buttons[i][j].setText("V");
                            break;
                    }
                } else {
                    buttons[i][j].setText("?");
                }
            }
        }
    }

    public void setupWindow(int size){
        panel.removeAll();
        panel.setLayout(new GridLayout(size, size));
        buttons = new JButton[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j] = new JButton();
                panel.add(buttons[i][j]);
            }
        }

        panel.revalidate();
        panel.repaint();
    }

    public void handleCombat() {
        Enemy enemy = new Enemy(100, 100);
        JDialog battleWindow = new JDialog(this, "Battle", true);

        battleWindow.setSize(600, 400);
        battleWindow.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel imagesPanel = new JPanel(new GridLayout(1, 3, 0, 0));
        JPanel characterPanel = new JPanel();
        characterPanel.setLayout(new BoxLayout(characterPanel, BoxLayout.Y_AXIS));
        JPanel enemyPanel = new JPanel(new BorderLayout());
        enemyPanel.setLayout(new BoxLayout(enemyPanel, BoxLayout.Y_AXIS));

        JButton attackButton = new JButton("Attack");
        JButton abilityButton = new JButton("Use Ability");
        JPanel buttonsPanel = new JPanel(new GridLayout(2,1));
        buttonsPanel.add(attackButton);
        buttonsPanel.add(abilityButton);

        JLabel characterImg = null;
        JLabel enemyImg = null;

        JPanel characterHealthPanel = new JPanel();
        characterHealthPanel.setBorder(BorderFactory.createTitledBorder("Health"));
        JLabel characterHealth = new JLabel(String.valueOf(character.health));
        characterHealthPanel.add(characterHealth);

        JPanel characterManaPanel = new JPanel();
        characterManaPanel.setBorder(BorderFactory.createTitledBorder("Mana"));
        JLabel characterMana = new JLabel(String.valueOf(character.mana));
        characterManaPanel.add(characterMana);

        JPanel enemyHealthPanel = new JPanel();
        enemyHealthPanel.setBorder(BorderFactory.createTitledBorder("Health"));
        JLabel enemyHealth = new JLabel(String.valueOf(enemy.health));
        enemyHealthPanel.add(enemyHealth);

        JPanel enemyManaPanel = new JPanel();
        enemyManaPanel.setBorder(BorderFactory.createTitledBorder("Mana"));
        JLabel enemyMana = new JLabel(String.valueOf(enemy.mana));
        enemyManaPanel.add(enemyMana);
        if(character instanceof Warrior){
            characterImg = new JLabel(new ImageIcon(resizeImage("src/warrior.png", 300, 250)));
        }
        else if(character instanceof Mage){
            characterImg = new JLabel(new ImageIcon(resizeImage("src/mage.png", 300, 250)));
        }
        else if(character instanceof Rogue){
            characterImg = new JLabel(new ImageIcon(resizeImage("src/rogue.png", 300, 250)));
        }

        Random random = new Random();
        int r = random.nextInt(1, 5);
        if(r == 1){
            enemyImg = new JLabel(new ImageIcon(resizeImage("src/enemy1.png", 200, 250)));
        }
        else if(r == 2){
            enemyImg = new JLabel(new ImageIcon(resizeImage("src/enemy2.png", 300, 250)));
        }
        else if(r == 3){
            enemyImg = new JLabel(new ImageIcon(resizeImage("src/enemy3.png", 300, 250)));
        }
        else if(r == 4){
            enemyImg = new JLabel(new ImageIcon(resizeImage("src/enemy4.png", 300,250 )));
        }

        attackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int damage = character.getDamage();
                enemy.recieveDamage(damage);
                enemyHealth.setText(String.valueOf(enemy.health));
                if(enemy.health <= 0){
                    JOptionPane.showMessageDialog(battleWindow, "You have won the battle");
                    character.setAbilities();
                    int experieceGained = new Random().nextInt(20, 51);
                    handleLevelUp(character, experieceGained);
                    updatePanel2Info();
                    battleWindow.dispose();
                    enemiesDefeated++;
                }
                else{
                    handleEnemyAttack(enemy);
                    characterHealth.setText(String.valueOf(character.health));
                    enemyMana.setText(String.valueOf(enemy.mana));
                    if(character.health <= 0){
                        JOptionPane.showMessageDialog(battleWindow, "You have lost the battle");
                        EndPage endPage = new EndPage(enemiesDefeated, character, currentAccount);
                        endPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        endPage.setVisible(true);
                        dispose();
                        battleWindow.dispose();
                    }
                }
            }
        });

        abilityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JDialog abilityDialog = new JDialog(battleWindow, "Abilities", true);
                abilityDialog.setSize(600, 600);

                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                battleWindow.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

                JPanel abilityPanel = new JPanel();
                abilityPanel.setLayout(new BoxLayout(abilityPanel, BoxLayout.Y_AXIS));

                for (int i = 0; i < character.abilities.size(); i++) {
                    final int index = i;
                    JPanel singleAbilityPanel = new JPanel(new BorderLayout(10, 10));
                    singleAbilityPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                    JLabel image = null;
                    if (character.abilities.get(i) instanceof Fire) {
                        image = new JLabel(new ImageIcon(resizeImage("src/fire.png", 100, 100)));
                    } else if (character.abilities.get(i) instanceof Ice) {
                        image = new JLabel(new ImageIcon(resizeImage("src/ice.png", 100, 100)));
                    } else if (character.abilities.get(i) instanceof Earth) {
                        image = new JLabel(new ImageIcon(resizeImage("src/earth.png", 100, 100)));
                    }

                    JLabel abilityInfo = new JLabel(character.abilities.get(i).getName() + "Damage: " + character.abilities.get(i).getDamage()
                            + "Mana Cost: " + character.abilities.get(i).getManaCost());

                    JButton useAbility = new JButton("Use Ability");
                    useAbility.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            int damage = character.useAbility(index, enemy);
                            enemy.recieveDamage(damage);
                            enemyHealth.setText(String.valueOf(enemy.health));

                            if (enemy.health <= 0) {
                                JOptionPane.showMessageDialog(battleWindow, "You have won the battle");
                                character.setAbilities();
                                int experieceGained = new Random().nextInt(20, 51);
                                handleLevelUp(character, experieceGained);
                                updatePanel2Info();
                                enemiesDefeated++;
                                battleWindow.dispose();
                            } else {
                                handleEnemyAttack(enemy);
                                characterHealth.setText(String.valueOf(character.health));
                                characterMana.setText(String.valueOf(character.mana));
                                enemyMana.setText(String.valueOf(enemy.mana));

                                if (character.health <= 0) {
                                    JOptionPane.showMessageDialog(battleWindow, "You have lost the battle");
                                    EndPage endPage = new EndPage(enemiesDefeated, character, currentAccount);
                                    endPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                                    endPage.setVisible(true);
                                    battleWindow.dispose();
                                    dispose();
                                }
                            }
                            abilityDialog.dispose();
                        }
                    });

                    singleAbilityPanel.add(image, BorderLayout.WEST);
                    singleAbilityPanel.add(abilityInfo, BorderLayout.CENTER);
                    singleAbilityPanel.add(useAbility, BorderLayout.EAST);

                    abilityPanel.add(singleAbilityPanel);
                }

                JScrollPane scrollPane = new JScrollPane(abilityPanel);
                scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                abilityDialog.add(scrollPane);

                abilityDialog.setVisible(true);
            }
        });

        characterPanel.add(characterImg);
        characterPanel.add(characterHealthPanel);
        characterPanel.add(characterManaPanel);
        enemyPanel.add(enemyImg);
        enemyPanel.add(enemyHealthPanel);
        enemyPanel.add(enemyManaPanel);

        imagesPanel.add(characterPanel);
        imagesPanel.add(buttonsPanel);
        imagesPanel.add(enemyPanel);

        mainPanel.add(imagesPanel, BorderLayout.CENTER);

        battleWindow.add(mainPanel);
        battleWindow.setVisible(true);
    }

    private Image resizeImage(String filePath, int width, int height) {
        ImageIcon icon = new ImageIcon(filePath);
        return icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    }

    private void handleEnemyAttack(Enemy enemy){
        if(enemy.health >= 0) {
            Random rand = new Random();
            int randNum = rand.nextInt(0, 2);
            if (randNum == 0) {
                int enemyDamage = enemy.getDamage();
                int reducedDamage = (int) enemyDamage - character.dexterity / 6;
                if (reducedDamage < 0)
                    reducedDamage = 1;
                character.recieveDamage(reducedDamage);
            } else {
                if (enemy.abilities.size() > 0) {
                    int spellIndex = rand.nextInt(0, enemy.abilities.size());
                    Spell spell = enemy.abilities.get(spellIndex);
                    int spellDamage = enemy.useAbility(spellIndex, character);
                    if (spellDamage == -1) {
                        int enemyDamage = enemy.getDamage();
                        int reducedDamage = (int) enemyDamage - character.dexterity / 6;
                        if (reducedDamage < 0)
                            reducedDamage = 1;
                        character.recieveDamage(reducedDamage);
                    } else if (spellDamage == 0) {
                        JOptionPane.showMessageDialog(this, "Enemy's spell was ineffective");
                    } else {
                        character.recieveDamage(spellDamage);
                        JOptionPane.showMessageDialog(this, "Enemy used " + spell.getName() + " and dealt " + spellDamage + " damage");
                    }
                } else {
                    int enemyDamage = enemy.getDamage();
                    int reducedDamage = (int) enemyDamage - character.dexterity / 6;
                    character.recieveDamage(reducedDamage);
                }
            }
        }
    }

    private void updatePanel2Info(){
        panel2.removeAll();
        JLabel labelH = new JLabel("Health :" + character.health);
        JLabel labelM = new JLabel("Mana :" + character.mana);
        JLabel labelE = new JLabel("Experience :" + character.getCurrentExperience());
        JLabel labelL = new JLabel("Level :" + character.getLevel());

        panel2.add(labelH);
        panel2.add(labelM);
        panel2.add(labelE);
        panel2.add(labelL);
        panel2.revalidate();
        panel2.repaint();
    }

    public void handleLevelUp(Character character, int experienceGained){
        character.setCurrentExperience(character.getCurrentExperience() + experienceGained);
        if(character.getCurrentExperience() >= 100){
            character.setLevel(character.getLevel() + 1);
            character.setCurrentExperience(character.getCurrentExperience() - 100);
            character.health = 100;
            character.mana = 100;
            JOptionPane.showMessageDialog(this, "You have leveled up to level " + character.getLevel());
        }
    }
}

