
import java.awt.Image;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
public class main extends javax.swing.JFrame {

    /**
     * Creates new form main
     */
    public main() {
        initComponents();
        block.setVisible(false);// removes block lable
        up.setVisible(false);// removes up lable
        down.setVisible(false);// removes down lable
    }
    public List<String> getrow(String roomcode){
        // gets the row of the roomcode
        
        String filePath = "roomcode.csv"; 
        List<String> lines = new ArrayList<>();
        String searchValue=roomcode;
        List<List<String>> filteredRecords = new ArrayList<>();


        List<String[]> dataList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                List<String> values = Arrays.asList(line.split(","));
                // Check if the first column matches searchValue
                if (!values.isEmpty() && values.get(0).equals(searchValue)) {
                    filteredRecords.add(values);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Printing out the filtered records to verify
        for (List<String> record : filteredRecords) {
            System.out.println(record);
            lines=record;
        }
        return lines;
    }
    public String getlevel(String roomcode){
        //gets how many floor levels the block has
        List<String> code = new ArrayList<>();        
        code=getrow(roomcode);
        String block = code.get(3);
        String levels=null;
        
        String filePath = "block.csv";
        List<String> lines = new ArrayList<>();
        String searchValue=block;
        List<List<String>> filteredRecords = new ArrayList<>();
        
        
         try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                List<String> values = Arrays.asList(line.split(","));
                // Check if the first column matches searchValue
                if (!values.isEmpty() && values.get(0).equals(searchValue)) {
                    filteredRecords.add(values);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Printing out the filtered records to verify
        for (List<String> record : filteredRecords) {
            System.out.println(record);
            levels=record.get(1);
        }
        
        return levels;
        
        
        
    }
    
    public List<String> getblock(String roomcode){
        // gets block image and location
        List<String> x = new ArrayList<>();
        List<String> block = new ArrayList<>();
        x=getrow(roomcode);
        String filePath = "block.csv";
        List<String> lines = new ArrayList<>();
        String searchValue=roomcode;
        List<List<String>> filteredRecords = new ArrayList<>();
        
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                List<String> values = Arrays.asList(line.split(","));
                // Check if the first column matches searchValue
                if (!values.isEmpty() && values.get(0).equals(searchValue)) {
                    filteredRecords.add(values);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Printing out the filtered records to verify
        for (List<String> record : filteredRecords) {
            System.out.println(record);
            block.add(record.get(2));// gets coordinates
            block.add(record.get(4));// gets coordinates
        }
        block.add(lines.get(3)+".png"); //gets image
        
        return block;
    }
    
    public List<String> getfloorplan(String roomcode){
        //gets image and location
        List<String> lines = new ArrayList<>();
        List<String> floorplan = new ArrayList<>();
        lines=getrow(roomcode);
        floorplan.add(lines.get(1));//gets coordinates
        floorplan.add(lines.get(2));// gets coordinates
        floorplan.add(lines.get(3)+lines.get(4)+".png");// gets image
        
        
        return floorplan;   
    }
            /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        more = new javax.swing.JLabel();
        roomcode = new javax.swing.JComboBox<>();
        updates = new javax.swing.JLabel();
        amenities = new javax.swing.JLabel();
        events = new javax.swing.JLabel();
        floorplan = new javax.swing.JLabel();
        block = new javax.swing.JLabel();
        up = new javax.swing.JLabel();
        down = new javax.swing.JLabel();
        display = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        roomcode.setEditable(true);
        roomcode.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                roomcodeAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        roomcode.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
                roomcodePopupMenuWillBecomeInvisible(evt);
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
            }
        });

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

