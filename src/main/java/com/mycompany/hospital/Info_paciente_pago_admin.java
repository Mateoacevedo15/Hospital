
package com.mycompany.hospital;

import java.awt.Color;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mateo Acevedo
 */
public class Info_paciente_pago_admin extends javax.swing.JFrame {

    DefaultTableModel tablaPago = new DefaultTableModel();
    DefaultTableModel tablaPago2 = new DefaultTableModel();
    
    public Info_paciente_pago_admin() {
        initComponents();
        this.setLocationRelativeTo(null);
        String[] titulo = new String[]{"Documento ID", "Nombre", "Apellido", "Tipo de habitación"};
        String[] titulo2 = new String[]{"Dias internado", "Total a pagar", "Pagó"};
        tablaPago.setColumnIdentifiers(titulo);
        tablaPago2.setColumnIdentifiers(titulo2);
        tblDatos.setModel(tablaPago);
        tblDatos2.setModel(tablaPago2);
        
    }

    void agregar() {
        try {
            
            tablaPago2.addRow(new Object[]{          
                dias_inter.getText(), total_pagar.getText() ,cb_tipoExamen.getSelectedItem()
                

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el medicamento");
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        nombrecorp = new javax.swing.JLabel();
        pacienteslabel = new javax.swing.JLabel();
        agregarbttn = new javax.swing.JButton();
        cb_tipoExamen = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDatos2 = new javax.swing.JTable();
        cargarbtton = new javax.swing.JButton();
        guardarbttn = new javax.swing.JButton();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        dias_inter = new javax.swing.JTextField();
        total_pagar = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        wallpaper = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Pagó");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 220, 40, 20));

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 250, 30));

        pacienteslabel.setBackground(new java.awt.Color(255, 255, 255));
        pacienteslabel.setFont(new java.awt.Font("Roboto Light", 1, 24)); // NOI18N
        pacienteslabel.setForeground(new java.awt.Color(0, 0, 0));
        pacienteslabel.setText("Pacientes");
        background.add(pacienteslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, 120, 40));

        agregarbttn.setText("Agregar");
        agregarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarbttnActionPerformed(evt);
            }
        });
        background.add(agregarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 260, -1, -1));

        cb_tipoExamen.setBackground(new java.awt.Color(255, 255, 255));
        cb_tipoExamen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Si", "No" }));
        background.add(cb_tipoExamen, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 220, -1, -1));

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Documento ID", "Nombre", "Apellido", "Tipo de habitación"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDatos);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 790, 70));

        tblDatos2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Dias internado", "Total a pagar", "Pagó"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblDatos2);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(143, 310, 550, 60));

        cargarbtton.setText("Cargar");
        cargarbtton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cargarbttonMouseClicked(evt);
            }
        });
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, -1, -1));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 410, -1, -1));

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

        dias_inter.setEditable(false);
        background.add(dias_inter, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, 80, -1));

        total_pagar.setEditable(false);
        background.add(total_pagar, new org.netbeans.lib.awtextra.AbsoluteConstraints(363, 220, 90, -1));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Dias");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 220, 40, 20));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Total");
        background.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 220, -1, -1));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo verde claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 830, 485));

        docuPaciente.setBackground(new java.awt.Color(255, 0, 51));
        docuPaciente.setForeground(new java.awt.Color(204, 102, 0));
        background.add(docuPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 240, 30));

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

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
        try {
            String rol = recibirTxt.getText();

            PacientesAdmin cambio = new PacientesAdmin();
            PacientesAdmin.recibirTxt.setText(rol);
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

    private void tblDatosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDatosMouseClicked
      
    }//GEN-LAST:event_tblDatosMouseClicked

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            
            String documentoComparar, documento, nombre, apellido, habitacion, diasInter, total;
            documentoComparar = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\InfoPacientePago.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documentoComparar.equals(linea.nextLine())) {
                    documento = linea.nextLine();
                    nombre = linea.nextLine();
                    apellido = linea.nextLine();
                    habitacion = linea.nextLine();
                    
                 
                    tablaPago.addRow(new Object[]{documento, nombre, apellido, habitacion});
                }
            }

            String ruta2 = ("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\dias_total.txt");

            Scanner linea2 = null;

            File doc_leer2 = new File(ruta2);

            linea2 = new Scanner(doc_leer2);
            while (linea2.hasNextLine()) {
                if (documentoComparar.equals(linea2.nextLine())) {
                    diasInter = linea2.nextLine();
                    total = linea2.nextLine();
                   
                    dias_inter.setText(diasInter);
                    total_pagar.setText(total);
                    
                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            
            FileWriter salvar = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\registroPagos.txt", true);
            
            for (int i = 0; i < this.tblDatos.getRowCount(); i++) {
                salvar.write(tablaPago.getValueAt(i, 0).toString() + "\n");
                salvar.write(tablaPago.getValueAt(i, 1).toString() + "\n");
                salvar.write(tablaPago.getValueAt(i, 2).toString() + "\n");
                salvar.write(tablaPago.getValueAt(i, 3).toString() + "\n");
            }
            for (int i = 0; i < this.tblDatos2.getRowCount(); i++) {
                salvar.write(tablaPago2.getValueAt(i, 0).toString() + "\n");
                salvar.write(tablaPago2.getValueAt(i, 1).toString() + "\n");
                salvar.write(tablaPago2.getValueAt(i, 2).toString() + "\n");
                
            }
            salvar.close();

            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void agregarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarbttnActionPerformed
        try {
            agregar();


        } catch (Exception error) {
           
            JOptionPane.showMessageDialog(null, "Ingrese un formato valido");
        }
    }//GEN-LAST:event_agregarbttnActionPerformed

    private void cargarbttonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cargarbttonMouseClicked
      
    }//GEN-LAST:event_cargarbttonMouseClicked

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
            java.util.logging.Logger.getLogger(Info_paciente_pago_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_pago_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_pago_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_pago_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_pago_admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregarbttn;
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JComboBox<String> cb_tipoExamen;
    private javax.swing.JTextField dias_inter;
    public static javax.swing.JLabel docuPaciente;
    private javax.swing.JButton guardarbttn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelsignin;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JLabel pacienteslabel;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTable tblDatos2;
    private javax.swing.JTextField total_pagar;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
