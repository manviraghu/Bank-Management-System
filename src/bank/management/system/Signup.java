package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    Random ran = new Random();
    long first4 = (ran.nextLong()%9000L)+1000L;
    String first = (" " +Math.abs(first4));

    //textfield
    JTextField textname, textFname, textmail, textadd, textcity, textpin, textstate;
    JDateChooser dateChooser;
    JRadioButton R1, R2, m1, m2, m3;
    JButton next;

    Signup(){
        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO." + first);
        label1.setBounds(200,20,600,40);
        label1.setFont(new Font("Raleway", Font.BOLD, 34));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setBounds(400,70,600,30);
        label2.setFont(new Font("Raleway", Font.BOLD, 22));
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setBounds(350,100,600,30);
        label3.setFont(new Font("Raleway", Font.BOLD, 22));
        add(label3);

        JLabel labelname = new JLabel("Name: ");
        labelname.setBounds(120,190,100,30);
        labelname.setFont(new Font("Raleway", Font.BOLD, 20));
        add(labelname);


        textname = new JTextField();
        textname.setFont(new Font("Raleway", Font.BOLD, 14));
        textname.setBounds(300,190,400,30);
        add(textname);

        JLabel Fname = new JLabel("Father's Name: ");
        Fname.setBounds(120,240,200,30);
        Fname.setFont(new Font("Raleway", Font.BOLD, 20));
        add(Fname);

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway", Font.BOLD, 14));
        textFname.setBounds(300,240,400,30);
        add(textFname);

        JLabel DOB = new JLabel("Date of Birth: ");
        DOB.setBounds(120,290,200,30);
        DOB.setFont(new Font("Raleway", Font.BOLD, 20));
        add(DOB);


        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,290,400,30);
        add(dateChooser);


        JLabel Gender = new JLabel("Gender: ");
        Gender.setBounds(120,340,200,30);
        Gender.setFont(new Font("Raleway", Font.BOLD, 20));
        add(Gender);

        R1 = new JRadioButton("Male");
        R1.setBounds(300,340,80,30);
        R1.setFont(new Font("Raleway", Font.BOLD, 16));
        R1.setBackground(new Color(204,224,224));
        add(R1);

        R2 = new JRadioButton("Female");
        R2.setBounds(500,340,80,30);
        R2.setFont(new Font("Raleway", Font.BOLD, 16));
        R2.setBackground(new Color(204,224,224));
        add(R2);

        ButtonGroup group = new ButtonGroup();
        group.add(R1);
        group.add(R2);

        JLabel mail = new JLabel("E-mail: ");
        mail.setBounds(120,390,200,30);
        mail.setFont(new Font("Raleway", Font.BOLD, 20));
        add(mail);

        textmail = new JTextField();
        textmail.setFont(new Font("Raleway", Font.BOLD, 14));
        textmail.setBounds(300,390,400,30);
        add(textmail);

        JLabel status = new JLabel("Marital Status: ");
        status.setBounds(120,440,200,30);
        status.setFont(new Font("Raleway", Font.BOLD, 20));
        add(status);

        m1 = new JRadioButton("Married");
        m1.setBounds(300,440,120,30);
        m1.setFont(new Font("Raleway", Font.BOLD, 16));
        m1.setBackground(new Color(204,224,224));
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setBounds(450,440,120,30);
        m2.setFont(new Font("Raleway", Font.BOLD, 16));
        m2.setBackground(new Color(204,224,224));
        add(m2);

        m3 = new JRadioButton("Other");
        m3.setBounds(600,440,80,30);
        m3.setFont(new Font("Raleway", Font.BOLD, 16));
        m3.setBackground(new Color(204,224,224));
        add(m3);

        ButtonGroup group1 = new ButtonGroup();
        group.add(m1);
        group.add(m2);
        group.add(m3);

        JLabel add = new JLabel("Address: ");
        add.setBounds(120,490,200,30);
        add.setFont(new Font("Raleway", Font.BOLD, 20));
        add(add);

        textadd = new JTextField();
        textadd.setFont(new Font("Raleway", Font.BOLD, 14));
        textadd.setBounds(300,490,400,30);
        add(textadd);

        JLabel city = new JLabel("City: ");
        city.setBounds(120,540,200,30);
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        add(city);

        textcity = new JTextField();
        textcity.setFont(new Font("Raleway", Font.BOLD, 14));
        textcity.setBounds(300,540,400,30);
        add(textcity);

        JLabel pin = new JLabel("PIN: ");
        pin.setBounds(120,590,200,30);
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        add(pin);

        textpin = new JTextField();
        textpin.setFont(new Font("Raleway", Font.BOLD, 14));
        textpin.setBounds(300,590,400,30);
        add(textpin);

        JLabel state = new JLabel("State: ");
        state.setBounds(120,640,200,30);
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        add(state);

        textstate= new JTextField();
        textstate.setFont(new Font("Raleway", Font.BOLD, 14));
        textstate.setBounds(300,640,400,30);
        add(textstate);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground( Color.black);
        next.setForeground(Color.white);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);




        getContentPane().setBackground(new Color(204,224,224));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
       String formno = first;
       String name = textname.getText();
       String fname = textFname.getText();
       String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
       String gende = null;
       if(R1.isSelected()){
           gende = "Male";
       }else if (R2.isSelected()){
           gende ="Female";
       }
       String email = textmail.getText();
       String marital = "";
        if(R1.isSelected()){
            marital = "Married";
        }else if (R2.isSelected()){
            marital ="Unmarried";
        } else if (m3.isSelected()) {
            marital ="Other";
        }

        String address = textadd.getText();
        String city = textcity.getText();

        String state = textstate.getText();
        String pin = textpin.getText();

        try{
            if (textname.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            }
            else {
                Connect connect = new Connect();
                String q = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"', '"+dob+"', '"+gende+"', '"+email+"', '"+marital+"', '"+address+"', '"+city+"', '"+state+"', '"+pin+"' )";
                connect.statement.executeUpdate(q);
                new Signup2(first);
                setVisible(false);
            }
        }catch(Exception E){
            E.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new Signup();

    }
}
