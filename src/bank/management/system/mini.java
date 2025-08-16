package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener {
    String pin;
    JButton b1;
    mini(String pin){
        this.pin = pin;

        JLabel l1 = new JLabel();
        l1.setBounds(20,140,400,200);
        add(l1);

        JLabel l2 = new JLabel();
        l2.setBounds(150,140,400,20);
        l2.setFont(new Font("System", Font.BOLD, 15));
        add(l2);

        JLabel l3 = new JLabel();
        l3.setBounds(20,140,300,20);
        add(l3);

        JLabel l4 = new JLabel();
        l4.setBounds(20,140,300,20);
        add(l4);

        try{

            Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("select * from login where pin = '"+pin+"'");

            while(resultSet.next()){
                l3.setText("Card Number: "+ resultSet.getString("cardno").substring(0,4) + "XXXXXXXX" + resultSet.getString("cardno").substring(12));
            }

        }catch(Exception E){
            E.printStackTrace();
        }
         try{


             Connect c = new Connect();
             ResultSet resultSet = c.statement.executeQuery("Select * from bank where pin = '"+pin+"'");
             int balance = 0;
             while (resultSet.next()) {

                 l1.setText(l1.getText() + "<html>"+resultSet.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("amount")+ "<br><br><html>");

                 if (resultSet.getString("type").equals("Deposit")) {
                     balance += Integer.parseInt(resultSet.getString("amount"));

                 } else {
                     balance -= Integer.parseInt(resultSet.getString("amount"));
                 }
             }
             l4.setText("Your Total Balance is Rs "+balance);
             }catch(Exception E){
             E.printStackTrace();
         }





        setLayout(null);
        getContentPane().setBackground(new Color(255,204,204));
        setSize(400, 600);
        setLocation(20,20);
        setVisible(true);

        b1 = new JButton("Exit");
        b1.setBounds(20,500,100,25);
        b1.addActionListener(this);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        add(b1);

        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }
    public static void main(String[] args) {
        new mini("");
    }
}


