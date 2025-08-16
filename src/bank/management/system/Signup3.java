package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton r1,r2,r3, r4;
    JCheckBox c1,c2,c3,c4,c5,c6;
    JButton s, c;
    String formno;

    Signup3(String formno){
        this.formno= formno;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(80,0,100,100);
        add(image);

        JLabel l1 = new JLabel("Page 3");
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(350,30,600,40);
        add(l1);

        JLabel l2 = new JLabel("Account Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(350,80,600,40);
        add(l2);

        JLabel l3 = new JLabel("Account Type:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(120,150,200,30);
        add(l3);

        r1 = new JRadioButton("Savings Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(new Color(163, 189, 225));
        r1.setBounds(120,180,180,30);
        add(r1);

        r2 = new JRadioButton("Fixed bank.management.system.Deposit");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(new Color(163, 189, 225));
        r2.setBounds(120,210,180,30);
        add(r2);




        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 14));
        r3.setBackground(new Color(163, 189, 225));
        r3.setBounds(350,180,180,30);
        add(r3);

        r4 = new JRadioButton("Reoccurring bank.management.system.Deposit Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 14));
        r4.setBackground(new Color(163, 189, 225));
        r4.setBounds(350,210,300,30);
        add(r4);

        ButtonGroup group;
        group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);
        group.add(r4);

        JLabel l4 = new JLabel("Card Number :");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(120,260,200,30);
        add(l4);

        JLabel l5 = new JLabel("(Your 16 - digit card number)");
        l5.setFont(new Font("Raleway", Font.BOLD, 14));
        l5.setBounds(120,280,300,30);
        add(l5);

        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-6770");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(350,260,300,30);
        add(l6);

        JLabel l7 = new JLabel("It would appear on ATM card/cheque book and statements.");
        l7.setFont(new Font("Raleway", Font.BOLD, 14));
        l7.setBounds(350,280,500,30);
        add(l7);

        JLabel l8 = new JLabel("PIN:");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(120,340,200,30);
        add(l8);

        JLabel l9 = new JLabel("XXXX");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(350,340,200,30);
        add(l9);

        JLabel l10 = new JLabel("(4- digit PIN)");
        l10.setFont(new Font("Raleway", Font.BOLD, 14));
        l10.setBounds(120,360,300,30);
        add(l10);

        JLabel l11 = new JLabel("Services Required:");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(120,420,200,30);
        add(l11);

        c1 = new JCheckBox("ATM Card");
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBackground(new Color(163, 189, 225));
        c1.setBounds(120,460,150,30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBackground(new Color(163, 189, 225));
        c2.setBounds(350,460,200,30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBackground(new Color(163, 189, 225));
        c3.setBounds(120,500,150,30);
        add(c3);

        c4 = new JCheckBox("E-mail Alerts");
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBackground(new Color(163, 189, 225));
        c4.setBounds(350,500,200,30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBackground(new Color(163, 189, 225));
        c5.setBounds(120,540,150,30);
        add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBackground(new Color(163, 189, 225));
        c6.setBounds(350,540,200,30);
        add(c6);

        JCheckBox c7 = new JCheckBox("I confirm that all information submitted is correct and complete to the best of my knowledge.", true);
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBackground(new Color(163, 189, 225));
        c7.setBounds(120,580,600,30);
        add(c7);

        JLabel l12 = new JLabel("Form No.");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(680,0,150,30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(750,0,150,30);
        add(l13);

        s = new JButton("Submit");
        s.setFont(new Font("Raleway", Font.BOLD, 14));
        s.setBackground(Color.black);
        s.setForeground(Color.white);
        s.setBounds(570,640,100,30);
        s.addActionListener(this);
        add(s);

        c = new JButton("Cancel");
        c.setFont(new Font("Raleway", Font.BOLD, 14));
        c.setBackground(Color.black);
        c.setForeground(Color.white);
        c.setBounds(120,640,100,30);
        c.addActionListener(this);
        add(c);




        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(163, 189, 225));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String acctype = null;
        if(r1.isSelected()){
            acctype= "Savings Account";
        }else if (r2.isSelected()){
            acctype ="Fixed bank.management.system.Deposit";
        } else if (r3.isSelected()) {
            acctype ="Current Account";
        } else if (r4.isSelected()) {
            acctype ="Reoccurring bank.management.system.Deposit Account";
        }

        Random ran = new Random();
        long first7 =(ran.nextLong() % 90000000L)+1409963000000000L;
        String cardno = " " + Math.abs(first7);

        long first3 = (ran.nextLong()%9000L)+1000L;
        String pin = " " + Math.abs(first3);

        String fcc = "";
        if(c1.isSelected()){
            fcc= fcc + "ATM Card";
        }else if (c2.isSelected()){
            fcc = fcc + "Internet Banking";
        } else if (c3.isSelected()) {
            fcc =fcc + "Mobile Banking";
        } else if (c4.isSelected()) {
            fcc =fcc + "E-mail Alerts";
        } else if (c5.isSelected()) {
            fcc = fcc + "Cheque Book";
        } else if (c6.isSelected()) {
            fcc = fcc +"E-Statement";
        }
        try{
            if(e.getSource()==s){
                if(acctype.equals("")){
                    JOptionPane.showMessageDialog(null,"Fill the required fields.");
                }else {
                    Connect connect = new Connect();
                    String q1 = "insert into signup3 values('"+formno+"', '"+acctype+"', '"+cardno+"', '"+pin+"', '"+fcc+"' )";
                    String q2 = "insert into login values('"+formno+"', '"+cardno+"', '"+pin+"')";
                    connect.statement.executeUpdate(q1);
                    connect.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null, "Card Number : " +cardno+ "\n PIN :" +pin );
                    new Deposit(pin);
                    setVisible(false);

                }
            }else if (e.getSource() == c){
                System.exit(0);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup3("");
    }
}
