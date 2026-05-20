/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package MainUi;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author andrie
 */
public class CharacterSelect extends javax.swing.JFrame {
    private int partyCount = 0;
    private partyMember[] selectedParty = new partyMember[3];
    private JButton[] allClicks;
    private JPanel magePanel;
    private JPanel warriorPanel;
    private JPanel healerPanel;
    private JPanel archerPanel;
    private JPanel tankPanel;
    
    public CharacterSelect() {
        initComponents();
        
        allClicks = new JButton[]{
            warriorClick,
            healerClick,
            mageClick,
            tankClick,
            archerClick
        };
        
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
        
        clearParty.setFont(customFont1);
        startBtn.setFont(customFont1);
        slot1.setFont(customFont1);
        slot2.setFont(customFont1);
        slot3.setFont(customFont1);
        
        warriorPanel = statPanel("WARRIOR", 80, 90, 70, customFont1, allClicks);
        getContentPane().add(
            warriorPanel,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 270, 220, 280)
        );
        
        healerPanel = statPanel("HEALER", 100, 40, 60, customFont1, allClicks);
        getContentPane().add(
            healerPanel,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(115, 190, 220, 280)
        );
        
        magePanel = statPanel("MAGE", 60, 95, 40, customFont1, allClicks);
        getContentPane().add(
            magePanel,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 330, 220, 280)
        );
        
        tankPanel = statPanel("TANK", 100, 60, 95, customFont1, allClicks);
        getContentPane().add(
            tankPanel,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 250, 220, 280)
        );
        
        archerPanel = statPanel("ARCHER", 70, 85, 55, customFont1, allClicks);
        getContentPane().add(
            archerPanel,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 250, 220, 280)
        );
        
        ImageIcon wTIdle = new ImageIcon(getClass().getResource("/Images/warrior idle.png"));
        Image wIdle = wTIdle.getImage().getScaledInstance(450, 350, Image.SCALE_SMOOTH);
        
        ImageIcon hTIdle = new ImageIcon(getClass().getResource("/Images/healer idle.png"));
        Image hIdle = hTIdle.getImage().getScaledInstance(280, 300, Image.SCALE_SMOOTH);
        
        ImageIcon aTIdle = new ImageIcon(getClass().getResource("/Images/archer idle.png"));
        Image aIdle = aTIdle.getImage().getScaledInstance(150, 300, Image.SCALE_SMOOTH);
        
        ImageIcon tTIdle = new ImageIcon(getClass().getResource("/Images/tank idle.png"));
        Image tIdle = tTIdle.getImage().getScaledInstance(450, 300, Image.SCALE_SMOOTH);
        
        ImageIcon mTIdle = new ImageIcon(getClass().getResource("/Images/mage idle.png"));
        Image mIdle = mTIdle.getImage().getScaledInstance(280, 350, Image.SCALE_SMOOTH);
        
        JLabel warriorImg = new JLabel(new ImageIcon(wIdle));
        getContentPane().add(
            warriorImg,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(-15, 270, 450, 350)
        );

        JLabel mageImg = new JLabel(new ImageIcon(mIdle));
        getContentPane().add(
            mageImg,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 370, 280, 350)
        );

        JLabel tankImg = new JLabel(new ImageIcon(tIdle));
        getContentPane().add(
            tankImg,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 295, 450, 300)
        );

        JLabel healerImg = new JLabel(new ImageIcon(hIdle));
        getContentPane().add(
            healerImg,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 225, 280, 300)
        );

        JLabel archerImg = new JLabel(new ImageIcon(aIdle));
        getContentPane().add(
            archerImg,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 260, 150, 300)
        );
        
        getContentPane().setComponentZOrder(selectionbg, getContentPane().getComponentCount() - 1);
        repaint();
        
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    private JPanel statPanel(String name, int hp, int atk, int def, Font font, JButton[] clickButtons) {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(0, 0, 0, 150));
        panel.setVisible(false);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setForeground(new Color(255, 215, 0));
        nameLabel.setFont(font);
        nameLabel.setBounds(10, 10, 180, 30);
        panel.add(nameLabel);

        JProgressBar hpBar = new JProgressBar(0, 100);
        hpBar.setValue(hp);
        hpBar.setStringPainted(true);
        hpBar.setString("HP: " + hp);
        hpBar.setForeground(new Color(50, 205, 50));
        hpBar.setBackground(new Color(50, 50, 50));
        hpBar.setUI(new javax.swing.plaf.basic.BasicProgressBarUI());
        hpBar.setBounds(10, 60, 200, 20);
        panel.add(hpBar);

        JLabel atkLabel = new JLabel("ATK: " + atk);
        atkLabel.setForeground(Color.WHITE);
        atkLabel.setFont(font);
        atkLabel.setBounds(10, 100, 200, 25);
        panel.add(atkLabel);

        JLabel defLabel = new JLabel("DEF: " + def);
        defLabel.setForeground(Color.WHITE);
        defLabel.setFont(font);
        defLabel.setBounds(10, 135, 200, 25);
        panel.add(defLabel);

        JButton recruitBtn = new JButton("Recruit");
        recruitBtn.setFont(font);
        recruitBtn.setForeground(Color.WHITE);
        recruitBtn.setBackground(new Color(80, 50, 20));
        recruitBtn.setBorderPainted(false);
        recruitBtn.setBounds(10, 200, 200, 35);
        recruitBtn.addActionListener(e -> {
            recruitCharacter(name);
            panel.setVisible(false);
            for (JButton btn : clickButtons) btn.setEnabled(true);
        });
        panel.add(recruitBtn);

        JButton closeBtn = new JButton("X");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 12));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBackground(new Color(150, 30, 30));
        closeBtn.setBorderPainted(false);
        closeBtn.setOpaque(true);
        closeBtn.setFocusable(false);
        closeBtn.setBounds(185, 5, 30, 25);
        closeBtn.addActionListener(e -> {
            panel.setVisible(false);
            for (JButton btn : clickButtons) btn.setEnabled(true);
        });
        panel.add(closeBtn);

        return panel;
    }
    
    private void recruitCharacter(String name) {
        if (partyCount >= 3) {
            JOptionPane.showMessageDialog(this, "Party is full!");
            return;
        }

        int hp = 0, atk = 0, def = 0;
        switch (name) {
            case "WARRIOR": hp = 80;  atk = 90; def = 70; break;
            case "HEALER":  hp = 100; atk = 40; def = 60; break;
            case "MAGE":    hp = 60;  atk = 95; def = 40; break;
            case "TANK":    hp = 100; atk = 60; def = 95; break;
            case "ARCHER":  hp = 70;  atk = 85; def = 55; break;
        }

        selectedParty[partyCount] = new partyMember(name, hp, atk, def);
        partyCount++;

        switch (partyCount) {
            case 1: slot1.setText("Slot 1: " + name); break;
            case 2: slot2.setText("Slot 2: " + name); break;
            case 3: slot3.setText("Slot 3: " + name); startBtn.setEnabled(true); break;
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        clearParty = new javax.swing.JButton();
        startBtn = new javax.swing.JButton();
        slot1 = new javax.swing.JLabel();
        slot2 = new javax.swing.JLabel();
        slot3 = new javax.swing.JLabel();
        mageClick = new javax.swing.JButton();
        tankClick = new javax.swing.JButton();
        archerClick = new javax.swing.JButton();
        healerClick = new javax.swing.JButton();
        warriorClick = new javax.swing.JButton();
        selectionbg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        clearParty.setText("Clear");
        clearParty.setForeground(Color.WHITE);
        clearParty.setBackground(new Color(150, 30, 30));
        clearParty.setFocusable(false);
        clearParty.setBorderPainted(false);
        clearParty.addActionListener(this::clearPartyActionPerformed);
        getContentPane().add(clearParty, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 10, -1, -1));

        startBtn.setText("Begin Adventure");
        startBtn.setForeground(Color.WHITE);
        startBtn.setBackground(new Color(80, 50, 20));
        startBtn.setBorderPainted(false);
        startBtn.setFocusable(false);
        startBtn.setEnabled(false);
        startBtn.addActionListener(this::startBtnActionPerformed);
        getContentPane().add(startBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 650, -1, -1));

        slot1.setForeground(Color.WHITE);
        slot1.setText("Slot 1:");
        slot1.setPreferredSize(new java.awt.Dimension(300, 30));
        getContentPane().add(slot1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        slot2.setForeground(Color.WHITE);
        slot2.setText("Slot 2:");
        slot2.setPreferredSize(new java.awt.Dimension(300, 30));
        getContentPane().add(slot2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, -1, -1));

        slot3.setForeground(Color.WHITE);
        slot3.setText("Slot 3:");
        slot3.setPreferredSize(new java.awt.Dimension(300, 30));
        getContentPane().add(slot3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

        mageClick.addActionListener(this::mageClickActionPerformed);
        mageClick.setContentAreaFilled(false);
        mageClick.setBorderPainted(false);
        getContentPane().add(mageClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 460, 80, 150));

        tankClick.addActionListener(this::tankClickActionPerformed);
        tankClick.setContentAreaFilled(false);
        tankClick.setBorderPainted(false);
        getContentPane().add(tankClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 360, 90, 150));

        archerClick.addActionListener(this::archerClickActionPerformed);
        archerClick.setContentAreaFilled(false);
        archerClick.setBorderPainted(false);
        getContentPane().add(archerClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(552, 330, 70, 120));

        healerClick.addActionListener(this::healerClickActionPerformed);
        healerClick.setContentAreaFilled(false);
        healerClick.setBorderPainted(false);
        getContentPane().add(healerClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 310, 80, 130));

        warriorClick.addActionListener(this::warriorClickActionPerformed);
        warriorClick.setContentAreaFilled(false);
        warriorClick.setBorderPainted(false);
        getContentPane().add(warriorClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 350, 80, 140));

        selectionbg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/selectionbg.png"))); // NOI18N
        getContentPane().add(selectionbg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1050, 800));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mageClickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mageClickActionPerformed
        magePanel.setVisible(true);
        for (JButton btn : allClicks) btn.setEnabled(false);
    }//GEN-LAST:event_mageClickActionPerformed

    private void warriorClickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warriorClickActionPerformed
        warriorPanel.setVisible(true);
        for (JButton btn : allClicks) btn.setEnabled(false);
    }//GEN-LAST:event_warriorClickActionPerformed

    private void healerClickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_healerClickActionPerformed
        healerPanel.setVisible(true);
        for (JButton btn : allClicks) btn.setEnabled(false);
    }//GEN-LAST:event_healerClickActionPerformed

    private void archerClickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_archerClickActionPerformed
        archerPanel.setVisible(true);
        for (JButton btn : allClicks) btn.setEnabled(false);
    }//GEN-LAST:event_archerClickActionPerformed

    private void tankClickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tankClickActionPerformed
        tankPanel.setVisible(true);
            for (JButton btn : allClicks) btn.setEnabled(false);
    }//GEN-LAST:event_tankClickActionPerformed

    private void startBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_startBtnActionPerformed
        BattleScreen battle = new BattleScreen(selectedParty);
        battle.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_startBtnActionPerformed

    private void clearPartyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearPartyActionPerformed
        partyCount = 0;
        startBtn.setEnabled(false);
        slot1.setText("Slot 1: Empty");
        slot2.setText("Slot 2: Empty");
        slot3.setText("Slot 3: Empty");
    }//GEN-LAST:event_clearPartyActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new CharacterSelect().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton archerClick;
    private javax.swing.JButton clearParty;
    private javax.swing.JButton healerClick;
    private javax.swing.JButton mageClick;
    private javax.swing.JLabel selectionbg;
    private javax.swing.JLabel slot1;
    private javax.swing.JLabel slot2;
    private javax.swing.JLabel slot3;
    private javax.swing.JButton startBtn;
    private javax.swing.JButton tankClick;
    private javax.swing.JButton warriorClick;
    // End of variables declaration//GEN-END:variables
}
