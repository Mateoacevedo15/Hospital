package com.mycompany.hospital;

import java.awt.Color;
import java.util.Scanner;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Scanner;
import javax.swing.JOptionPane;


public class PacientesAdmin extends javax.swing.JFrame {
    
    DefaultTableModel tablaAdmin = new DefaultTableModel();
    
    public PacientesAdmin() {
        initComponents();
        this.setLocationRelativeTo(null);
            String[] titulo = new String[]{"Documento ID", "Nombre", "Apellido", "Habitacion"};
            tablaAdmin.setColumnIdentifiers(titulo);
            tblDatosAdmin.setModel(tablaAdmin);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        pacienteslabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatosAdmin = new javax.swing.JTable();
        cargarbtton = new javax.swing.JButton();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        info = new javax.swing.JPanel();
        infotxt = new javax.swing.JLabel();
        panelsignin1 = new javax.swing.JPanel();
        labelsignin1 = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();
        recibirTxt2 = new javax.swing.JLabel();
        wallpaper = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 250, 30));

        pacienteslabel.setBackground(new java.awt.Color(255, 255, 255));
        pacienteslabel.setFont(new java.awt.Font("Roboto Light", 1, 24)); // NOI18N
        pacienteslabel.setForeground(new java.awt.Color(0, 0, 0));
        pacienteslabel.setText("Pacientes");
        background.add(pacienteslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, 120, 40));

        tblDatosAdmin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Tipo de habitacion"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDatosAdmin);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 230, 570, 90));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 350, -1, -1));

        panelsignin.setBackground(new java.awt.Color(77, 130, 164));

        labelsignin.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        labelsignin.setForeground(new java.awt.Color(255, 255, 255));
        labelsignin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelsignin.setText("Regresar");
        labelsignin.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        labelsignin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                labelsigninMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                labelsigninMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                labelsigninMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panelsigninLayout = new javax.swing.GroupLayout(panelsignin);
        panelsignin.setLayout(panelsigninLayout);
        panelsigninLayout.setHorizontalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsigninLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(labelsignin)
                .addContainerGap())
        );
        panelsigninLayout.setVerticalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsigninLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(labelsignin)
                .addGap(15, 15, 15))
        );

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 70, 50));

        info.setBackground(new java.awt.Color(77, 130, 164));

        infotxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        infotxt.setForeground(new java.awt.Color(255, 255, 255));
        infotxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        infotxt.setText("Información del paciente");
        infotxt.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        infotxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                infotxtMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                infotxtMouseExited(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                infotxtMouseEntered(evt);
            }
        });

        javax.swing.GroupLayout infoLayout = new javax.swing.GroupLayout(info);
        info.setLayout(infoLayout);
        infoLayout.setHorizontalGroup(
            infoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(infotxt, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
        );
        infoLayout.setVerticalGroup(
            infoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(infotxt, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        background.add(info, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 420, 170, 50));

        panelsignin1.setBackground(new java.awt.Color(77, 130, 164));

        labelsignin1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        labelsignin1.setForeground(new java.awt.Color(255, 255, 255));
        labelsignin1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelsignin1.setText("Habitaciones");
        labelsignin1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        labelsignin1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                labelsignin1MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                labelsignin1MouseExited(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                labelsignin1MouseEntered(evt);
            }
        });

        javax.swing.GroupLayout panelsignin1Layout = new javax.swing.GroupLayout(panelsignin1);
        panelsignin1.setLayout(panelsignin1Layout);
        panelsignin1Layout.setHorizontalGroup(
            panelsignin1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelsignin1, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
        );
        panelsignin1Layout.setVerticalGroup(
            panelsignin1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelsignin1, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        background.add(panelsignin1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 420, 130, 50));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 220, 40));

        recibirTxt2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt2.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 170, 40));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo azul claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 690, 490));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, 491, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String documentoID, nombre, apellido, habitacion;
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Administracion.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                documentoID = linea.nextLine();
                nombre = linea.nextLine();
                apellido = linea.nextLine();
                
                habitacion = linea.nextLine();
                

                tablaAdmin.addRow(new Object[]{documentoID, nombre, apellido, habitacion});

            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
        try {
            String rol = recibirTxt.getText();

            Hospital_form cambio = new Hospital_form();
            Hospital_form.recibirTxt.setText(rol);
            cambio.setVisible(true);
            dispose();
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsigninMouseClicked

    private void labelsigninMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseEntered
        try {
            panelsignin.setBackground(new Color(222, 233, 239));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsigninMouseEntered

    private void labelsigninMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseExited
        try {
            panelsignin.setBackground(new Color(77, 130, 164));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsigninMouseExited

    private void infotxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseClicked
        try {
            String rol = recibirTxt.getText();

            String docuPaciente = "";            
            Object nombrePaciente = "";
            Object apellidoPaciente = "";            
            Object tipoHabitacionPaciente = "";
            

            docuPaciente = (tablaAdmin.getValueAt(tblDatosAdmin.getSelectedRow(), 0)).toString();
            nombrePaciente = tablaAdmin.getValueAt(tblDatosAdmin.getSelectedRow(), 1);
            apellidoPaciente = tablaAdmin.getValueAt(tblDatosAdmin.getSelectedRow(), 2);           
            tipoHabitacionPaciente = tablaAdmin.getValueAt(tblDatosAdmin.getSelectedRow(), 3);
            
            Info_paciente_Admin cambio = new Info_paciente_Admin();
            Info_paciente_pago_admin cambio2 = new Info_paciente_pago_admin();
            Info_paciente_Admin.nombrePaciente.setText("Paciente " + nombrePaciente + " " + apellidoPaciente);
            Info_paciente_Admin.docuPaciente.setText("ID: " + docuPaciente);
            Info_paciente_Admin.tipoHabitacionPaciente.setText(tipoHabitacionPaciente + "");
            Info_paciente_Admin.recibirTxt.setText(rol);
            cambio.setVisible(true);
            dispose();
            

                
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido" + error);
        }
    }//GEN-LAST:event_infotxtMouseClicked

    private void infotxtMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_infotxtMouseExited

    private void infotxtMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_infotxtMouseEntered

    private void labelsignin1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseClicked
        try {
            String rol = recibirTxt.getText();

            Info_paciente_habitacion cambio2 = new Info_paciente_habitacion();  
            cambio2.setVisible(true);
            Info_paciente_habitacion.recibirTxt.setText(rol);
            dispose();
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsignin1MouseClicked

    private void labelsignin1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseEntered
        try {
            panelsignin1.setBackground(new Color(222, 233, 239));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsignin1MouseEntered

    private void labelsignin1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseExited
        try {
            panelsignin1.setBackground(new Color(77, 130, 164));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsignin1MouseExited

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
            java.util.logging.Logger.getLogger(PacientesAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PacientesAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PacientesAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PacientesAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PacientesAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JPanel info;
    private javax.swing.JLabel infotxt;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelsignin;
    private javax.swing.JLabel labelsignin1;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JLabel pacienteslabel;
    private javax.swing.JPanel panelsignin;
    private javax.swing.JPanel panelsignin1;
    public static javax.swing.JLabel recibirTxt;
    public static javax.swing.JLabel recibirTxt2;
    private javax.swing.JTable tblDatosAdmin;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
