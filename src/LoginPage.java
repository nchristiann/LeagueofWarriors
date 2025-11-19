import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {
    public JTextField email = new JTextField();
    public JPasswordField password = new JPasswordField();
    private JButton authenticateButton = new JButton("Authenticate");
    public JLabel emailLabel = new JLabel("Email");
    public JLabel passwordLabel = new JLabel("Password");
    boolean loginSuccess = false;

    public LoginPage() {
        setTitle("League of Warriros");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        panel.add(emailLabel);
        panel.add(email);
        panel.add(passwordLabel);
        panel.add(password);
        panel.add(authenticateButton);

        add(panel);

        authenticateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String emailText = email.getText();
                String passwordText = new String(password.getPassword());
                Account selectedAccount = null;
                for(Account account : Game.accounts){
                    if(account.info.getCredentials().getEmail().equals(emailText) &&
                            account.info.getCredentials().getPassword().equals(passwordText)){
                        loginSuccess = true;
                        selectedAccount = account;
                        characterSelection(selectedAccount);
                    }
                }
            }
        });
    }

    public void characterSelection(Account account) {
        getContentPane().removeAll();
        setLayout(new GridLayout(4, 1));

        String string1 = "Name: " + account.characters.get(0).getName() + " Level: " + account.characters.get(0).getLevel() +" Experience:"+ account.characters.get(0).getCurrentExperience();
        String string2 = "Name: " + account.characters.get(1).getName() + " Level: " + account.characters.get(1).getLevel() +" Experience:"+ account.characters.get(1).getCurrentExperience();
        String string3 = "Name: " + account.characters.get(2).getName() + " Level: " + account.characters.get(2).getLevel() +" Experience:"+ account.characters.get(2).getCurrentExperience();
        JLabel label = new JLabel("Select a character");
        add(label);

        for (Character character : account.characters) {
            String characterInfo = "Name: " + character.getName() + " Level: " + character.getLevel() + " Experience: " + character.getCurrentExperience();
            JButton characterButton = new JButton(characterInfo);
            characterButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        Game.startGame(character, account);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    dispose();
                }
            });
            add(characterButton);
        }

        revalidate();
        repaint();
    }

}
