package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame {

    Ambulance(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);


        JTable table = new JTable();
        table.setBounds(10,34,880,450);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        JLabel label1 = new JLabel("Name");
        label1.setBounds(0,2,100,40);
        label1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label1);


        JLabel label2 = new JLabel("Gender");
        label2.setBounds(175,2,100,40);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label2);


        JLabel label3 = new JLabel("Car_Name");
        label3.setBounds(330,2,100,40);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label3);


        JLabel label4 = new JLabel("Availabel");
        label4.setBounds(535,2,100,40);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label4);


        JLabel label5 = new JLabel("Location");
        label5.setBounds(710,2,100,40);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label5);






        JButton back = new JButton("Back");
        back.setBounds(350,500,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        panel.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });




        try {
            Conn c = new Conn();
            String q = "Select * from Ambulance";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }


        setUndecorated(true);
        setSize(900,600);
        setLocation(300,200);
        setLayout(null);
        setVisible(true);






    }
    public static void main(String[] args) {
        new Ambulance();

    }
}
