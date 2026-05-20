/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package MainUi;
import MainUi.partyMember;
import MainUi.saveData;
import java.io.*;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author andrie
 */
public class BattleScreen extends javax.swing.JFrame {
    private partyMember[]  party;
    private JProgressBar[] partyHPBars;
    private JProgressBar[] enemyHPBars;
    private JLabel[] partyNameLabels;
    private JLabel[] enemyNameLabels;
    private JLabel[] partySprites;
    private JLabel[] enemySprites;
    private JPanel itemPanel;
    private JPanel shopPanel;
    private int currentWave = 1;
       
    public BattleScreen(partyMember[] selectedParty) {
        initComponents();
        this.party = selectedParty;
        
        Font customFont = null;
        Font customFont1 = null;
        try {
            customFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/Fonts/Highcrest.ttf")).deriveFont(64f);
            customFont1 = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/Fonts/Cinzel-Bold.ttf")).deriveFont(24f);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Font failed to load. Falling back to Serif.");
            customFont = new Font("Serif", Font.BOLD, 64); 
            customFont1 = new Font("Serif", Font.BOLD, 24);
        }
        
        turn.setFont(customFont1);
        
        styleButton(attack, new Color(120, 40, 40), customFont1);
        styleButton(skill,  new Color(40, 60, 120),  customFont1);
        styleButton(item,   new Color(40, 80, 40), customFont1);
        styleButton(flee,   new Color(80, 80, 80),  customFont1);
        styleButton(Menu,   new Color(60, 60, 60),  customFont1);
        
        partyHPBars     = new JProgressBar[3];
        partyNameLabels = new JLabel[3];
 
        int partyBarX    = 10;
        int[] partyBarY  = {120, 220, 320};
 
        for (int i = 0; i < 3; i++) {
            String memberName = (party[i] != null) ? party[i].name : "Empty";
 
            partyNameLabels[i] = new JLabel(memberName);
            partyNameLabels[i].setForeground(new Color(255, 215, 0));
            partyNameLabels[i].setFont(new Font("Serif", Font.BOLD, 14));
            getContentPane().add( partyNameLabels[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(partyBarX, partyBarY[i] - 20, 180, 18));
 
            partyHPBars[i] = new JProgressBar(0, 100);
            if (party[i] != null) {
                int percent = (int)((party[i].hp / (double) party[i].maxHp) * 100);

                partyHPBars[i].setValue(percent);
                partyHPBars[i].setString(party[i].hp + " / " + party[i].maxHp);
            }
            else {
                partyHPBars[i].setValue(0);
                partyHPBars[i].setString("Empty");
            }
            partyHPBars[i].setStringPainted(true);
            partyHPBars[i].setString( (party[i] != null) ? party[i].hp + " / " + party[i].maxHp : "0 / 0");
            partyHPBars[i].setForeground(new Color(50, 200, 80));
            partyHPBars[i].setBackground(new Color(30, 30, 30, 180));
            partyHPBars[i].setBorderPainted(false);
            getContentPane().add(partyHPBars[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(partyBarX, partyBarY[i], 180, 16));
        }
        
        partySprites = new JLabel[3];
        int[] partySpriteX = {210, 240, 210};
        int[] partySpriteY = {360, 430, 500};
        int[] partySpriteW = {80,  80,  80};
        int[] partySpriteH = {120, 120, 120};
 
        for (int i = 0; i < 3; i++) {
            partySprites[i] = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                        RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(60, 80, 200, 180));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                }
            };
            partySprites[i].setOpaque(false);
            getContentPane().add(partySprites[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(partySpriteX[i], partySpriteY[i], partySpriteW[i], partySpriteH[i]));
        }
        
        String[] enemyNames = {"Enemy 1", "Enemy 2", "Boss"};
        enemyHPBars     = new JProgressBar[3];
        enemyNameLabels = new JLabel[3];
 
        int enemyBarX   = 840;
        int[] enemyBarY = {120, 220, 320};
 
