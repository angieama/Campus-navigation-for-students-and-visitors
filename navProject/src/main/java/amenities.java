import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class amenities extends javax.swing.JFrame {

    public amenities() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        updates = new javax.swing.JLabel();
        amenities = new javax.swing.JLabel();
        events = new javax.swing.JLabel();
        more = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        // Amenity buttons
        JButton restroomButton = new JButton("Restroom");
        JButton elevatorButton = new JButton("Elevator");
        JButton stairsButton = new JButton("Stairs");
        JButton cafeteriaButton = new JButton("Cafeteria");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        updates.setText("Updates");
        updates.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                updatesAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        updates.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                updatesMouseClicked(evt);
            }
        });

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

        // Action listeners for amenity buttons
        restroomButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                restroomButtonActionPerformed(evt);
            }
        });

        elevatorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                elevatorButtonActionPerformed(evt);
            }
        });

        stairsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                stairsButtonActionPerformed(evt);
            }
        });

        cafeteriaButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                cafeteriaButtonActionPerformed(evt);
            }
        });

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(restroomButton)
                    .addComponent(elevatorButton)
                    .addComponent(stairsButton)
                    .addComponent(cafeteriaButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(restroomButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(elevatorButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stairsButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cafeteriaButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 117, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(75, 75, 75)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(updates)
                    .addComponent(amenities)
                    .addComponent(events)
                    .addComponent(more))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }

    private void updatesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "update.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        updates.setIcon(imageIcon);
        updates.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        updates.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void updatesMouseClicked(java.awt.event.MouseEvent evt) {
        updates jframe = new updates();
        jframe.show();
        dispose();
    }

    private void amenitiesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "amenities.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        amenities.setIcon(imageIcon);
        amenities.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        amenities.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void amenitiesMouseClicked(java.awt.event.MouseEvent evt) {
        amenities jframe = new amenities();
        jframe.show();
        dispose();
    }

    private void eventsAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "event.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        events.setIcon(imageIcon);
        events.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        events.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void eventsMouseClicked(java.awt.event.MouseEvent evt) {
        events jframe = new events();
        jframe.show();
        dispose();
    }

    private void moreAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "more.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        more.setIcon(imageIcon);
        more.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        more.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void moreMouseClicked(java.awt.event.MouseEvent evt) {
        more jframe = new more();
        jframe.show();
        dispose();
    }

    private void jLabel1AncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "direction.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        jLabel1.setIcon(imageIcon);
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {
        main jframe = new main();
        jframe.show();
        dispose();
    }

    private void restroomButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(null, "Taking you to the nearest restroom...");
    }

    private void elevatorButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(null, "Taking you to the nearest elevator...");
    }

    private void stairsButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(null, "Taking you to the nearest stairs...");
    }

    private void cafeteriaButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(null, "Taking you to the nearest cafeteria...");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(amenities.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new amenities().setVisible(true);
            }
        });
    }

    private javax.swing.JLabel amenities;
    private javax.swing.JLabel events;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel more;
    private javax.swing.JLabel updates;
}