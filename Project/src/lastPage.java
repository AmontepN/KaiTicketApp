
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;

public class lastPage extends JFrame implements ActionListener, Page{
    private JButton logout;
    private JButton buy_concert;
    private JLabel conImgJLabel;
    private ImageIcon conIcon;
   
    static concertList concertList = new concertList();

    public lastPage(){
        initComponent();
    }

    public lastPage(ImageIcon conImgIcon){
        this.conIcon = conImgIcon;
        initComponent();
    }

    public void initComponent() {
        setTitle("KaiTicket Major");
        setSize(1280, 960);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        //Load the image       
        conImgJLabel = new JLabel(conIcon);
        
        ImageIcon redImage = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\10.png");
        JLabel redImageLabel = new JLabel(redImage);

        //สร้าง JButton 
        logout = new JButton("Logout");
        buy_concert = new JButton("Buy tickets again");
        buy_concert.addActionListener(this);

        //Create logo icon
        ImageIcon logoIcon = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\logo.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
        ImageIcon resizelogo = new ImageIcon(logoImage);
        JLabel logoLabel = new JLabel(resizelogo);
 
        //ตกแต่งสี JButton
        logout.setPreferredSize(new Dimension(100,30));
        logout.setBackground(Color.black);
        logout.setForeground(Color.WHITE);
        logout.setFocusPainted(false);
        logout.setFont(new Font("Arial", Font.BOLD, 14));
        buy_concert.setPreferredSize(new Dimension(200,30));
        buy_concert.setBackground(Color.RED);
        buy_concert.setForeground(Color.WHITE);
        buy_concert.setFocusPainted(false);
        buy_concert.setFont(new Font("Arial", Font.BOLD, 14));

        //Link Button
        logout.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e){
            setVisible(false);
            }
        });

        // สร้าง JLabel สำหรับแสดงข้อความ "Thank you"
        JLabel label0 = new JLabel("<html><div style='text-align: center;'>"
        +"Thank you</div></html>");
        JLabel label = new JLabel("<html><div style='text-align: center;'>"
        + " for choosing to purchase concert tickets from us!<br>"
        + " We value customer satisfaction and strive <br>"
        + "to provide the best experience for everyone.</div></html>");
        label0.setFont(new Font("Display", Font.PLAIN, 40));
        label.setHorizontalAlignment(SwingConstants.CENTER); 
        label0.setForeground(Color.WHITE);
        label.setFont(new Font("Consolas", Font.PLAIN, 25));
        label.setHorizontalAlignment(SwingConstants.CENTER); 
        label.setForeground(Color.WHITE);// จัดให้ข้อความอยู่ตรงกลางทั้งในแนวตั้งและแนวนอน
       
        Label textweb = new Label();
        textweb.setText("KAITICKETMAJOR");
        textweb.setFont(new Font("Arial",Font.PLAIN,35));
        textweb.setForeground(Color.WHITE);
        textweb.setBackground(Color.RED);

        // พิ่มคอมโพเนนต์ลงใน JPanel
        panel.add(logout);
        panel.add(buy_concert);
        panel.add(label);
        panel.add(label0);
        panel.setBackground(Color.BLACK);
        panel.add(logoLabel);
        panel.add(textweb);
        panel.add(redImageLabel);
        panel.add(conImgJLabel);
    
        // กำหนด LayoutManager ให้กับ JPanel
        SpringLayout layout = new SpringLayout();
        panel.setLayout(layout);

        //Set Location
        layout.putConstraint(SpringLayout.EAST, logout, -50, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.NORTH, logout, 25, SpringLayout.NORTH, panel);

        layout.putConstraint(SpringLayout.SOUTH, buy_concert, -20, SpringLayout.SOUTH, panel);
        layout.putConstraint(SpringLayout.EAST, buy_concert, -20, SpringLayout.EAST, panel);

        layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, label0, 0, SpringLayout.HORIZONTAL_CENTER, panel);
        layout.putConstraint(SpringLayout.VERTICAL_CENTER, label0, 70, SpringLayout.VERTICAL_CENTER, panel);

        layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, label, 0, SpringLayout.HORIZONTAL_CENTER, panel);
        layout.putConstraint(SpringLayout.VERTICAL_CENTER, label, 150, SpringLayout.VERTICAL_CENTER, panel);

        layout.putConstraint(SpringLayout.NORTH, logoLabel, -10, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, logoLabel, 0, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, conImgJLabel, -300, SpringLayout.NORTH, label);
        layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, conImgJLabel, 0, SpringLayout.HORIZONTAL_CENTER, label);
        
        layout.putConstraint(SpringLayout.NORTH, textweb, 35, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, textweb, 130, SpringLayout.WEST, panel);

        // เพิ่ม JPanel เข้าไปใน JFrame
        getContentPane().add(panel);
    }
    //Link Button
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == buy_concert) {
            concertList.setVisible(true);
            setVisible(false);
        }
    }
}