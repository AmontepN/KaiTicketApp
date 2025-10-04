import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class zonePage extends JFrame implements Page{
    
    private JPanel panel;
    private JButton zoneA1;
    private JButton zoneA2;
    private JButton zoneB1;
    private JButton zoneB2;
    private JButton zoneB3;
    private JButton zoneC1;
    private JButton zoneC2;
    private JButton zoneC3;
    private JButton zoneC4;
    private JButton zoneC5;
    private SpringLayout layout;
    private JTextField stageTextField;
    private JButton BackButton;
    private JButton LogoutButton;
    private ImageIcon redImage;
    private JLabel redImgLabel;
    public int numberOfTicket;
    public TextField numberTicketTextField;
    public double TicketPrice = 0;
    private double allPay;
    static concertList concertList = new concertList();
    private ImageIcon conImageIcon;

    public zonePage(){
        initComponent();
    }

    public zonePage(ImageIcon conImageIcon){
        this.conImageIcon = conImageIcon;
        initComponent();
    }

    public void initComponent(){
        setTitle("KaiTicket Major");
        setSize(1280, 960);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        panel = new JPanel(); 
        layout = new SpringLayout();
        panel.setLayout(layout);

        
        redImage = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\10.png");
        redImgLabel = new JLabel(redImage);

        JLabel txt1= new JLabel("<html><div style='text-align: center;'>"
        +"SELECT THE ZONE</div></html>");
        txt1.setFont(new Font("Angsana New", Font.PLAIN, 70));
        txt1.setHorizontalAlignment(SwingConstants.CENTER); 
        txt1.setForeground(Color.WHITE);

        Label textweb = new Label();
        textweb.setText("KAITICKETMAJOR");
        textweb.setFont(new Font("Arial",Font.PLAIN,35));
        textweb.setForeground(Color.WHITE);
        textweb.setBackground(Color.RED);

        zoneA1 = new JButton("A1");
        zoneA2 = new JButton("A2");
        zoneB1 = new JButton("B1");
        zoneB2 = new JButton("B2");
        zoneB3 = new JButton("B3");
        zoneC1 = new JButton("C1");
        zoneC2 = new JButton("C2");
        zoneC3 = new JButton("C3");
        zoneC4 = new JButton("C4");
        zoneC5 = new JButton("C5");

        BackButton = new JButton("Back");
        LogoutButton = new JButton("Logout");

        LogoutButton.setPreferredSize(new Dimension(100,30));
        LogoutButton.setBackground(Color.black);
        LogoutButton.setForeground(Color.WHITE);
        LogoutButton.setFocusPainted(false);
        LogoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        LogoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
            
        });
        
        BackButton.setBackground(Color.RED);
        BackButton.setForeground(Color.WHITE);
        BackButton.setFocusPainted(false);
        BackButton.setFont(new Font("Arial", Font.BOLD, 14));
        BackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                concertList.setVisible(true);
                setVisible(false);
            }
         });


        stageTextField = new JTextField("STAGE");
        stageTextField.setEditable(false);
        stageTextField.setFont(new Font("Arial", Font.BOLD, 24));
        stageTextField.setForeground(Color.WHITE); 
        stageTextField.setHorizontalAlignment(SwingConstants.CENTER);
        stageTextField.setBackground(Color.GRAY);
        stageTextField.setPreferredSize(new Dimension(300, 40));

        zoneA1.setPreferredSize(new Dimension(400,65));
        zoneA1.setBackground(Color.MAGENTA);
        zoneA1.setFocusPainted(false);
        zoneA1.setFont(new Font("Arial", Font.BOLD, 20));
        zoneA1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 2500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
                
            }           
        });
        
        zoneA2.setPreferredSize(new Dimension(250,70));
        zoneA2.setBackground(Color.MAGENTA);
        zoneA2.setFocusPainted(false);
        zoneA2.setFont(new Font("Arial", Font.BOLD, 20));
        zoneA2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 2500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneB1.setPreferredSize(new Dimension(70,70));
        zoneB1.setBackground(Color.GREEN);
        zoneB1.setFocusPainted(false);
        zoneB1.setFont(new Font("Arial", Font.BOLD, 20));
        zoneB1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 1500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneB2.setPreferredSize(new Dimension(70,70));
        zoneB2.setBackground(Color.GREEN);
        zoneB2.setFocusPainted(false);
        zoneB2.setFont(new Font("Arial", Font.BOLD, 20));
        zoneB2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 1500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneB3.setPreferredSize(new Dimension(386,60));
        zoneB3.setBackground(Color.GREEN);
        zoneB3.setFocusPainted(false);
        zoneB3.setFont(new Font("Arial", Font.BOLD, 20));
        zoneB3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 1500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneC1.setPreferredSize(new Dimension(65, 65));
        zoneC1.setBackground(Color.YELLOW);
        zoneC1.setFocusPainted(false);
        zoneC1.setFont(new Font("Arial", Font.BOLD, 20));
        zoneC1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneC2.setPreferredSize(new Dimension(65, 65));
        zoneC2.setBackground(Color.YELLOW);
        zoneC2.setFocusPainted(false);
        zoneC2.setFont(new Font("Arial", Font.BOLD, 20));
        zoneC2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneC3.setPreferredSize(new Dimension(140,60));
        zoneC3.setBackground(Color.YELLOW);
        zoneC3.setFocusPainted(false);
        zoneC3.setFont(new Font("Arial", Font.BOLD, 20));
        zoneC3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });
        
        zoneC4.setPreferredSize(new Dimension(140,60));
        zoneC4.setBackground(Color.YELLOW);
        zoneC4.setFocusPainted(false);
        zoneC4.setFont(new Font("Arial", Font.BOLD, 20));
        zoneC4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        zoneC5.setPreferredSize(new Dimension(800,40));
        zoneC5.setBackground(Color.YELLOW);
        zoneC5.setFocusPainted(false);
        zoneC5.setFont(new Font("Arial", Font.BOLD, 20));
        zoneC5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numberOfTicket = 1;
                TicketPrice = 500;
                allPay= numberOfTicket * TicketPrice;
                addPopup(panel);
            }           
        });

        //Create logo icon
        ImageIcon logoIcon = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\logo.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
        ImageIcon resizelogo = new ImageIcon(logoImage);
        JLabel logoLabel = new JLabel(resizelogo);

        // Add components to JFrame
        panel.add(zoneA1);
        panel.add(zoneA2);
        panel.add(zoneB1);
        panel.add(zoneB2);
        panel.add(zoneB3);
        panel.add(zoneC1);
        panel.add(zoneC2);
        panel.add(zoneC3);
        panel.add(zoneC4);
        panel.add(zoneC5);
        panel.add(LogoutButton);
        panel.add(BackButton);
        panel.add(logoLabel);
        panel.add(textweb);
        panel.add(redImgLabel);
        panel.setBackground(Color.BLACK);
        panel.add(stageTextField);
        panel.add(txt1);

        layout.putConstraint(SpringLayout.NORTH,txt1, 110, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, txt1, 30, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.EAST, LogoutButton, -50, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.NORTH, LogoutButton, 25, SpringLayout.NORTH, panel);

        layout.putConstraint(SpringLayout.SOUTH,BackButton, -20, SpringLayout.SOUTH, panel);
        layout.putConstraint(SpringLayout.WEST, BackButton, 10, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, stageTextField, 200, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, stageTextField, 490, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, zoneA1, 35, SpringLayout.SOUTH, stageTextField);
        layout.putConstraint(SpringLayout.WEST, zoneA1, 440, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, zoneA2, 25, SpringLayout.SOUTH, zoneA1);
        layout.putConstraint(SpringLayout.WEST, zoneA2, 7, SpringLayout.EAST, zoneB1);

        layout.putConstraint(SpringLayout.NORTH, zoneB1, 25, SpringLayout.SOUTH, zoneA1);
        layout.putConstraint(SpringLayout.WEST, zoneB1, 437, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, zoneB2, 25, SpringLayout.SOUTH, zoneA1);
        layout.putConstraint(SpringLayout.WEST, zoneB2, 7, SpringLayout.EAST, zoneA2);
        
        layout.putConstraint(SpringLayout.WEST, zoneC3, 300, SpringLayout.WEST, panel);
        layout.putConstraint(SpringLayout.NORTH, zoneC3, 25, SpringLayout.SOUTH, zoneB1);

        layout.putConstraint(SpringLayout.WEST, zoneB3, 7, SpringLayout.EAST, zoneC3);
        layout.putConstraint(SpringLayout.NORTH, zoneB3, 25, SpringLayout.SOUTH, zoneA2);

        layout.putConstraint(SpringLayout.WEST, zoneC4, 7, SpringLayout.EAST, zoneB3);
        layout.putConstraint(SpringLayout.NORTH, zoneC4, 25, SpringLayout.SOUTH, zoneC2);

        layout.putConstraint(SpringLayout.NORTH, zoneC1, 30, SpringLayout.SOUTH, zoneA1);
        layout.putConstraint(SpringLayout.EAST, zoneC1, -7, SpringLayout.WEST, zoneB1);

        layout.putConstraint(SpringLayout.NORTH, zoneC2, 30, SpringLayout.SOUTH, zoneA1);
        layout.putConstraint(SpringLayout.WEST, zoneC2, 7, SpringLayout.EAST, zoneB2);

        layout.putConstraint(SpringLayout.NORTH, zoneC5, 20, SpringLayout.SOUTH, zoneB3);
        layout.putConstraint(SpringLayout.WEST, zoneC5, 235, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, redImgLabel, 0, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, redImgLabel, 0, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, logoLabel, -10, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, logoLabel, 0, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, textweb, 35, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, textweb, 130, SpringLayout.WEST, panel);

        getContentPane().add(panel);
       
    }
    // Method เพิ่มPop upใน JPanel
    private void addPopup(JPanel panel) {
        JButton plusButton = new JButton("+");
        JButton minusButton = new JButton("-");
        JTextField numberTicketTextField = new JTextField(String.valueOf(numberOfTicket));
        JButton NextButton = new JButton("Next");
        ImageIcon redPopup = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\red.jpg");
        JLabel redPopupLabel = new JLabel(redPopup);
        JTextField numberOfTicketTextField = new JTextField("Number of tickets");
        JTextField allPricJTextField = new JTextField("Price: " + allPay);

        allPricJTextField.setEditable(false);
        allPricJTextField.setFont(new Font("Arial", Font.BOLD, 14));
        allPricJTextField.setForeground(Color.BLACK);
        allPricJTextField.setBackground(Color.WHITE);
        allPricJTextField.setPreferredSize(new Dimension(120, 25));

        numberOfTicketTextField.setEditable(false);
        numberOfTicketTextField.setFont(new Font("Arial", Font.BOLD, 24));
        numberOfTicketTextField.setForeground(Color.WHITE); 
        numberOfTicketTextField.setHorizontalAlignment(SwingConstants.CENTER);
        numberOfTicketTextField.setBackground(Color.GRAY);
        numberOfTicketTextField.setPreferredSize(new Dimension(300, 40));

        redPopupLabel.setPreferredSize(new Dimension(300,300));

        NextButton.setPreferredSize(new Dimension(200,30));
        NextButton.setBackground(Color.BLACK);
        NextButton.setForeground(Color.WHITE);
        NextButton.setFocusPainted(false);
        NextButton.setFont(new Font("Arial", Font.BOLD, 14));
        NextButton.setPreferredSize(new Dimension(150,30));
        NextButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                qrCodePage qrCodePage = new qrCodePage(allPay,conImageIcon);
                qrCodePage.setVisible(true);
                setVisible(false);
                allPay = numberOfTicket * TicketPrice;
                
            }
            
        });

        numberTicketTextField.setFont(new Font("Arial", Font.BOLD, 20));
        numberTicketTextField.setForeground(Color.BLACK); 
        numberTicketTextField.setBackground(Color.WHITE);
        numberTicketTextField.setHorizontalAlignment(JTextField.CENTER);
        numberTicketTextField.setPreferredSize(new Dimension(40, 40));
        numberTicketTextField.setEditable(false);

        plusButton.setBackground(Color.BLACK);
        plusButton.setForeground(Color.WHITE);
        plusButton.setFont(new Font("Arial", Font.BOLD, 14));
        plusButton.setFocusPainted(false);

        minusButton.setBackground(Color.BLACK);
        minusButton.setForeground(Color.WHITE);
        minusButton.setFont(new Font("Arial", Font.BOLD, 14));
        minusButton.setFocusPainted(false);

        plusButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                numberOfTicket++;
                if (numberOfTicket > 4 ) {
                    numberOfTicket = 4;
                }
                numberTicketTextField.setText(String.valueOf(numberOfTicket));
                allPay = numberOfTicket * TicketPrice;
                allPricJTextField.setText("Price: " + allPay);
            }
        });

        minusButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                numberOfTicket--;
                if (numberOfTicket < 1) {
                    numberOfTicket = 1;
                }
                numberTicketTextField.setText(String.valueOf(numberOfTicket));
                allPay = numberOfTicket * TicketPrice;
                allPricJTextField.setText("Price: " + allPay);
            }
        });

        NextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
            }
        });

        panel.add(plusButton);
        panel.add(minusButton);
        panel.add(numberTicketTextField);
        panel.add(NextButton);
        panel.add(redPopupLabel);
        panel.add(numberOfTicketTextField);
        panel.add(allPricJTextField);

              
        layout.putConstraint(SpringLayout.SOUTH, NextButton, -20, SpringLayout.SOUTH, panel);
        layout.putConstraint(SpringLayout.EAST, NextButton, -75, SpringLayout.EAST, panel);

        layout.putConstraint(SpringLayout.EAST, plusButton, -62, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.SOUTH, plusButton, -100, SpringLayout.SOUTH, panel);

        layout.putConstraint(SpringLayout.EAST, numberTicketTextField, -30, SpringLayout.WEST, plusButton);
        layout.putConstraint(SpringLayout.SOUTH, numberTicketTextField, -100, SpringLayout.SOUTH, panel);

        layout.putConstraint(SpringLayout.EAST, minusButton, -30, SpringLayout.WEST, numberTicketTextField);
        layout.putConstraint(SpringLayout.SOUTH, minusButton, -100, SpringLayout.SOUTH, panel);

        layout.putConstraint(SpringLayout.EAST, redPopupLabel, 0, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.SOUTH, redPopupLabel, 0, SpringLayout.SOUTH, panel);

        layout.putConstraint(SpringLayout.EAST, numberOfTicketTextField, 0, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.SOUTH, numberOfTicketTextField, -260, SpringLayout.SOUTH, panel);

        layout.putConstraint(SpringLayout.EAST, allPricJTextField, -90, SpringLayout.EAST, panel);
        layout.putConstraint(SpringLayout.SOUTH, allPricJTextField, -10, SpringLayout.NORTH, NextButton);

        panel.revalidate(); // รีเรนเดอร์ JPanel เพื่อแสดงปุ่มใหม่
    }      
}
