import javax.swing.*;
import java.awt.*;

public class EndPage extends JFrame {
    Account currentAccount;
    public JButton continueButton;
    public EndPage(int enemiesDefeated, Character character, Account currentAccount) {
        this.currentAccount = currentAccount;
        setTitle("Achievements");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel image = null;
        if(character instanceof Warrior){
            image = new JLabel(new ImageIcon(resizeImage("src/warrior.png", 300, 250)));
        } else if(character instanceof Mage){
            image = new JLabel(new ImageIcon(resizeImage("src/mage.png", 300, 250)));
        } else if(character instanceof Rogue){
            image = new JLabel(new ImageIcon(resizeImage("src/rogue.png", 300, 250)));
        }

        JLabel enemiesDefeatedLabel = new JLabel("Enemies defeated: " + enemiesDefeated);
        JTextArea stats = new JTextArea("Name: " + character.getName() + "\n" +
                "Level: " + character.getLevel() + "\n" +
                "Role: " + character.getClass().getSimpleName());

        JButton continueButton = new JButton("Continue to character selection");

        panel.add(image);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(enemiesDefeatedLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(stats);
        continueButton = new JButton("Continue to Character Selection");
        continueButton.addActionListener(e -> {
            this.dispose();
            openCharacterSelection();
        });
        this.add(continueButton, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void openCharacterSelection() {
        LoginPage loginPage = new LoginPage();
        loginPage.characterSelection(currentAccount);
        loginPage.setVisible(true);
    }

    private Image resizeImage(String filePath, int width, int height) {
        ImageIcon icon = new ImageIcon(filePath);
        return icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    }
}