        floorplan.setText("Floor Plan");
        floorplan.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                floorplanAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        floorplan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                floorplanMouseClicked(evt);
            }
        });

        block.setText("Block");
        block.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                blockAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        block.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                blockMouseClicked(evt);
            }
        });

        up.setText(" up");
        up.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                upAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        down.setText("down");
        down.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                downAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        display.setText("display image");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(91, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(roomcode, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 62, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(display, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(block)
                                .addGap(35, 35, 35))
                            .addComponent(floorplan, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(down, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(up, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(9, 9, 9)))))
                .addGap(20, 20, 20))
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
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(roomcode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(314, 314, 314)
                        .addComponent(up)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(down)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(floorplan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                        .addComponent(block))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(display, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(updates)
                    .addComponent(amenities)
                    .addComponent(events)
                    .addComponent(more))
                .addGap(29, 29, 29))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void moreAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_moreAncestorAdded
        // To display icon
        String imagesrc="more.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        more.setIcon(imageIcon);
        more.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        more.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }//GEN-LAST:event_moreAncestorAdded

    private void moreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_moreMouseClicked
        // To switch to more tab
        more jframe = new more();
        jframe.show(); // displays more tab
        dispose();//removes current tab
    }//GEN-LAST:event_moreMouseClicked

    private void roomcodeAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_roomcodeAncestorAdded
        // TODO add your handling code here:
        // autocomplete combo box
         AutoCompleteDecorator.decorate(roomcode);
        // implementation to populate combo box
        int targetColumnIndex = 0; // Specify the index of the column you want to print (0-based)

        try {
            Scanner sc = new Scanner(new File("roomcode.csv"));
            sc.useDelimiter(","); // sets the delimiter pattern
            // Skip the first line
            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] columns = line.split(",");

                // Check if the specified column index is within bounds
                if (targetColumnIndex >= 0 && targetColumnIndex < columns.length) {
                    roomcode.addItem(columns[targetColumnIndex]);// adds the column to the combo box

                } else {
                    System.out.println("Invalid column index specified.");
                    break; // Stop reading if an invalid index is provided
                }
            }

            sc.close(); // closes the scanner
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        
        //To remove the drop down icon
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

    }//GEN-LAST:event_roomcodeAncestorAdded

    private void updatesAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_updatesAncestorAdded
        // To display icon
        String imagesrc="update.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        updates.setIcon(imageIcon);
        updates.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        updates.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }//GEN-LAST:event_updatesAncestorAdded

    private void updatesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_updatesMouseClicked
        // To switch to updates tab
        updates jframe = new updates();
        jframe.show(); // displays updates tab
        dispose(); //removes current tab
    }//GEN-LAST:event_updatesMouseClicked

    private void amenitiesAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_amenitiesAncestorAdded
        // To display icon
        String imagesrc="amenities.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        amenities.setIcon(imageIcon);
        amenities.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        amenities.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }//GEN-LAST:event_amenitiesAncestorAdded

    private void amenitiesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_amenitiesMouseClicked
        // To switch to amenities tab
        amenities jframe = new amenities();
        jframe.show(); // displays amenities tab
        dispose(); //removes current tab
    }//GEN-LAST:event_amenitiesMouseClicked

    private void eventsAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_eventsAncestorAdded
        // To display icon
        String imagesrc="event.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        events.setIcon(imageIcon);
        events.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        events.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }//GEN-LAST:event_eventsAncestorAdded

    private void eventsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_eventsMouseClicked
        // To switch to events tab
        events jframe = new events();
        jframe.show(); // displays events tab
        dispose(); //removes current tab
    }//GEN-LAST:event_eventsMouseClicked

    private void floorplanAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_floorplanAncestorAdded
        // To display icon
        String imagesrc="floorplan.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        floorplan.setIcon(imageIcon);
        floorplan.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        floorplan.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        
    }//GEN-LAST:event_floorplanAncestorAdded

    private void floorplanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_floorplanMouseClicked
        // Displays Floor map
        floorplan.setVisible(false);// removes floor plan icon
        block.setVisible(true);// displays block image
        up.setVisible(true);// displays up lable
        down.setVisible(true);// displays down lable
    }//GEN-LAST:event_floorplanMouseClicked

    private void blockAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_blockAncestorAdded
        // To display icon
        String imagesrc="block.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        block.setIcon(imageIcon);
        block.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        block.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        
    }//GEN-LAST:event_blockAncestorAdded

    private void blockMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_blockMouseClicked
        // Displays Blcok map
        block.setVisible(false);//  removes block image
        floorplan.setVisible(true);// displays floor plan icon
        up.setVisible(false);// removes up lable
        down.setVisible(false);// removes down lable
        
        
    }//GEN-LAST:event_blockMouseClicked

    private void downAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_downAncestorAdded
        // To display icon
        String imagesrc="down.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        down.setIcon(imageIcon);
        down.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        down.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        
    }//GEN-LAST:event_downAncestorAdded

    private void upAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_upAncestorAdded
        // To display icon
        String imagesrc="up.png";
        ImageIcon imageIcon = new ImageIcon(imagesrc);
        Image image=imageIcon.getImage();
        up.setIcon(imageIcon);
        up.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        up.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
    }//GEN-LAST:event_upAncestorAdded

    private void roomcodePopupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_roomcodePopupMenuWillBecomeInvisible
        // TODO add your handling code here:
        String a= (String)roomcode.getSelectedItem();// value from combo box
        
        // displays floor plan
        
          
        
    }//GEN-LAST:event_roomcodePopupMenuWillBecomeInvisible

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel amenities;
    private javax.swing.JLabel block;
    private javax.swing.JLabel display;
    private javax.swing.JLabel down;
    private javax.swing.JLabel events;
    private javax.swing.JLabel floorplan;
    private javax.swing.JLabel more;
    private javax.swing.JComboBox<String> roomcode;
    private javax.swing.JLabel up;
    private javax.swing.JLabel updates;
    // End of variables declaration//GEN-END:variables
}
