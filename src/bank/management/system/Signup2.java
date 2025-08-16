package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
    JComboBox  combobox, combobox1, combobox2, combobox3, combobox4 ;
    String formno;

    JTextField textField1, textField2,textField3;

    JRadioButton r1,r2, r3, r4;

    JButton next;

    Signup2(String formno){
        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(80,0,100,100);
        add(image);

        this.formno = formno;

        JLabel l1 = new JLabel("Page 2");
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(350,30,600,40);
        add(l1);

        JLabel l2 = new JLabel("Additional Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(350,80,600,40);
        add(l2);

        JLabel l3 = new JLabel("Religion:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(120,150,100,30);
        add(l3);

        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        combobox = new JComboBox(religion);
        combobox.setBackground(new Color(208, 200, 187));
        combobox.setFont(new Font("Raleway", Font.BOLD, 14));
        combobox.setBounds(350,150,320,30);
        add(combobox);

        JLabel l4 = new JLabel("Category:");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(120,200,100,30);
        add(l4);

        String category[] = {"General", "OBC-NCL", "ST", "SC"};
        combobox1 = new JComboBox(category);
        combobox1.setBackground(new Color(208, 200, 187));
        combobox1.setFont(new Font("Raleway", Font.BOLD, 14));
        combobox1.setBounds(350,200,320,30);
        add(combobox1);

        JLabel l5 = new JLabel("Income:");
        l5.setFont(new Font("Raleway", Font.BOLD, 18));
        l5.setBounds(120,250,100,30);
        add(l5);

        String income[] = {"Null", "<1,50,000", "<2,50,000", "5,00,000", "Upto 10,00,000", "AAbove 10,00,000"};
        combobox2 = new JComboBox(income);
        combobox2.setBackground(new Color(208, 200, 187));
        combobox2.setFont(new Font("Raleway", Font.BOLD, 14));
        combobox2.setBounds(350,250,320,30);
        add(combobox2);

        JLabel l6 = new JLabel("Education:");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(120,300,150,30);
        add(l6);

        String edu[] = {"Non Graduate", "Garduate", "Post Graduation", "Doctrate", "Other"};
        combobox3 = new JComboBox(edu);
        combobox3.setBackground(new Color(208, 200, 187));
        combobox3.setFont(new Font("Raleway", Font.BOLD, 14));
        combobox3.setBounds(350,300,320,30);
        add(combobox3);

        JLabel l7 = new JLabel("Occupation:");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(120,350,150,30);
        add(l7);

        String occ[] = {"Salaried", "Self-employed", "Student", "Business", "Other"};
        combobox4 = new JComboBox(occ);
        combobox4.setBackground(new Color(208, 200, 187));
        combobox4.setFont(new Font("Raleway", Font.BOLD, 14));
        combobox4.setBounds(350,350,320,30);
        add(combobox4);

        JLabel l8 = new JLabel("PAN:");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(120,400,150,30);
        add(l8);

        textField1 = new JTextField();
        textField1.setFont(new Font("Raleway", Font.BOLD, 18));
        textField1.setBounds(350,400,320,30);
        add(textField1);

        JLabel l9 = new JLabel("Aadhar Number:");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(120,450,150,30);
        add(l9);

        textField2 = new JTextField();
        textField2.setFont(new Font("Raleway", Font.BOLD, 18));
        textField2.setBounds(350,450,320,30);
        add(textField2);

        JLabel l10 = new JLabel("Senior Citizen:");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(120,500,150,30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(new Color(208, 200, 187));
        r1.setBounds(350,500,100,30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(new Color(208, 200, 187));
        r2.setBounds(460,500,100,30);
        add(r2);

        ButtonGroup group;
        group = new ButtonGroup();
        group.add(r1);
        group.add(r2);

        JLabel l11 = new JLabel("Existing Account:");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(120,550,180,30);
        add(l11);

        r3 = new JRadioButton("Yes");
        r3.setFont(new Font("Raleway", Font.BOLD, 14));
        r3.setBackground(new Color(208, 200, 187));
        r3.setBounds(350,550,100,30);
        add(r3);

        r4 = new JRadioButton("No");
        r4.setFont(new Font("Raleway", Font.BOLD, 14));
        r4.setBackground(new Color(208, 200, 187));
        r4.setBounds(460,550,100,30);
        add(r4);

        ButtonGroup group1;
        group1 = new ButtonGroup();
        group1.add(r3);
        group1.add(r4);

        JLabel l12 = new JLabel("Form No.");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(680,0,150,30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(750,0,150,30);
        add(l13);


        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.white);
        next.setForeground(Color.black);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);



        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(208, 200, 187));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel =(String) combobox.getSelectedItem();
        String cat =(String) combobox1.getSelectedItem();
        String inc =(String) combobox2.getSelectedItem();
        String edu =(String) combobox3.getSelectedItem();
        String occ =(String) combobox4.getSelectedItem();
        String pan = textField1.getText();
        String aadhar = textField2.getText();
        String seniorc = " ";
        if(r1.isSelected()){
            seniorc = "Yes";
        }else if (r2.isSelected()){
            seniorc ="No";
        }

        String exist =" ";

        if(r3.isSelected()){
            exist = "Yes";
        }else if (r4.isSelected()){
            exist ="No";
        }

        try{
            if(textField1.getText().equals("") || textField2.getText().equals("")){
                JOptionPane.showMessageDialog(null," Fill all the required fields.");
            }
            else{
                Connect connect = new Connect();
                String q = "insert into signup2 values('"+formno+"', '"+rel+"', '"+cat+"', '"+inc+"', '"+edu+"', '"+occ+"', '"+pan+"', '"+aadhar+"', '"+seniorc+"', '"+exist+"' )";
                connect.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup2("");

    }
}
