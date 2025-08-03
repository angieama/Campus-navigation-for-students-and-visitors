import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

// This is the main class that extends JFrame (a Swing GUI window)
public class more extends javax.swing.JFrame {

    public more() {
        initComponents(); // Initialize the GUI components
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        // Declare and initialize the GUI components (labels, buttons, etc.)
        updates = new javax.swing.JLabel();
        amenities = new javax.swing.JLabel();
        events = new javax.swing.JLabel();
        more = new javax.swing.JLabel();
        roomcode = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); // Set the default close operation for the window

        // Configure the "Updates" label
        updates.setText("Updates");
        updates.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                updatesAncestorAdded(evt); // Call the updatesAncestorAdded method when the label is added to the component hierarchy
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        updates.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                updatesMouseClicked(evt); // Call the updatesMouseClicked method when the label is clicked
            }
        });

        // Configure the "Amenities" label (similar to the "Updates" label)
        amenities.setText("Amenities");
        amenities.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                amenitiesAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        amenities.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                amenitiesMouseClicked(evt);
            }
        });

        // Configure the "Events" label (similar to the "Updates" label)
        events.setText("Events");
        events.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                eventsAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        events.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                eventsMouseClicked(evt);
            }
        });

        // Configure the "More" label (similar to the "Updates" label)
        more.setText("More");
        more.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                moreAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        more.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                moreMouseClicked(evt);
            }
        });

        // Configure the "nav" label (similar to the "Updates" label)
        jLabel1.setText("nav");
        jLabel1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });

        // Create a "Settings" button
        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the "Settings" button is clicked
                JOptionPane.showMessageDialog(null, "Settings clicked!");
            }
        });

        // Create a "Notifications" section
        JLabel notificationsLabel = new JLabel("Notifications:");
        JToggleButton notificationsToggle = new JToggleButton("On");
        notificationsToggle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Toggle the text of the toggle button between "On" and "Off"
                if (notificationsToggle.isSelected()) {
                    notificationsToggle.setText("On");
                } else {
                    notificationsToggle.setText("Off");
                }
            }
        });

        JPanel notificationsPanel = new JPanel();
        notificationsPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); // Set the layout for the notifications panel
        notificationsPanel.add(notificationsLabel);
        notificationsPanel.add(notificationsToggle);

        // Create an "About" button
        JButton aboutButton = new JButton("About");
        aboutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the "About" button is clicked
                JOptionPane.showMessageDialog(null, "About clicked!");
            }
        });

        JLabel versionLabel = new JLabel("Version 1.0"); // Display the version number

        // Create a panel to hold the added sections (Settings, Notifications, About)
        JPanel morePanel = new JPanel();
        morePanel.setLayout(new BoxLayout(morePanel, BoxLayout.Y_AXIS)); // Set the layout for the panel
        morePanel.setAlignmentX(LEFT_ALIGNMENT); // Align the panel to the left
        
        // Add the "Settings" button to the panel
        settingsButton.setAlignmentX(LEFT_ALIGNMENT);
        morePanel.add(settingsButton);
        morePanel.add(Box.createVerticalStrut(10)); // Add some vertical spacing
        
        // Add the "Notifications" panel to the main panel
        notificationsPanel.setAlignmentX(LEFT_ALIGNMENT);
        morePanel.add(notificationsPanel);
        morePanel.add(Box.createVerticalStrut(10)); // Add some vertical spacing
        
        // Add the "About" button to the panel
        aboutButton.setAlignmentX(LEFT_ALIGNMENT);
        morePanel.add(aboutButton);
        morePanel.add(Box.createVerticalGlue()); // Add a glue component to push the components to the top

        // Configure the layout for the main window
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(events)
                        .addGap(18, 18, 18)
                        .addComponent(amenities)
                        .addGap(18, 18, 18)
                        .addComponent(updates)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(more)))
                .addContainerGap(70, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(morePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(versionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(morePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(versionLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 117, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(updates)
                    .addComponent(amenities)
                    .addComponent(events)
                    .addComponent(more))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack(); // Size the window to fit the preferred size of its subcomponents
    }

    // Event handlers for the GUI components
    private void updatesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Set the icon for the "Updates" label
        String imagesrc = "update.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        updates.setIcon(imageIcon);
        updates.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        updates.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void updatesMouseClicked(java.awt.event.MouseEvent evt) {
        // Switch to the "updates" tab when the "Updates" label is clicked
        updates jframe = new updates();
        jframe.show(); // Display the "updates" tab
        dispose(); // Remove the current tab
    }

    private void amenitiesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Set the icon for the "Amenities" label
        String imagesrc = "amenities.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        amenities.setIcon(imageIcon);
        amenities.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        amenities.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void amenitiesMouseClicked(java.awt.event.MouseEvent evt) {
        // Switch to the "amenities" tab when the "Amenities" label is clicked
        amenities jframe = new amenities();
        jframe.show(); // Display the "amenities" tab
        dispose(); // Remove the current tab
    }

    private void eventsAncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Set the icon for the "Events" label
        String imagesrc = "event.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        events.setIcon(imageIcon);
        events.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        events.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void eventsMouseClicked(java.awt.event.MouseEvent evt) {
        // Switch to the "events" tab when the "Events" label is clicked
        events jframe = new events();
        jframe.show(); // Display the "events" tab
        dispose(); // Remove the current tab
    }

    private void moreAncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Set the icon for the "More" label
        String imagesrc = "more.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        more.setIcon(imageIcon);
        more.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        more.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void moreMouseClicked(java.awt.event.MouseEvent evt) {
        // Switch to the "more" tab when the "More" label is clicked
        more jframe = new more();
        jframe.show(); // Display the "more" tab
        dispose(); // Remove the current tab
    }

    private void roomcodeAncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Hide the arrow button in the "roomcode" combo box
        roomcode.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                return new JButton() {
                    @Override
                    public int getWidth() {
                        return 0; // Hide the arrow button
                    }
                };
            }
        });
    }

    private void jLabel1AncestorAdded(javax.swing.event.AncestorEvent evt) {
        // Set the icon for the "nav" label
        String imagesrc = "direction.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        jLabel1.setIcon(imageIcon);
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {
        // Switch to the "main" tab when the "nav" label is clicked
        main jframe = new main();
        jframe.show(); // Display the "main" tab
        dispose(); // Remove the current tab
    }

    /**
     * @

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        // Try to set the Nimbus look and feel for the application
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(more.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(more.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(more.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(more.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        // Create a new thread to display the "more" window
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new more().setVisible(true); // Create and show the "more" window
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel amenities;
    private javax.swing.JLabel events;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel more;
    private javax.swing.JComboBox<String> roomcode;
    private javax.swing.JLabel updates;
    // End of variables declaration//GEN-END:variables
}