import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Ablak extends JFrame implements ActionListener {
    private JButton b1, b2;
    public Ablak() {
        this.setTitle("Ablak");
        this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setBounds(0,0,320,240);

        setLayout(new FlowLayout());
        b1 =new JButton("Bezár");
        b2 =new JButton("Megnyit");


        add(b1);
        add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src=e.getSource();
        if (src==b1) {
            dispose();
            System.exit(0);
        }else {
            System.out.println("Megnyitás folyamatban");
        }

    }
}


