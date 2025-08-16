package bank.management.system;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Deposit extends JFrame implements ActionListener {

    JTextField textField1;
    JButton b1, b2;
    String pin;
    Deposit(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setForeground(Color.white);
        l1.setBounds(460,180,400,35);
        image.add(l1);

        textField1 = new JTextField();
        textField1.setBackground(new Color(65,125,128));
        textField1.setForeground(Color.white);
        textField1.setFont(new Font("Raleway", Font.BOLD, 22));
        textField1.setBounds(460,230,320,25);
        image.add(textField1);

        b1= new JButton("Deposit");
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
            String amount = textField1.getText();
            Date date = new Date();
            if(e.getSource()==b1){
                if(textField1.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit");

                }else{
                    Connect c = new Connect();
                    c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"', 'Deposit', '"+amount+"' )");
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+" Deposited Successfully");
                    setVisible(false);
                }
            } else if (e.getSource()==b2) {
                setVisible(false);
                new main_class(pin);
            }

        }catch(Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
       new Deposit("");


    }
}
