
import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class qrCodePage extends JFrame implements ActionListener, Page{
    private JPanel panel;
    private JButton backbutton;
    private JButton nextbutton;
    private JButton uploadbutton;
    private JButton logoutbutton;
    private SpringLayout layout;
    public double allpriceDouble;
    private ImageIcon conImageIcon;
    zonePage zonePage = new zonePage();

    public qrCodePage(){
        initComponent();
    }

    public qrCodePage(Double allPrice, ImageIcon conImageIcon) {
        this.allpriceDouble = allPrice;
        this.conImageIcon = conImageIcon;
        initComponent();
    } 

    public void initComponent() {
        setTitle("KaiTicket Major");
        setSize(1280, 960);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        panel = new JPanel(); 
        layout = new SpringLayout();
        panel.setLayout(layout);


        //Set background
        panel.setBackground(Color.BLACK);

        //Create qr icon
        ImageIcon qr = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\qr.jpg");
        Image resizedImage = qr.getImage().getScaledInstance(400, 500, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
        JLabel qrLabel = new JLabel(resizedIcon);

        //Create icon top page
        ImageIcon redImage = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\10.png");
        JLabel redImageLabel = new JLabel(redImage);

        //Create logo icon
        ImageIcon logoIcon = new ImageIcon("D:\\KaiTicketApp\\Project\\Picture\\logo.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
        ImageIcon resizelogo = new ImageIcon(logoImage);
        JLabel logoLabel = new JLabel(resizelogo);

        backbutton = new JButton("Back");
        backbutton.addActionListener(this);
        nextbutton = new JButton("Next");
        nextbutton.addActionListener(this);
        uploadbutton = new JButton("Upload File");
        logoutbutton = new JButton("Logout");

        //Set Button
        backbutton.setBackground(Color.RED);
        backbutton.setForeground(Color.WHITE);
        backbutton.setFocusPainted(false);
        backbutton.setFont(new Font("Arial", Font.BOLD, 14));
        backbutton.setPreferredSize(new Dimension(100, 30));

        nextbutton.setBackground(Color.RED);
        nextbutton.setForeground(Color.WHITE);
        nextbutton.setFocusPainted(false);
        nextbutton.setFont(new Font("Arial", Font.BOLD, 14));
        nextbutton.setPreferredSize(new Dimension(100, 30));

        uploadbutton.setBackground(Color.GRAY);
        uploadbutton.setForeground(Color.WHITE);
        uploadbutton.setFocusPainted(false);
        uploadbutton.setFont(new Font("Arial", Font.BOLD, 14));
        uploadbutton.setPreferredSize(new Dimension(150, 35));
        
        logoutbutton.setBackground(Color.black);
        logoutbutton.setForeground(Color.WHITE);
        logoutbutton.setFocusPainted(false);
        logoutbutton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutbutton.setPreferredSize(new Dimension(100, 30));
        logoutbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
            
        });

        // Create button to upload file
        uploadbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.showOpenDialog(null);
            }
        });

        //Create text
        Label label = new Label();
        label.setText("Payment Methods");
        label.setFont(new Font("Arial",Font.PLAIN,35));
        label.setForeground(Color.WHITE);

        Label allprice = new Label();
        allprice.setText("Price: "+ allpriceDouble + " Bath");
        allprice.setFont(new Font("Arial",Font.PLAIN,25));
        allprice.setForeground(Color.WHITE);

        Label textweb = new Label();
        textweb.setText("KAITICKETMAJOR");
        textweb.setFont(new Font("Arial",Font.PLAIN,35));
        textweb.setForeground(Color.WHITE);
        textweb.setBackground(Color.RED);
        

        panel.add(label);
        panel.add(backbutton);
        panel.add(nextbutton);
        panel.add(uploadbutton);
        panel.add(logoutbutton);
        panel.add(qrLabel);
        panel.add(logoLabel);
        panel.add(textweb);
        panel.add(redImageLabel);
        panel.add(allprice);

        //Set localtion
        layout.putConstraint(SpringLayout.NORTH, backbutton, 870, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, backbutton, 50, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, nextbutton, 870, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, nextbutton, 1100, SpringLayout.WEST, panel); 

        layout.putConstraint(SpringLayout.NORTH, uploadbutton, 820, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, uploadbutton, 530, SpringLayout.WEST, panel); 

        layout.putConstraint(SpringLayout.NORTH, logoutbutton, 30, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, logoutbutton, 1100, SpringLayout.WEST, panel); 

        layout.putConstraint(SpringLayout.NORTH, qrLabel, 225, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, qrLabel, 400, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, label, 145, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, label, 470, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, allprice, 750, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, allprice, 470, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, logoLabel, -10, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, logoLabel, 0, SpringLayout.WEST, panel);

        layout.putConstraint(SpringLayout.NORTH, textweb, 35, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, textweb, 130, SpringLayout.WEST, panel);

        getContentPane().add(panel);
    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == nextbutton) {
            lastPage lastPage = new lastPage(conImageIcon);
            lastPage.setVisible(true);
            setVisible(false);
        }
        if (e.getSource() == backbutton) {
            zonePage.setVisible(true);
            setVisible(false);
        }
    }

}
