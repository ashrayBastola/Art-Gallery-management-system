/**
 * this is the Art Gallery GUI Class
 * @author Ashray
 * 2025-08-29
 */

//import of GUI based on this code
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class ArtGalleryGUI {
    private JFrame frame;
    private JTextField idField, nameField, contactField, ticketPriceField;
    private JTextField artnameField, artpriceField, cancellationField;
    private JRadioButton maleBtn, femaleBtn, othersBtn;
    private JTextArea outputArea;
    private JButton addVisitorBtn, logVisitBtn, buyProductBtn, calcDiscountBtn;
    private JButton calcRewardBtn, cancelProductBtn, generateBillBtn, displayDetailsBtn;
    private JButton clearFieldsBtn, saveBtn, readBtn, assignAdvisorBtn, checkUpgradeBtn;
    private JComboBox<String> ticketTypeBox, dayCombo, monthCombo, yearCombo;
    //  here is the , string for Data and  Date arrays
    private ArrayList<ArtGalleryVisitor> visitorList;
    private String[] days = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12",
            "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23",
            "24", "25", "26", "27", "28", "29", "30", "31"};
    private String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
    private String[] years = {"2023", "2024", "2025", "2026", "2027"};

    // thia is a main Constructor  , which setup whole GUI interface.
    public ArtGalleryGUI() {
        visitorList = new ArrayList<>();
        frame = new JFrame("Art Gallery Management System");
        frame.setSize(1050, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(createLeftPanel(), BorderLayout.WEST);
        frame.add(createCenterPanel(), BorderLayout.CENTER);
        frame.add(createBottomPanel(), BorderLayout.SOUTH);
        // Actionlisterner for making the autoupdate of the price of ticket 
        ticketTypeBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    updateTicketPrice();
                } });
        updateTicketPrice();
        // it Connect all buttons to their action methods
        setupButtonListeners();
    }
    /* this is the main section for making the button funtional by usng action listener
     * here are all buttons , starting from the setup for buttons
     * to ending the buttons by a buttons - check upgrade. 
     */
    private void setupButtonListeners() {
        addVisitorBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    addVisitor();
                }
            });
        logVisitBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    logVisit();
                }
            });
        buyProductBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buyProduct();
                }
            });
        calcDiscountBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    calculateDiscount();
                }
            });
        calcRewardBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    calculateReward();
                }
            });
        cancelProductBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    cancelProduct();
                }
            });
        generateBillBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    generateBill();
                }
            });
        displayDetailsBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    displayVisitorDetails();
                }
            });
        clearFieldsBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    clearFields();
                }
            });
        saveBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    saveToFile();
                }
            });
        readBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    readFromFile();
                }
            });
        assignAdvisorBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    assignPersonalArt();
                }
            });
        checkUpgradeBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    checkUpgrade();
                }
            });
    }
    // this is the leftpanel section , for makaing with a input fields.
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new GridLayout(10, 2, 5, 5));
        panel.add(new JLabel("Visitor ID:"));
        idField = new JTextField();
        panel.add(idField);
        panel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        panel.add(nameField);
        panel.add(new JLabel("Contact Number:"));
        contactField = new JTextField();
        panel.add(contactField);
        
        panel.add(new JLabel("Gender:"));
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        othersBtn = new JRadioButton("Other");
        ButtonGroup gGroup = new ButtonGroup();
        gGroup.add(maleBtn);
        gGroup.add(femaleBtn);
        gGroup.add(othersBtn);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        genderPanel.add(othersBtn);
        panel.add(genderPanel);

        panel.add(new JLabel("Registration Date:"));
        dayCombo = new JComboBox<>(days);
        monthCombo = new JComboBox<>(months);
        yearCombo = new JComboBox<>(years);
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.add(dayCombo);
        datePanel.add(monthCombo);
        datePanel.add(yearCombo);
        panel.add(datePanel);

        panel.add(new JLabel("Ticket Type:"));
        ticketTypeBox = new JComboBox<>(new String[]{"Standard", "Elite"});
        panel.add(ticketTypeBox);

        panel.add(new JLabel("Ticket Price:"));
        ticketPriceField = new JTextField();
        ticketPriceField.setEditable(false);
        panel.add(ticketPriceField);

        return panel;
    }

    // this is for center panel with output area and artwork fields
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        JLabel outputLabel = new JLabel("Output:");
        outputArea = new JTextArea(3, 20); 
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false);
        outputArea.setPreferredSize(new Dimension(280, 80)); 
        outputArea.setBorder(new LineBorder(java.awt.Color.GRAY)); 
        
        centerPanel.add(outputLabel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JPanel artPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        artPanel.add(new JLabel("Artwork Name:"));
        artnameField = new JTextField();
        artPanel.add(artnameField);

        artPanel.add(new JLabel("Artwork Price:"));
        artpriceField = new JTextField();
        artPanel.add(artpriceField);

        artPanel.add(new JLabel("Cancellation Reason:"));
        cancellationField = new JTextField();
        artPanel.add(cancellationField);

        centerPanel.add(artPanel, BorderLayout.SOUTH);

        return centerPanel;
    }

    // this is the  bottom panel for all  action buttons
    private JPanel createBottomPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(3, 5, 10, 10));
        Dimension bigButton = new Dimension(130, 36);
        
        addVisitorBtn = new JButton("Add Visitor"); 
        addVisitorBtn.setPreferredSize(bigButton);
        logVisitBtn = new JButton("Log Visit");
        logVisitBtn.setPreferredSize(bigButton);
        buyProductBtn = new JButton("Buy Product");
        buyProductBtn.setPreferredSize(bigButton);
        calcDiscountBtn = new JButton("Calculate Discount");
        calcDiscountBtn.setPreferredSize(bigButton);
        calcRewardBtn = new JButton("Calculate Reward Points");
        calcRewardBtn.setPreferredSize(bigButton);
        cancelProductBtn = new JButton("Cancel Product");
        cancelProductBtn.setPreferredSize(bigButton);
        generateBillBtn = new JButton("Generate Bill");
        generateBillBtn.setPreferredSize(bigButton);
        displayDetailsBtn = new JButton("Display Details");
        displayDetailsBtn.setPreferredSize(bigButton);
        clearFieldsBtn = new JButton("Clear Fields"); 
        clearFieldsBtn.setPreferredSize(bigButton);
        saveBtn = new JButton("Save to File"); 
        saveBtn.setPreferredSize(bigButton);
        readBtn = new JButton("Read from File");
        readBtn.setPreferredSize(bigButton);
        assignAdvisorBtn = new JButton("Assign Advisor");
        assignAdvisorBtn.setPreferredSize(bigButton);
        checkUpgradeBtn = new JButton("Check Upgrade");
        checkUpgradeBtn.setPreferredSize(bigButton);
        buttonPanel.add(addVisitorBtn);
        buttonPanel.add(logVisitBtn);
        buttonPanel.add(buyProductBtn);
        buttonPanel.add(calcDiscountBtn);
        buttonPanel.add(calcRewardBtn);
        buttonPanel.add(cancelProductBtn);
        buttonPanel.add(generateBillBtn);
        buttonPanel.add(displayDetailsBtn);
        buttonPanel.add(clearFieldsBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(readBtn);
        buttonPanel.add(assignAdvisorBtn);
        buttonPanel.add(checkUpgradeBtn);
        return buttonPanel;
    }

    // for  update ticket price based on the visitor choice of selection  a ticket.
    private void updateTicketPrice() {
        String type = (String) ticketTypeBox.getSelectedItem();
        if ("Standard".equals(type)) {
            ticketPriceField.setText("1000");
        } else if ("Elite".equals(type)) {
            ticketPriceField.setText("2000");
        }
    }
    // this is for addvisitor , where visitor get added  by  all information of fields.
    private void addVisitor() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            for (ArtGalleryVisitor gallery : visitorList) {
                if (gallery.getVisitorId() == id) {
                    showMessage("Visitor ID already exists.");
                    return;
                }
            }

            String name = nameField.getText().trim();
            String contact = contactField.getText().trim();
            String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "Other";
            String date = dayCombo.getSelectedItem() + "-" + monthCombo.getSelectedItem() + "-" + yearCombo.getSelectedItem();
            String type = (String) ticketTypeBox.getSelectedItem();
            double price = Double.parseDouble(ticketPriceField.getText());

            ArtGalleryVisitor visitor;
            if ("Elite".equalsIgnoreCase(type)) {
                visitor = new EliteVisitor(id, name, gender, contact, date, price, type);
            } else {
                visitor = new StandardVisitor(id, name, gender, contact, date, price, type);
            }
            visitorList.add(visitor);
            showMessage("Visitor added successfully.");
        } catch (NumberFormatException e) {
            showMessage("Invalid ID or Ticket Price.");
        }
    }

    // to make a Log a visit for the selected visitor . 
    private void logVisit() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            gallery.logVisit();
            showMessage("Visit logged for " + gallery.getFullName());
        }
    }

    // to by an  artwork for the selected visitor
    private void buyProduct() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            try {
                String art = artnameField.getText().trim();
                double price = Double.parseDouble(artpriceField.getText().trim());
                showMessage(gallery.buyProduct(art, price));
            } catch (Exception e) {
                showMessage("Invalid artwork price.");
            }
        }
    }

    //calculate discount ,for selected visitor based on their purchases. 
    private void calculateDiscount() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            double d = gallery.calculateDiscount();
            outputArea.setText("Discount for " + gallery.getFullName() + ": " + d);
        }
    }

    // to calculate reward points for the selected visitor based on their purchases 
    private void calculateReward() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            double rp = gallery.calculateRewardPoint();
            outputArea.setText("Reward Points for " + gallery.getFullName() + ": " + rp);
        }
    }

    // to make a  Cancel an artwork purchase for the selected visitor
    private void cancelProduct() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            String art = artnameField.getText().trim();
            String reason = cancellationField.getText().trim();
            showMessage(gallery.cancelProduct(art, reason));
        }
    }
    //to generate the bill for the visitor.
    private void generateBill() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            gallery.generateBill();
            String billText = "Visitor ID: " + gallery.getVisitorId() + "\n" +
                "Visitor Name: " + gallery.getFullName() + "\n" +
                "Artwork Name: " + (gallery.getArtworkName() == null ? "" : gallery.getArtworkName()) + "\n" +
                "Artwork Price: " + gallery.getArtworkPrice() + "\n" +
                "Discount Amount: " + gallery.getDiscountAmount() + "\n" +
                "Final Price: " + gallery.getFinalPrice() + "\n";
            outputArea.setText(billText);
            try {
                java.nio.file.Files.write(java.nio.file.Paths.get("bill_" + gallery.getVisitorId() + ".txt"),
                    billText.getBytes());
                showMessage("Bill exported to bill_" + gallery.getVisitorId() + ".txt");
            } catch (Exception ex) {
                showMessage("Bill export failed: " + ex.getMessage());
            }
        }
    }
    // to display the details of selected visitor in the output section 
    private void displayVisitorDetails() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery != null) {
            String details = "Visitor Details\n"
                + "ID: " + gallery.getVisitorId() + "\n"
                + "Name: " + gallery.getFullName() + "\n"
                + "Gender: " + gallery.getGender() + "\n"
                + "Contact: " + gallery.getContactNumber() + "\n"
                + "Registration Date: " + gallery.getRegistrationDate() + "\n"
                + "Ticket Type: " + gallery.getTicketType() + "\n"
                + "Ticket Cost: " + gallery.getTicketCost() + "\n"
                + "Visit Count: " + gallery.getVisitCount() + "\n"
                + "Reward Points: " + gallery.getRewardPoints() + "\n"
                + "Cancel Count: " + gallery.getCancelCount() + " / " + gallery.getCancelLimit() + "\n"
                + "Active: " + gallery.isActive() + "\n"
                + "Bought: " + gallery.isBought() + " (count: " + gallery.getBuyCount() + ")\n"
                + "Artwork: " + (gallery.getArtworkName() == null ? "-" : gallery.getArtworkName()) + "\n"
                + "Artwork Price: " + gallery.getArtworkPrice() + "\n"
                + "Discount: " + gallery.getDiscountAmount() + "\n"
                + "Final Price: " + gallery.getFinalPrice() + "\n";

            if (gallery instanceof StandardVisitor) {
                StandardVisitor standard = (StandardVisitor) gallery;
                details += "Eligible For Discount Upgrade: " + standard.getIsEligibleForDiscountUpgrade() + "\n";
                details += "Visit Limit: " + standard.getVisitLimit() + "\n";
                details += "Discount Percent: " + standard.getDiscountPercent() + "\n";
            } else if (gallery instanceof EliteVisitor) {
                EliteVisitor elite = (EliteVisitor) gallery;
                details += "Assigned Personal Art Advisor: " + elite.isAssignedPersonalArtAdvisor() + "\n";
                details += "Exclusive Event Access: " + elite.isExclusiveEventAccess() + "\n";
            }
            outputArea.setText(details);
        }
    }

    // to clear all input fields and output area . 
    private void clearFields() {
        idField.setText(""); 
        nameField.setText(""); 
        contactField.setText("");
        ticketPriceField.setText(""); 
        artnameField.setText("");
        artpriceField.setText(""); 
        cancellationField.setText("");
        outputArea.setText("");
    }
    // to make a data save to the file, by using the object in the string format  .
    private void saveToFile() {
        try {
            File file = new File("VisitorDetails.txt"); 
            FileWriter fw = new FileWriter(file);
            fw.write(String.format("%-5s %-15s %-10s %-15s %-25s %-10s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                    "ID", "Name", "Gender", "Phone", "Registration Date", "Plan", "Price", "Attendance", "Loyalty", "Active", "Purchases", "Discount", "Net", "Artwork"));
            for (ArtGalleryVisitor v : visitorList) {
                fw.write(v.toString() + "\n");
            }
            fw.close();
            showMessage("Data saved to VisitorDetails.txt");
        } catch (Exception e) {
            showMessage("Save failed: " + e.getMessage());
        }
    }

    // to read the data from the selected file by using the file object 
    private void readFromFile() {
        try {
            File file = new File("VisitorDetails.txt"); 
            FileReader reader = new FileReader(file);
            StringBuilder data = new StringBuilder();
            int character;
            while ((character = reader.read()) != -1) {
                data.append((char) character);
            }
            reader.close();
            JFrame readerFrame = new JFrame("Visitor Records");
            readerFrame.setSize(800, 500);
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setText(data.toString());
            readerFrame.add(new JScrollPane(area));
            readerFrame.setLocationRelativeTo(frame);
            readerFrame.setVisible(true);
        } catch (Exception e) {
            showMessage("Read failed: " + e.getMessage());
        }
    }

    private void assignPersonalArt() {
        ArtGalleryVisitor gallery = findVisitor();

        if (gallery == null) {
            showMessage("Visitor ID not found.");
            return;
        }

        if (gallery instanceof EliteVisitor) {
            EliteVisitor elite = (EliteVisitor) gallery;
            boolean ok = elite.assignPersonalArtAdvisor();

            if (ok) {
                elite.exclusiveEventAccess();
                showMessage("Personal Art Advisor successfully assigned! Event access updated  .");
            } else {
                showMessage("  Not enough reward points.");
            }
        } else {
            showMessage("Only Elite Visitors are eligible for a Personal Art Advisor.");
        }
    }
    // to check if standard visitor can upgrade discount when he get more than 5000 reward poitns.
    private void checkUpgrade() {
        ArtGalleryVisitor gallery = findVisitor();
        if (gallery instanceof StandardVisitor) {
            boolean ok = ((StandardVisitor) gallery).checkDiscountUpgrade();
            showMessage(ok ? "Discount upgraded." : "Successfully upgraded ");
        } else {
            showMessage("Only Standard Visitors can check upgrade.");
        }
    }

    // this is to  find visitor by ID from the list . 
    private ArtGalleryVisitor findVisitor() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            for (ArtGalleryVisitor gallery : visitorList) {
                if (gallery.getVisitorId() == id) {
                    return gallery;
                }
            }
            showMessage("Visitor not found");
        } catch (Exception e) {
            showMessage("Invalid ID");
        }
        return null;
    }
    // to display  show dailog message to user
    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(frame, msg);
    }
    // show the GUI.
    public void show() {
        frame.setVisible(true);
    }
    // to  starts the application this is the main methods.
    public static void main(String[] args) {
        ArtGalleryGUI gui = new ArtGalleryGUI();
        gui.show();
    }
}