        for (int i = 0; i < 3; i++) {
            enemyNameLabels[i] = new JLabel(enemyNames[i]);
            enemyNameLabels[i].setForeground(new Color(255, 80, 80));
            enemyNameLabels[i].setFont(new Font("Serif", Font.BOLD, 14));
            getContentPane().add( enemyNameLabels[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(enemyBarX, enemyBarY[i] - 20, 180, 18));
 
            enemyHPBars[i] = new JProgressBar(0, 100);
            enemyHPBars[i].setValue(100);
            enemyHPBars[i].setStringPainted(false);
            enemyHPBars[i].setForeground(new Color(200, 50, 50));
            enemyHPBars[i].setBackground(new Color(30, 30, 30, 180));
            enemyHPBars[i].setBorderPainted(false);
            getContentPane().add(enemyHPBars[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(enemyBarX, enemyBarY[i], 180, 16));

        }
        
        enemySprites = new JLabel[3];
        int[]   enemySpriteX = {570, 660, 750};
        int[]   enemySpriteY = {390, 420, 300};
        int[]   enemySpriteW = {70, 70, 90};
        int[]   enemySpriteH = {110, 110, 180};
        Color[] enemyColors  = {
            new Color(120, 20, 20, 180),
            new Color(120, 20, 20, 180),
            new Color(220, 30, 30, 200)
        };
 
        for (int i = 0; i < 3; i++) {
            final Color c = enemyColors[i];
            enemySprites[i] = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                        RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(c);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                }
            };
            enemySprites[i].setOpaque(false);
            getContentPane().add(enemySprites[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(enemySpriteX[i], enemySpriteY[i], enemySpriteW[i], enemySpriteH[i]));

        }
        
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setResizable(false);
        createInventoryPanel();
        createShopPanel();
        
        
        getContentPane().setComponentZOrder(battlebg, getContentPane().getComponentCount() - 1);
        repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        uiPanel = new javax.swing.JPanel();
        attack = new javax.swing.JButton();
        item = new javax.swing.JButton();
        skill = new javax.swing.JButton();
        flee = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        turn = new javax.swing.JLabel();
        Menu = new javax.swing.JButton();
        battlebg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        attack.setText("Attack");
        attack.setPreferredSize(new java.awt.Dimension(150, 45));
        attack.addActionListener(this::attackActionPerformed);

        item.setText("Item");
        item.setPreferredSize(new java.awt.Dimension(150, 45));
        item.addActionListener(this::itemActionPerformed);

        skill.setText("Skill");
        skill.setPreferredSize(new java.awt.Dimension(150, 45));
        skill.addActionListener(this::skillActionPerformed);

        flee.setText("Flee");
        flee.setPreferredSize(new java.awt.Dimension(150, 45));
        flee.addActionListener(this::fleeActionPerformed);

        jTextArea1.setColumns(20);
        jTextArea1.setEditable(false);
        jTextArea1.setFocusable(false);
        jTextArea1.setLineWrap(true);
        jTextArea1.setWrapStyleWord(true);
        jTextArea1.setBackground(new Color(15, 15, 15));
        jTextArea1.setForeground(Color.WHITE);
        jTextArea1.setFont(new Font("Serif", Font.PLAIN, 13));
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        uiPanel.setBackground(new Color(0, 0, 0, 180));

        javax.swing.GroupLayout uiPanelLayout = new javax.swing.GroupLayout(uiPanel);
        uiPanel.setLayout(uiPanelLayout);
        uiPanelLayout.setHorizontalGroup(
            uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(uiPanelLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(item, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(attack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(skill, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(flee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(35, Short.MAX_VALUE))
        );
        uiPanelLayout.setVerticalGroup(
            uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(uiPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(uiPanelLayout.createSequentialGroup()
                        .addGroup(uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(skill, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(attack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(uiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(flee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(item, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        getContentPane().add(uiPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 590, 1024, 160));

        turn.setText("Turn");
        turn.setPreferredSize(new java.awt.Dimension(400, 25));
        turn.setForeground(Color.WHITE);
        getContentPane().add(turn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 25, 90, 60));

        Menu.setText("Menu");
        Menu.addActionListener(this::MenuActionPerformed);
        getContentPane().add(Menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 20, -1, -1));

        battlebg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/battlebg.png"))); // NOI18N
        getContentPane().add(battlebg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemActionPerformed
        itemPanel.setVisible(true);
    }//GEN-LAST:event_itemActionPerformed

    private void attackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_attackActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_attackActionPerformed

    private void skillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_skillActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_skillActionPerformed

    private void fleeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fleeActionPerformed
        saveGame();
        new MainGui().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_fleeActionPerformed

    private void MenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuActionPerformed
        new MainGui().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_MenuActionPerformed

    private void saveGame() {

        try {

            saveData data = new saveData(party, currentWave);

            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("save.dat")
                );

            out.writeObject(data);

            out.close();

            logMessage("Game Saved!");

        } catch (Exception e) {

            e.printStackTrace();

            logMessage("Failed to save game.");
        }
    }
    
    private void styleButton(JButton btn, Color bgColor, Font font) {

        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(font);
        btn.setFocusable(false);

        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g;

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 15, 15);

                super.paint(g, c);
            }
        });

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setForeground(new Color(255, 215, 0));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }
        });
    }
    
    private void updateTurnHighlight(int activeIndex) {
        for (int i = 0; i < partyNameLabels.length; i++) {
            if (i == activeIndex) {
                partyNameLabels[i].setForeground(new Color(255, 255, 0));
                partyNameLabels[i].setFont(new Font("Serif", Font.BOLD, 16));
                turn.setText("Your Turn: " + party[i].name);
            } else {
                partyNameLabels[i].setForeground(new Color(200, 200, 200));
                partyNameLabels[i].setFont(new Font("Serif", Font.PLAIN, 13));
            }
        }
    }
    
    public void setPartyHP(int index, int currentHP) {
        int percent = (int)((currentHP / (double) party[index].maxHp) * 100);
        partyHPBars[index].setValue(percent);
        partyHPBars[index].setString(currentHP + " / " + party[index].maxHp);
        if      (percent > 50) partyHPBars[index].setForeground(new Color(50, 200, 80));
        else if (percent > 25) partyHPBars[index].setForeground(new Color(220, 180, 0));
        else                   partyHPBars[index].setForeground(new Color(220, 50, 50));
        party[index].hp = currentHP;
    }
    
    public void setEnemyHP(int index, int currentHP, int maxHP) {
        int percent = (int)((currentHP / (double) maxHP) * 100);
        enemyHPBars[index].setValue(percent);
    }
    
    public void setWave(int wave) {
        this.currentWave = wave;
    }
    
    private void checkWaveClear() {

        boolean allDead = true;

        for (JProgressBar hp : enemyHPBars) {

            if (hp.getValue() > 0) {
                allDead = false;
                break;
            }
        }

        if (allDead) {
            logMessage("Wave Cleared!");
            shopPanel.setVisible(true);
        }
    }
    
    private void startNextWave() {

        logMessage("Wave " + currentWave + " started!");

        for (int i = 0; i < enemyHPBars.length; i++) {
            enemyHPBars[i].setValue(100);
            setEnemySpriteVisible(i, true);
        }
    }
    
    private void createInventoryPanel() {

        itemPanel = new JPanel();
        itemPanel.setLayout(null);
        itemPanel.setBackground(new Color(30,20,10,210));
        itemPanel.setVisible(false);

        JLabel title = new JLabel("Inventory");
        title.setBounds(250, 10, 200, 40);

        itemPanel.add(title);
        
        int slotSize = 100;
        int startX = 80;
        int startY = 70;
        int gap = 20;

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                JPanel slot = new JPanel();

                slot.setBackground(new Color(60,40,20,200));

                slot.setBorder(
                    BorderFactory.createLineBorder(
                        new Color(255,215,0,150),
                        2
                    )
                );

                slot.setBounds(
                    startX + col * (slotSize + gap),
                    startY + row * (slotSize + gap),
                    slotSize,
                    slotSize
                );

                itemPanel.add(slot);
            }
        }
        
        JButton closeBtn = new JButton("X");
        closeBtn.setBounds(570, 10, 40, 40);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBackground(new Color(120, 30, 30));
        closeBtn.setFont(new Font("Arial", Font.BOLD, 18));
        
        closeBtn.addActionListener(e -> {
            itemPanel.setVisible(false);
        });

        itemPanel.add(closeBtn);
        
        getContentPane().add(itemPanel,new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, 624, 500));
        getContentPane().setComponentZOrder(itemPanel, 0);
        itemPanel.repaint();
        itemPanel.revalidate();
    }
    
