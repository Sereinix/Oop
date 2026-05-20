/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package MainUi;
import MainUi.saveData;
import java.awt.*;
import javax.swing.*;
import java.io.*;

public class MainGui extends javax.swing.JFrame {
    
    public MainGui() {
        initComponents();
        
        File saveFile = new File("save.dat");
        load.setEnabled(saveFile.exists());
        
        Font customFont = null;
        Font customFont1 = null;
        try {
            customFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/Fonts/Highcrest.ttf")).deriveFont(64f);
            customFont1 = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/Fonts/Cinzel-Bold.ttf")).deriveFont(24f);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Font failed to load. Falling back to Serif.");
            customFont = new Font("Serif", Font.BOLD, 64); // Fallback font
            customFont1 = new Font("Serif", Font.BOLD, 24);
        }
        
        sTitle.setFont(customFont);
        sTitle.setForeground(new Color(20, 25, 20, 180)); 
        
        gTitle.setFont(customFont);
        gTitle.setForeground(new Color(254, 249, 215));   
        
        bPlay.setFont(customFont1);
        bCredits.setFont(customFont1);
        bQuit.setFont(customFont1);
        load.setFont(customFont1);

        addHoverEffect(load);
        addHoverEffect(bPlay);
        addHoverEffect(bCredits);
        addHoverEffect(bQuit);      
        
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void addHoverEffect(javax.swing.JButton button) {

    button.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            button.setForeground(new Color(255, 215, 0));
            button.setFont(button.getFont().deriveFont(28f));
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            button.setForeground(Color.WHITE);
            button.setFont(button.getFont().deriveFont(24f));
        }
    });
    }
    
    private void loadGame() {

        try {

            ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("save.dat")
                );

            saveData data = (saveData) in.readObject();

            in.close();

            BattleScreen battle =
                new BattleScreen(data.party);

            battle.setWave(data.currentWave);
            
            for (int i = 0; i < data.party.length; i++) {

                if (data.party[i] != null) {

                    battle.setPartyHP(i, data.party[i].hp);
                }
            }
            
            battle.setVisible(true);

            this.dispose();

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "No save file found."
            );
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        load = new javax.swing.JButton();
        sTitle = new javax.swing.JLabel();
        gTitle = new javax.swing.JLabel();
        bQuit = new javax.swing.JButton();
        bCredits = new javax.swing.JButton();
        bPlay = new javax.swing.JButton();
        mainbg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        load.setText("Load Game");
        load.setContentAreaFilled(false);
        load.setBorderPainted(false);
        load.setFocusable(false);
        load.setForeground(Color.WHITE);
        load.addActionListener(this::loadActionPerformed);
        getContentPane().add(load, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 360, -1, -1));

        sTitle.setText("Bisyo");
        getContentPane().add(sTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(83, 113, -1, -1));

        gTitle.setText("Bisyo");
        getContentPane().add(gTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, -1, -1));

        bQuit.setText("Quit");
        bQuit.setContentAreaFilled(false);
        bQuit.setFocusable(false);
        bQuit.setForeground(Color.WHITE);
        bQuit.setBorderPainted(false);
        bQuit.addActionListener(this::bQuitActionPerformed);
        getContentPane().add(bQuit, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 505, -1, -1));

        bCredits.setText("Credits");
        bCredits.setContentAreaFilled(false);
        bCredits.setFocusable(false);
        bCredits.setForeground(Color.WHITE);
        bCredits.setBorderPainted(false);
        bCredits.addActionListener(this::bCreditsActionPerformed);
        getContentPane().add(bCredits, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 455, -1, -1));

        bPlay.setText("Play");
        bPlay.setContentAreaFilled(false);
        bPlay.setBorderPainted(false);
        bPlay.setFocusable(false);
        bPlay.setForeground(Color.WHITE);
        bPlay.addActionListener(this::bPlayActionPerformed);
        getContentPane().add(bPlay, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 400, -1, -1));

        mainbg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/mainbg_1024x768.png"))); // NOI18N
        getContentPane().add(mainbg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bPlayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bPlayActionPerformed
        new CharacterSelect().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_bPlayActionPerformed

    private void bCreditsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bCreditsActionPerformed
        JOptionPane.showMessageDialog(this, "Credits screen not implemented yet.");
    }//GEN-LAST:event_bCreditsActionPerformed

    private void bQuitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bQuitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_bQuitActionPerformed

    private void loadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loadActionPerformed
        loadGame();
    }//GEN-LAST:event_loadActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new MainGui().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bCredits;
    private javax.swing.JButton bPlay;
    private javax.swing.JButton bQuit;
    private javax.swing.JLabel gTitle;
    private javax.swing.JButton load;
    private javax.swing.JLabel mainbg;
    private javax.swing.JLabel sTitle;
    // End of variables declaration//GEN-END:variables
}
