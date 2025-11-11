
package com.mycompany.hospital;

import java.awt.Color;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;

public class info_paciente_dieta_enfermera extends javax.swing.JFrame {

     DefaultTableModel tablaDieta = new DefaultTableModel();
     DefaultTableModel tablaDieta2 = new DefaultTableModel();
     SimpleDateFormat Fecha1 = new SimpleDateFormat("dd/MM/yyyy");

    
    public info_paciente_dieta_enfermera() {
        initComponents();
        this.setLocationRelativeTo(null);
        String[] titulo = new String[]{"Desayuno", "Almuerzo", "Media tarde", "Comida"};
        String[] titulo2 = new String[]{"Desayuno", "Almuerzo", "Media tarde", "Comida", "Fecha"};
        tablaDieta.setColumnIdentifiers(titulo);
        tablaDieta2.setColumnIdentifiers(titulo2);
        tblDatosDieta.setModel(tablaDieta);
        TblDatosDietaConfirmacion.setModel(tablaDieta2);
        fechaComida.setText(Fecha());
        fechaComida.setEditable(false);
    }
    
     public String Fecha(){
        
        Date fecha = new Date();
        
        
        
        return Fecha1.format(fecha);
    }
    
    void agregar() {
        try {
            
            tablaDieta2.addRow(new Object[]{          
                cb_desayuno.getSelectedItem(), cb_almuerzo.getSelectedItem() ,cb_mediaTarde.getSelectedItem(), cb_comida.getSelectedItem(), fechaComida.getText()
                

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el medicamento");
        }
    }
    
    void actualizar() {
        try {
            int fila = TblDatosDietaConfirmacion.getSelectedRow();
            
            tablaDieta2.setValueAt(cb_desayuno.getSelectedItem(), fila, 0);
            tablaDieta2.setValueAt(cb_almuerzo.getSelectedItem(), fila, 1);
            tablaDieta2.setValueAt(cb_mediaTarde.getSelectedItem(), fila, 2);
            tablaDieta2.setValueAt(cb_comida.getSelectedItem(), fila, 3);
            
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error actualizando");
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        pacienteslabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatosDieta = new javax.swing.JTable();
        cargarbtton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        TblDatosDietaConfirmacion = new javax.swing.JTable();
        cb_desayuno = new javax.swing.JComboBox<>();
        cb_almuerzo = new javax.swing.JComboBox<>();
        cb_mediaTarde = new javax.swing.JComboBox<>();
        cb_comida = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        guardarbttn = new javax.swing.JButton();
        actualizarbttn = new javax.swing.JButton();
        cargarbttn2 = new javax.swing.JButton();
        fechaComida = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        wallpaper = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, 250, 30));

        pacienteslabel.setBackground(new java.awt.Color(255, 255, 255));
        pacienteslabel.setFont(new java.awt.Font("Roboto Light", 1, 24)); // NOI18N
        pacienteslabel.setForeground(new java.awt.Color(0, 0, 0));
        pacienteslabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pacienteslabel.setText("Dieta");
        background.add(pacienteslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 60, 250, 40));

        tblDatosDieta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Desayuno", "Almuerzo", "Media tarde", "Comida"
            }
        ));
        jScrollPane1.setViewportView(tblDatosDieta);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 120, 630, 90));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 220, 80, -1));

        TblDatosDietaConfirmacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Desayuno", "Almuerzo", "Media Tarde", "Comida", "Fecha"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(TblDatosDietaConfirmacion);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 350, 700, 90));

        cb_desayuno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entregado", "No entregado" }));
        background.add(cb_desayuno, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        cb_almuerzo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entregado", "No entregado" }));
        background.add(cb_almuerzo, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, -1, -1));

        cb_mediaTarde.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entregado", "No entregado" }));
        background.add(cb_mediaTarde, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 290, -1, -1));

        cb_comida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entregado", "No entregado" }));
        background.add(cb_comida, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 290, -1, -1));

        jButton1.setText("Agregar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        background.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 290, -1, 30));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 450, -1, -1));

        actualizarbttn.setText("Actualizar");
        actualizarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualizarbttnActionPerformed(evt);
            }
        });
        background.add(actualizarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(327, 450, 90, -1));

        cargarbttn2.setText("Cargar");
        cargarbttn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttn2ActionPerformed(evt);
            }
        });
        background.add(cargarbttn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 450, -1, -1));

        fechaComida.setBackground(new java.awt.Color(255, 255, 255));
        fechaComida.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        fechaComida.setForeground(new java.awt.Color(204, 204, 204));
        fechaComida.setText("Fecha");
        fechaComida.setBorder(null);
        fechaComida.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                fechaComidaMousePressed(evt);
            }
        });
        fechaComida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fechaComidaActionPerformed(evt);
            }
        });
        background.add(fechaComida, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 450, 140, 30));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Desayuno");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 256, 80, 30));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Almuerzo");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 256, 80, 30));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Media tarde");
        background.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(451, 256, 90, 30));

        jLabel4.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Comida");
        background.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(591, 256, 90, 30));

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
            .addGroup(panelsigninLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelsignin)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelsigninLayout.setVerticalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelsigninLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelsignin)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 70, 30));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Fondo_rosado.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 721, 497));

        docuPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(docuPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 300, 40));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String documento, desayuno, almuerzo, media_tarde, comida;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Nutricion.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    desayuno = linea.nextLine();
                    almuerzo = linea.nextLine();
                    media_tarde = linea.nextLine();
                    comida = linea.nextLine();

                    tablaDieta.addRow(new Object[]{desayuno, almuerzo, media_tarde, comida});

                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void actualizarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizarbttnActionPerformed
        try {     
           actualizar();
            
            cb_desayuno.setSelectedIndex(0);
            cb_almuerzo.setSelectedIndex(0);
            cb_mediaTarde.setSelectedIndex(0);
            cb_comida.setSelectedIndex(0);
            
            
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_actualizarbttnActionPerformed

    private void fechaComidaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fechaComidaMousePressed
      
    }//GEN-LAST:event_fechaComidaMousePressed

    private void fechaComidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fechaComidaActionPerformed

    }//GEN-LAST:event_fechaComidaActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            
            FileWriter salvarE = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Comidas_enfermera.txt", true);
                        
            for (int i = 0; i < this.TblDatosDietaConfirmacion.getRowCount(); i++) {
                salvarE.write(docuPaciente.getText() + "\n");
                salvarE.write(tablaDieta2.getValueAt(i, 0).toString() + "\n");
                salvarE.write(tablaDieta2.getValueAt(i, 1).toString() + "\n");
                salvarE.write(tablaDieta2.getValueAt(i, 2).toString() + "\n");
                salvarE.write(tablaDieta2.getValueAt(i, 3).toString() + "\n");
                salvarE.write(tablaDieta2.getValueAt(i, 4).toString() + "\n");
            }
            salvarE.close();
            
            JOptionPane.showMessageDialog(null, "Datos guardados");
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttn2ActionPerformed
        try {
            String documento, desayuno, almuerzo, media_tarde, comida, fecha;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Comidas_enfermera.txt";

            Scanner linea2 = null;

            File doc_leer2 = new File(ruta);

            linea2 = new Scanner(doc_leer2);
            while (linea2.hasNextLine()) {
                if (documento.equals(linea2.nextLine())) {
                    desayuno = linea2.nextLine();
                    almuerzo = linea2.nextLine();
                    media_tarde = linea2.nextLine();
                    comida = linea2.nextLine();
                    fecha = linea2.nextLine();

                    tablaDieta2.addRow(new Object[]{desayuno, almuerzo, media_tarde, comida, fecha});

                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttn2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        agregar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
        try {
            String rol = recibirTxt.getText();

            Info_paciente_enfermera cambio = new Info_paciente_enfermera();
            Info_paciente_enfermera.recibirTxt.setText(rol);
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
            java.util.logging.Logger.getLogger(info_paciente_dieta_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(info_paciente_dieta_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(info_paciente_dieta_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(info_paciente_dieta_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new info_paciente_dieta_enfermera().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TblDatosDietaConfirmacion;
    private javax.swing.JButton actualizarbttn;
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbttn2;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JComboBox<String> cb_almuerzo;
    private javax.swing.JComboBox<String> cb_comida;
    private javax.swing.JComboBox<String> cb_desayuno;
    private javax.swing.JComboBox<String> cb_mediaTarde;
    public static javax.swing.JLabel docuPaciente;
    public static javax.swing.JTextField fechaComida;
    private javax.swing.JButton guardarbttn;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelsignin;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JLabel pacienteslabel;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatosDieta;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
