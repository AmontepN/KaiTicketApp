import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class concertList extends JFrame implements Page{
    
    private JButton logout;
    private JButton buy_1;
    private JButton buy_2;
    private JButton buy_3;
    private JButton buy_4;

    
    public concertList(){
        initComponent();
    }

    public void initComponent(){
        setTitle("KaiTicket Major");
        setSize(1280, 960);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
            
        //วาดภาพพื้นหลัง
        ImageIcon icon = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\10.png");
        JLabel iconLabel = new JLabel(icon);

        ImageIcon iconcert1  = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\bruno.png");
        Image image1 = iconcert1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedImage1 = new ImageIcon(image1);
        JLabel iconcert1_Label = new JLabel(resizedImage1);

        ImageIcon iconcert2  = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\one.png");
        Image image2 = iconcert2.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedImage2 = new ImageIcon(image2);
        JLabel iconcert2_Label = new JLabel(resizedImage2);

        ImageIcon iconcert3  = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\last-twilight.png");
        Image image3 = iconcert3.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedImage3 = new ImageIcon(image3);
        JLabel iconcert3_Label = new JLabel(resizedImage3);
                
        ImageIcon iconcert4  = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\RBSO.png");
        Image image4 = iconcert4.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedImage4 = new ImageIcon(image4);
        JLabel iconcert4_Label = new JLabel(resizedImage4);
        
        //สร้าง JButton 
        logout = new JButton("Logout");
        buy_1= new JButton("buy");
        buy_2= new JButton("buy");
        buy_3= new JButton("buy");
        buy_4= new JButton("buy");
     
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
         
        //ปุ่ม buy
        buy_1.setPreferredSize(new Dimension(120,30));
        buy_1.setBackground(Color.RED);
        buy_1.setForeground(Color.WHITE);
        buy_1.setFocusPainted(false);
        buy_1.setFont(new Font("Arial", Font.BOLD, 14));
        buy_2.setPreferredSize(new Dimension(120,30));
        buy_2.setBackground(Color.RED);
        buy_2.setForeground(Color.WHITE);
        buy_2.setFocusPainted(false);
        buy_2.setFont(new Font("Arial", Font.BOLD, 14));
        buy_3.setPreferredSize(new Dimension(120,30));
        buy_3.setBackground(Color.RED);
        buy_3.setForeground(Color.WHITE);
        buy_3.setFocusPainted(false);
        buy_3.setFont(new Font("Arial", Font.BOLD, 14));
        buy_4.setPreferredSize(new Dimension(120,30));
        buy_4.setBackground(Color.RED);
        buy_4.setForeground(Color.WHITE);
        buy_4.setFocusPainted(false);
        buy_4.setFont(new Font("Arial", Font.BOLD, 14));

        //Link Button
        buy_1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zonePage zonePage = new zonePage(resizedImage1);
                zonePage.setVisible(true);
                setVisible(false);
            }
        });

        buy_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zonePage zonePage = new zonePage(resizedImage2);
                zonePage.setVisible(true);
                setVisible(false);
            }
        });

        buy_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zonePage zonePage = new zonePage(resizedImage3);
                zonePage.setVisible(true);
                setVisible(false);
            }
        });

        buy_4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zonePage zonePage = new zonePage(resizedImage4);
                zonePage.setVisible(true);
                setVisible(false);
            }
        });

        logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        //Set text
        JLabel txt1= new JLabel("<html><div style='text-align: center;'>"
        +"CONCERT</div></html>");
        txt1.setFont(new Font("Angsana New", Font.PLAIN, 70));
        txt1.setHorizontalAlignment(SwingConstants.CENTER); 
        txt1.setForeground(Color.WHITE);

        JLabel txt2= new JLabel("<html><div style='text-align: center;'>"
        + " BRUNO MARS LIVE IN BANGKOK<br>"
        + " Saturday 30 March - Sunday 31 March 2024<br>"
        + "สนามราชมังคลากีฬาสถาน</div></html>");
        txt2.setFont(new Font("Angsana New", Font.PLAIN, 18));
        txt2.setHorizontalAlignment(SwingConstants.CENTER); 
        txt2.setForeground(Color.WHITE);

        JLabel txt3= new JLabel("<html><div style='text-align: center;'>"
        + " ONE ฟินเวอร์ ตอน Mystery Box Fan ConcertK<br>"
        + "Sunday 24 March 2024 <br>"
        + "บีซีซี ฮอลล์ เซ็นทรัล พลาซ่า ลาดพร้าว ชั้น 5</div></html>");
        txt3.setFont(new Font("Angsana New", Font.PLAIN, 18));
        txt3.setHorizontalAlignment(SwingConstants.CENTER); 
        txt3.setForeground(Color.WHITE);

        JLabel txt4= new JLabel("<html><div style='text-align: center;'>"
        + " Last Twilight New Dawn Live On Stage<br>"
        + "Saturday 30 March 2024 <br>"
        + "ยูเนี่ยน ฮอลล์, ศูนย์การค้ายูเนี่ยน มอลล์ </div></html>");
        txt4.setFont(new Font("Angsana New", Font.PLAIN, 18));
        txt4.setHorizontalAlignment(SwingConstants.CENTER); 
        txt4.setForeground(Color.WHITE);

        JLabel txt5= new JLabel("<html><div style='text-align: center;'>"
        + "  Hollywood Soundtracks by Hans Zimmer<br>"
        + "Friday 29 March - Saturday 30 March 2024 <br>"
        + "ศูนย์วัฒนธรรมแห่งประเทศไทย หอประชุมใหญ่</div></html>");
        txt5.setFont(new Font("Angsana New", Font.PLAIN, 18));
        txt5.setHorizontalAlignment(SwingConstants.CENTER); 
        txt5.setForeground(Color.WHITE);

        Label textweb = new Label();
        textweb.setText("KAITICKETMAJOR");
        textweb.setFont(new Font("Arial",Font.PLAIN,35));
        textweb.setForeground(Color.WHITE);
        textweb.setBackground(Color.RED);

        //เพิ่มคอมโพเนนต์ลงใน JPanel
        panel.add(logout);
        panel.add(logoLabel);
        panel.setBackground(Color.BLACK);
        panel.add(buy_1);
        panel.add(buy_2);
        panel.add(buy_3);
        panel.add(buy_4);
        panel.add(txt1);
        panel.add(txt2);
        panel.add(txt3); 
        panel.add(txt4);
        panel.add(txt5);
        panel.add(textweb);
        panel.add(iconLabel);
        panel.add(iconcert1_Label);
        panel.add(iconcert2_Label);
        panel.add(iconcert3_Label);
        panel.add(iconcert4_Label);
        
        // กำหนด LayoutManager ให้กับ JPanel
        SpringLayout layout = new SpringLayout();
        panel.setLayout(layout);

        //Set Location
        layout.putConstraint(SpringLayout.EAST, logout, -50, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.NORTH, logout, 25, SpringLayout.NORTH, panel);
        
        layout.putConstraint(SpringLayout.NORTH,buy_1, 650, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, buy_1, 90, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,buy_2,650, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, buy_2, 400, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,buy_3,650, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, buy_3, 730, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,buy_4,650, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, buy_4, 1040, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,txt1, 120, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt1, 30, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,txt2, 500, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt2, 30, SpringLayout.WEST, panel);
        
        layout.putConstraint(SpringLayout.NORTH,txt3, 500, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt3, 350, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,txt4, 500, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt4, 680, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH,txt5, 500, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt5, 1000, SpringLayout.WEST, panel);
        
        layout.putConstraint(SpringLayout.NORTH, logoLabel, -10, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, logoLabel, 0, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, iconcert1_Label, 280, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, iconcert1_Label, 40, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, iconcert2_Label, 280, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, iconcert2_Label, 370, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, iconcert3_Label, 280, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, iconcert3_Label, 680, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, iconcert4_Label, 280, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, iconcert4_Label, 1010, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, textweb, 35, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, textweb, 130, SpringLayout.WEST, panel);

        getContentPane().add(panel);
    }

}
