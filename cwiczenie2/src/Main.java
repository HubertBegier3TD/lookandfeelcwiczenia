import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        UIManager.LookAndFeelInfo[] looks = UIManager.getInstalledLookAndFeels();
        FlatDarkLaf.setup();

        JFrame frame = new JFrame("Prz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JPanel panel = new JPanel();

        JButton b1 = new JButton("Przycisk 1");
        JButton b2 = new JButton("Przycisk 2");
        JButton b3 = new JButton("Przycisk 3");

        String[] names = new String[looks.length];
        for (int i = 0; i < looks.length; i++) {
            names[i] = looks[i].getName();
        }

        JComboBox<String> combo = new JComboBox<>(names);

        combo.addActionListener(e -> {
            int index = combo.getSelectedIndex();
            try {
                UIManager.setLookAndFeel(looks[index].getClassName());
                SwingUtilities.updateComponentTreeUI(frame);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        panel.add(combo);
        panel.add(b1);
        panel.add(b2);
        panel.add(b3);

        frame.add(panel);
        frame.setVisible(true);

        b1.addActionListener(e -> {
            System.out.println("Feel:");
            for (UIManager.LookAndFeelInfo info : looks) {
                System.out.println(info.getName() + " jest do " + info.getClassName());
            }
        });
    }
}