package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdraw extends JFrame implements ActionListener {
    JTextField textField1;
    JButton b1, b2;
    String pin;
    Withdraw(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel l1 = new JLabel("MAXIMUM WITHDRAWAL LIMIT IS Rs. 10,000");
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setForeground(Color.white);
        l1.setBounds(460,180,700,35);
        image.add(l1);

        JLabel l2 = new JLabel("ENTER YOUR AMOUNT");
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setForeground(Color.white);
        l2.setBounds(460,220,700,35);
        image.add(l2);

        textField1 = new JTextField();
        textField1.setBackground(new Color(65,125,128));
        textField1.setForeground(Color.white);
        textField1.setFont(new Font("Raleway", Font.BOLD, 22));
        textField1.setBounds(460,260,320,25);
        image.add(textField1);

        b1= new JButton("CASH WITHDRAW");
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

            if(e.getSource()==b1) {
                if (textField1.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter valid amount to withdraw");
                } else {
                    Connect c = new Connect();
                    ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));

                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }

                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    }

                    c.statement.executeUpdate("insert into bank values('" + pin + "', '" + date + "', 'Withdraw', '" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " debited successfully");
                }
            }
            else if (e.getSource() == b2) {
                setVisible(false);
                new main_class(pin);
            }
        }catch(Exception E){
            E.printStackTrace();

        }

    }

    public static void main(String[] args) {
        new Withdraw("");
    }
}