    public class Item {

        String name;
        int healAmount;
        int price;

        public Item(String name, int healAmount, int price) {
            this.name = name;
            this.healAmount = healAmount;
            this.price = price;
        }
    }
    
    private void createShopPanel() {
        shopPanel = new JPanel();
        shopPanel.setLayout(null);
        
        shopPanel.setBounds(150, 70, 700, 550);

        shopPanel.setBackground(new Color(20,20,20,230));

        shopPanel.setVisible(false);

        JLabel title = new JLabel("SHOP");
        title.setBounds(300, 20, 200, 40);

        shopPanel.add(title);

        JButton potion = new JButton("Potion - 50G");
        potion.setBounds(50, 100, 200, 40);

        shopPanel.add(potion);

        JButton continueBtn = new JButton("Next Wave");
        continueBtn.setBounds(250, 470, 200, 40);

        continueBtn.addActionListener(e -> {

            shopPanel.setVisible(false);

            currentWave++;

            startNextWave();
        });

        shopPanel.add(continueBtn);
   
        getContentPane().add(shopPanel,new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 700, 550));
        getContentPane().setComponentZOrder(shopPanel, 0);
        shopPanel.repaint();
        shopPanel.revalidate();
    }
    
    public void logMessage(String message) {
        jTextArea1.append(message + "\n");
        jTextArea1.setCaretPosition(jTextArea1.getDocument().getLength());
    }
    
    public void setPartySpriteVisible(int index, boolean visible) {
        partySprites[index].setVisible(visible);
        partyHPBars[index].setVisible(visible);
        partyNameLabels[index].setVisible(visible);
    }
 
    public void setEnemySpriteVisible(int index, boolean visible) {
        enemySprites[index].setVisible(visible);
        enemyHPBars[index].setVisible(visible);
        enemyNameLabels[index].setVisible(visible);
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Menu;
    private javax.swing.JButton attack;
    private javax.swing.JLabel battlebg;
    private javax.swing.JButton flee;
    private javax.swing.JButton item;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JButton skill;
    private javax.swing.JLabel turn;
    private javax.swing.JPanel uiPanel;
    // End of variables declaration//GEN-END:variables
}
