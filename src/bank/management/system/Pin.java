package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pin extends JFrame implements ActionListener {
    JButton b1, b2;
    JPasswordField p1,p2;
    String pin;
    Pin(String pin){
        this.pin=pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel l1 = new JLabel("Change your PIN");
        l1.setFont(new Font("System", Font.BOLD, 20));
        l1.setForeground(Color.white);
        l1.setBounds(540,160,400,35);
        image.add(l1);

        JLabel l2 = new JLabel("Enter New PIN");
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setForeground(Color.white);
        l2.setBounds(420,220,400,35);
        image.add(l2);



        p1 = new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.white);
        p1.setFont(new Font("Raleway", Font.BOLD, 22));
        p1.setBounds(700,220,150,25);
        image.add(p1);

        JLabel l3 = new JLabel("Re-Enter New PIN");
        l3.setFont(new Font("System", Font.BOLD, 16));
        l3.setForeground(Color.white);
        l3.setBounds(420,260,400,35);
        image.add(l3);

        p2 = new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.white);
        p2.setFont(new Font("Raleway", Font.BOLD, 22));
        p2.setBounds(700,260,150,25);
        image.add(p2);

        b1= new JButton("Change PIN");
        b1.setBounds(700,362,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        image.add(b1);

        b2= new JButton("Back");
        b2.setBounds(700,408,150,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.white);
        b2.addActionListener(this);
        image.add(b2);





        setLayout(null);
        setSize(1550, 1000);
        setLocation(0,0);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{

        String pin1 = p1.getText().trim();
        String pin2 = p2.getText().trim();


        if(!pin1.equals(pin2)){
            JOptionPane.showMessageDialog(null, "Entered PIN does not match");
            return;
        }
        if(e.getSource()==b1) {
            if (p1.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Enter New PIN");
                return;
            }

            if (p2.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Re-Enter New PIN");
                return;
            }

            Connect c = new Connect();
            String q1 = "UPDATE bank SET pin = '" + pin1 + "' WHERE TRIM(pin) = '" + this.pin + "'";
            String q2 = "UPDATE login SET pin = '" + pin1 + "' WHERE TRIM(pin) = '" + this.pin + "'";
            String q3 = "UPDATE Signup3 SET pin = '" + pin1 + "' WHERE TRIM(pin) = '" + this.pin + "'";

            c.statement.executeUpdate(q1);
            c.statement.executeUpdate(q2);
            c.statement.executeUpdate(q3);

            JOptionPane.showMessageDialog(null, "PIN changed successfully");
            pin = pin1;
            setVisible(false);
            new main_class(pin);
        }else if (e.getSource()==b2) {
            setVisible(false);
            new main_class(pin);
        }
        }catch (Exception E){
            E.printStackTrace();
        }




    }

    public static void main(String[] args) {
        new Pin("");
    }
}
