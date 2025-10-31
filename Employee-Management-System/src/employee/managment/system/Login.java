package employee.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField tusername;

    JPasswordField tpassward;

    JButton login, back;


    Login(){
//Username bar
      JLabel username = new JLabel("Username");
      username.setBounds(40,20,100,30);
      add(username);

        tusername = new JTextField();
        tusername.setBounds(150,20,150,30);
        add(tusername);
// Passward bar
        JLabel passward = new JLabel("Passward");
        passward.setBounds(40,70,150,30);
        add(passward);

        tpassward = new JPasswordField();
        tpassward.setBounds(150,70,150,30);
        add(tpassward);
//Login button
        login = new JButton("LOGIN");
        login.setBounds(150,140,150,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

//Back button
        back = new JButton("BACK");
        back.setBounds(150,180,150,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);


        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imgg = new JLabel(i33);
        imgg.setBounds(350,10,600,400);
        add(imgg);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);



        setSize(600,300);
        setLocation(450,200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == login){
            try{
                String username = tusername.getText();
                String passward = tpassward.getText();

                conn conn = new conn();
                String query =  "select * from login where username = '"+username+"' and passward= '"+passward+"'";
                ResultSet resultSet = conn.statement.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    new Main_class();

                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or passward");

                }

            }catch (Exception E){
                E.printStackTrace();

            }

        } else if (e.getSource() == back) {
            System.exit(90);
        }
    }

    public static  void main(String s []){
        new Login();
    }
}
