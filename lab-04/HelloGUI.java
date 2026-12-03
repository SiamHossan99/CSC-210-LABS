
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class HelloGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hello GUI");
        JLabel label = new JLabel("");
        JButton button = new JButton("Greet");

        String[] greetings = {
            "Hello!",
            "Good Morning!",
            "Welcome!",
            "How are you?",
            "Have a nice day!"
        };

        Random random = new Random();

        button.addActionListener(e -> {
            int number = random.nextInt(5);
            label.setText(greetings[number]);
        });

        label.setHorizontalAlignment(JLabel.CENTER);

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);

        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

