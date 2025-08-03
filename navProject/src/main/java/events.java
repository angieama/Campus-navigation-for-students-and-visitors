import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class events extends javax.swing.JFrame {

    public events() {
        initComponents();

        // Create an instance of EventsPanel
        EventsPanel eventsPanel = new EventsPanel();

        // Add the EventsPanel to the JFrame's content pane
        getContentPane().add(eventsPanel, java.awt.BorderLayout.CENTER);

        // Set the frame size to match the other tabs
        setSize(800, 600); // Adjust the size as needed
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        updates = new javax.swing.JLabel();
        amenities = new javax.swing.JLabel();
        events = new javax.swing.JLabel();
        more = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(events)
                .addGap(18, 18, 18)
                .addComponent(amenities)
                .addGap(18, 18, 18)
                .addComponent(updates)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(more)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(32, 32, 32))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(updates)
                    .addComponent(amenities)
                    .addComponent(events)
                    .addComponent(more))
                .addContainerGap())
        );

        pack();
    }

    // Method to set the icon for the updates label
    private void updatesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "update.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        updates.setIcon(imageIcon);
        updates.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        updates.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    // Method to handle the mouse click event on the updates label
    private void updatesMouseClicked(java.awt.event.MouseEvent evt) {
        updates jframe = new updates();
        jframe.show();
        dispose();
    }

    // Method to set the icon for the amenities label
    private void amenitiesAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "amenities.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        amenities.setIcon(imageIcon);
        amenities.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        amenities.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    // Method to handle the mouse click event on the amenities label
    private void amenitiesMouseClicked(java.awt.event.MouseEvent evt) {
        amenities jframe = new amenities();
        jframe.show();
        dispose();
    }

    // Method to set the icon for the events label
    private void eventsAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "event.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        events.setIcon(imageIcon);
        events.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        events.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    // Method to handle the mouse click event on the events label
    private void eventsMouseClicked(java.awt.event.MouseEvent evt) {
        events jframe = new events();
        jframe.show();
        dispose();
    }

    // Method to set the icon for the more label
    private void moreAncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "more.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        more.setIcon(imageIcon);
        more.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        more.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    // Method to handle the mouse click event on the more label
    private void moreMouseClicked(java.awt.event.MouseEvent evt) {
        more jframe = new more();
        jframe.show();
        dispose();
    }

    // Method to handle the mouse click event on the navigation label
    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {
        main jframe = new main();
        jframe.show();
        dispose();
    }

    // Method to set the icon for the navigation label
    private void jLabel1AncestorAdded(javax.swing.event.AncestorEvent evt) {
        String imagesrc = "direction.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image = imageIcon.getImage();
        jLabel1.setIcon(imageIcon);
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(events.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(events.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(events.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(events.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new events().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel amenities;
    private javax.swing.JLabel events;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel more;
    private javax.swing.JLabel updates;
    // End of variables declaration//GEN-END:variables
}

class EventsPanel extends JPanel {

    private JTable table;

    public EventsPanel() {
        initComponents();
    }

    private void initComponents() {
        // Read the CSV file and populate the JTable
        List<String[]> data = readCSVFile("event.csv");
        String[] columnNames = data.get(0);
        DefaultTableModel model = new DefaultTableModel(data.subList(1, data.size()).toArray(new Object[][] {}), columnNames);
        table = new JTable(model);

        // Set the table cell renderer to center-align the text
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);

        // Set the row height for better readability
        table.setRowHeight(30);

        // Set the column widths based on the number of columns
        int numColumns = table.getColumnCount();
        for (int i = 0; i < numColumns; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(100);
        }

        // Add alternating row colors for better readability
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : Color.LIGHT_GRAY);
                }
                return c;
            }
        });

        // Add padding to the table
        table.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add the JTable to a JScrollPane and then to the JPanel
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel eventPanel = new JPanel(new BorderLayout());
        eventPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        eventPanel.add(scrollPane, BorderLayout.CENTER);

        add(eventPanel, BorderLayout.CENTER);
    }

    private List<String[]> readCSVFile(String fileName) {
        List<String[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                data.add(values);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }
}