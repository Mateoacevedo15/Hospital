
package com.mycompany.hospital;

import java.awt.Color;
import javax.swing.JOptionPane;

/**
 * @author Mateo Acevedo & Felipe Fernandez
 */
public class Hospital_form extends javax.swing.JFrame {
    
    int xMouse, yMouse;
    
    public Hospital_form() {
        initComponents();
        this.setLocationRelativeTo(null);
    }
    

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        hospitalbg = new javax.swing.JLabel();
        nombrecorp = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        signin = new javax.swing.JLabel();
        user1 = new javax.swing.JLabel();
        usertxt1 = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        password = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        rol = new javax.swing.JLabel();
        comborol = new javax.swing.JComboBox<>();
        passwordtxt = new javax.swing.JPasswordField();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        header = new javax.swing.JPanel();
        exitbtton = new javax.swing.JPanel();
        exittxt = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setUndecorated(true);
        setResizable(false);

        background.setBackground(new java.awt.Color(255, 255, 255));
        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        hospitalbg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/hospital1.png"))); // NOI18N
        background.add(hospitalbg, new org.netbeans.lib.awtextra.AbsoluteConstraints(411, 30, 220, 410));

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 40, 250, 30));

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Imagen8.png"))); // NOI18N
        background.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 70, 60));

        signin.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        signin.setForeground(new java.awt.Color(0, 0, 0));
        signin.setText("INICIAR SESION ");
        background.add(signin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 160, 40));

        user1.setFont(new java.awt.Font("Roboto Light", 1, 18)); // NOI18N
        user1.setForeground(new java.awt.Color(0, 0, 0));
        user1.setText("Usuario");
        background.add(user1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, -1, -1));

        usertxt1.setBackground(new java.awt.Color(255, 255, 255));
        usertxt1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        usertxt1.setForeground(new java.awt.Color(204, 204, 204));
        usertxt1.setText("Ingrese su nombre de usuario");
        usertxt1.setBorder(null);
        usertxt1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                usertxt1MousePressed(evt);
            }
        });
        usertxt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usertxt1ActionPerformed(evt);
            }
        });
        background.add(usertxt1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 180, 30));
        background.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 180, 10));

        password.setFont(new java.awt.Font("Roboto Light", 1, 18)); // NOI18N
        password.setForeground(new java.awt.Color(0, 0, 0));
        password.setText("Contraseña");
        background.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, -1, -1));
        background.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 180, 10));

        rol.setBackground(new java.awt.Color(255, 255, 255));
        rol.setFont(new java.awt.Font("Roboto Light", 1, 18)); // NOI18N
        rol.setForeground(new java.awt.Color(0, 0, 0));
        rol.setText("Rol");
        background.add(rol, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 190, 40, 20));

        comborol.setBackground(new java.awt.Color(255, 255, 255));
        comborol.setEditable(true);
        comborol.setFont(new java.awt.Font("Roboto Light", 1, 12)); // NOI18N
        comborol.setForeground(new java.awt.Color(0, 0, 0));
        comborol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Doctor", "Médico especialista", "Enfermera", "Nutricionista", "Administrador", "Laboratorista" }));
        comborol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comborolActionPerformed(evt);
            }
        });
        background.add(comborol, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 230, -1, -1));

        passwordtxt.setBackground(new java.awt.Color(255, 255, 255));
        passwordtxt.setForeground(new java.awt.Color(204, 204, 204));
        passwordtxt.setText("********");
        passwordtxt.setBorder(null);
        passwordtxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                passwordtxtMousePressed(evt);
            }
        });
        background.add(passwordtxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 170, -1));

        panelsignin.setBackground(new java.awt.Color(77, 130, 164));

        labelsignin.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        labelsignin.setForeground(new java.awt.Color(255, 255, 255));
        labelsignin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelsignin.setText("Ingresar");
        labelsignin.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        labelsignin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                labelsigninMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                labelsigninMouseExited(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                labelsigninMouseEntered(evt);
            }
        });

        javax.swing.GroupLayout panelsigninLayout = new javax.swing.GroupLayout(panelsignin);
        panelsignin.setLayout(panelsigninLayout);
        panelsigninLayout.setHorizontalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsigninLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(labelsignin, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelsigninLayout.setVerticalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsigninLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(labelsignin, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 360, 120, 50));

        header.setBackground(new java.awt.Color(204, 255, 255));
        header.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                headerMouseDragged(evt);
            }
        });
        header.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                headerMousePressed(evt);
            }
        });

        exitbtton.setBackground(new java.awt.Color(204, 255, 255));

        exittxt.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        exittxt.setForeground(new java.awt.Color(0, 0, 0));
        exittxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        exittxt.setText("X");
        exittxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exittxtMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exittxtMouseExited(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exittxtMouseEntered(evt);
            }
        });

        javax.swing.GroupLayout exitbttonLayout = new javax.swing.GroupLayout(exitbtton);
        exitbtton.setLayout(exitbttonLayout);
        exitbttonLayout.setHorizontalGroup(
            exitbttonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, exitbttonLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(exittxt, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        exitbttonLayout.setVerticalGroup(
            exitbttonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(exittxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout headerLayout = new javax.swing.GroupLayout(header);
        header.setLayout(headerLayout);
        headerLayout.setHorizontalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerLayout.createSequentialGroup()
                .addGap(0, 598, Short.MAX_VALUE)
                .addComponent(exitbtton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(exitbtton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        background.add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 630, 30));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 260, 220, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void usertxt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usertxt1ActionPerformed
        
    }//GEN-LAST:event_usertxt1ActionPerformed

    private void headerMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerMousePressed
      try{
        
       xMouse = evt.getX();
       yMouse = evt.getY();
      }catch(Exception error){
        JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");   
      }
    }//GEN-LAST:event_headerMousePressed

    private void headerMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerMouseDragged
       try{
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - xMouse, y - yMouse);
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_headerMouseDragged

    private void exittxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exittxtMouseClicked
        try{
        System.exit(0);
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_exittxtMouseClicked

    private void exittxtMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exittxtMouseEntered
       try{
        exitbtton.setBackground(Color.red);
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_exittxtMouseEntered

    private void exittxtMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exittxtMouseExited
       try{
        exitbtton.setBackground(Color.white);
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_exittxtMouseExited

    private void labelsigninMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseEntered
       try{
        panelsignin.setBackground(new Color(222, 233, 239));
       }catch(Exception erro){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_labelsigninMouseEntered

    private void labelsigninMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseExited
       try{
        panelsignin.setBackground(new Color(77, 130, 164));
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_labelsigninMouseExited

    private void usertxt1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usertxt1MousePressed
        
        try{
        
        if (usertxt1.getText().equals("Ingrese su nombre de usuario")) {
            usertxt1.setText("");
            usertxt1.setForeground(Color.black);
        }
        if (String.valueOf(passwordtxt.getPassword()).isEmpty()) {
            passwordtxt.setText("********");
            passwordtxt.setForeground(Color.gray);
        }
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_usertxt1MousePressed

    private void passwordtxtMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_passwordtxtMousePressed
        
        try{
        
        if (String.valueOf(passwordtxt.getPassword()).equals("********")) {
            passwordtxt.setText("");
            passwordtxt.setForeground(Color.black);
        }
        if (usertxt1.getText().isEmpty()) {
            usertxt1.setText("Ingrese su nombre de usuario");
            usertxt1.setForeground(Color.gray);
        }
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_passwordtxtMousePressed

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
       
        try{
        
        String rol = comborol.getSelectedItem().toString();
        
        String usuario = usertxt1.getText();
        
        PacientesFrame cambio = new PacientesFrame();
        PacientesAdmin cambio2 = new PacientesAdmin();
        PacientesFrame.recibirTxt.setText("Bienvenido " + rol);
        PacientesAdmin.recibirTxt.setText("Bienvenido " + rol);
        PacientesFrame.recibirTxt2.setText(usuario);
        PacientesAdmin.recibirTxt2.setText(usuario);
                           
        String contraseña = String.valueOf(passwordtxt.getPassword());               

        if (usuario.isEmpty() || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Alguno de los campos está vació");

        } else if (usuario.equals("Mateo") && contraseña.equals("123") && rol.equals("Doctor")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio.setVisible(true);            
            dispose();
            
        } else if (usuario.equals("Andres") && contraseña.equals("543") && rol.equals("Médico especialista")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio.setVisible(true);            
            dispose();
            
        } else if (usuario.equals("Maria") && contraseña.equals("456") && rol.equals("Enfermera")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio.setVisible(true);            
            dispose();
            
        } else if (usuario.equals("Felipe") && contraseña.equals("789") && rol.equals("Nutricionista")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio.setVisible(true);            
            dispose();
            
        } else if (usuario.equals("Juan") && contraseña.equals("987") && rol.equals("Laboratorista")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio.setVisible(true);            
            dispose();
            
        } else if (usuario.equals("Manuel") && contraseña.equals("654") && rol.equals("Administrador")) {
            JOptionPane.showMessageDialog(null, "Bienvenido(a) " + rol + " " + usuario);
            cambio2.setVisible(true);            
            dispose();
        }else{
            usertxt1.setText("Ingrese su nombre de usuario");
            usertxt1.setForeground(Color.gray);
            
            passwordtxt.setText("********");
            passwordtxt.setForeground(Color.gray);
            
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");  
        }
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ocurrio un error iniciando la sesión");
        }
    }//GEN-LAST:event_labelsigninMouseClicked

    private void comborolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comborolActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comborolActionPerformed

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
            java.util.logging.Logger.getLogger(Hospital_form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Hospital_form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Hospital_form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Hospital_form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Hospital_form().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    public static javax.swing.JComboBox<String> comborol;
    private javax.swing.JPanel exitbtton;
    private javax.swing.JLabel exittxt;
    private javax.swing.JPanel header;
    private javax.swing.JLabel hospitalbg;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel labelsignin;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    private javax.swing.JLabel password;
    private javax.swing.JPasswordField passwordtxt;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JLabel rol;
    private javax.swing.JLabel signin;
    private javax.swing.JLabel user1;
    public static javax.swing.JTextField usertxt1;
    // End of variables declaration//GEN-END:variables
}
