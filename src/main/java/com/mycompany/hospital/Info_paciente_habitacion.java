
package com.mycompany.hospital;

import java.awt.Color;
import java.util.Scanner;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Info_paciente_habitacion extends javax.swing.JFrame {

    DefaultTableModel tablaA = new DefaultTableModel();
    DefaultTableModel tablaB = new DefaultTableModel();
    DefaultTableModel tablaC = new DefaultTableModel();

    
    public Info_paciente_habitacion() {
       try{ 
        initComponents();
        this.setLocationRelativeTo(null);
            
            //tabla A
            String[] tituloA = new String[]{"Documento ID", "Nombre", "Apellido", " Tipo de Habitacion"};
            tablaA.setColumnIdentifiers(tituloA);
            tblDatosA.setModel(tablaA);
            
            //Tabla B
            String[] tituloB = new String[]{"Documento ID", "Nombre", "Apellido", " Tipo de Habitacion"};
            tablaB.setColumnIdentifiers(tituloB);
            tblDatosB.setModel(tablaB);
            
            //Tabla C
            String[] tituloC = new String[]{"Documento ID", "Nombre", "Apellido"," Tipo de Habitacion"};
            tablaC.setColumnIdentifiers(tituloC);
            tblDatosC.setModel(tablaC);
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error en Ventana3");
        }

    }
    
    void eliminarA() {
        try {
            int fila = tblDatosA.getSelectedRow();
            tablaA.removeRow(fila);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error eliminando el paciente");
        }
    }
    void eliminarB() {
        try {
            int fila = tblDatosB.getSelectedRow();
            tablaB.removeRow(fila);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error eliminando el paciente");
        }
    }
    void eliminarC() {
        try {
            int fila = tblDatosC.getSelectedRow();
            tablaC.removeRow(fila);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error eliminando el paciente");
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cargarbttn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatosA = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDatosB = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblDatosC = new javax.swing.JTable();
        eliminarbttnA = new javax.swing.JButton();
        eliminarbttnB = new javax.swing.JButton();
        eliminarbttnC = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        contadorA = new javax.swing.JTextField();
        contadorB = new javax.swing.JTextField();
        contadorC = new javax.swing.JTextField();
        wallpaper = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 250, 30));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Habitaciones A");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, -1, -1));

        cargarbttn.setText("Cargar");
        cargarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttnActionPerformed(evt);
            }
        });
        background.add(cargarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 80, -1));

        tblDatosA.setModel(new javax.swing.table.DefaultTableModel(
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
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDatosA);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, 430, 90));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Habitaciones B");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 220, -1, -1));

        tblDatosB.setModel(new javax.swing.table.DefaultTableModel(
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
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblDatosB);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 250, 430, 90));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Habitaciones C");
        background.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 360, -1, -1));

        tblDatosC.setModel(new javax.swing.table.DefaultTableModel(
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
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblDatosC);

        background.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(293, 390, 430, 90));

        eliminarbttnA.setText("Eliminar A");
        eliminarbttnA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarbttnAActionPerformed(evt);
            }
        });
        background.add(eliminarbttnA, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, -1, -1));

        eliminarbttnB.setText("Eliminar B");
        eliminarbttnB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarbttnBActionPerformed(evt);
            }
        });
        background.add(eliminarbttnB, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 300, -1, -1));

        eliminarbttnC.setText("Eliminar C");
        eliminarbttnC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarbttnCActionPerformed(evt);
            }
        });
        background.add(eliminarbttnC, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 440, -1, -1));

        jLabel5.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Habitaciones llenas");
        background.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 440, 110, 20));

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Habitaciones llenas");
        background.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 110, 20));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Habitaciones llenas");
        background.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 110, 20));
        background.add(contadorA, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 70, -1));
        background.add(contadorB, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 260, 70, -1));

        contadorC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contadorCActionPerformed(evt);
            }
        });
        background.add(contadorC, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 400, 70, -1));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo morado claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 740, 490));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cargarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttnActionPerformed
        try {

            //Tabla A
            String documentoIDA, nombreA, apellidoA, habitacionA;
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones A.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                documentoIDA = linea.nextLine();
                nombreA = linea.nextLine();
                apellidoA = linea.nextLine();
                habitacionA = linea.nextLine();
                tablaA.addRow(new Object[]{documentoIDA, nombreA, apellidoA, habitacionA});
            }

            //Tabla B
            String documentoIDB, nombreB, apellidoB, habitacionB;
            String ruta2 = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones B.txt";

            Scanner linea2 = null;

            File doc_leer2 = new File(ruta2);

            linea2 = new Scanner(doc_leer2);
            while (linea2.hasNextLine()) {
                documentoIDB = linea2.nextLine();
                nombreB = linea2.nextLine();
                apellidoB = linea2.nextLine();
                habitacionB = linea2.nextLine();
                tablaB.addRow(new Object[]{documentoIDB, nombreB, apellidoB, habitacionB});
            }

            //Tabla C
            String documentoIDC, nombreC, apellidoC, habitacionC;
            String ruta3 = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones C.txt";

            Scanner linea3 = null;

            File doc_leer3 = new File(ruta3);

            linea3 = new Scanner(doc_leer3);
            while (linea3.hasNextLine()) {
                documentoIDC = linea3.nextLine();
                nombreC = linea3.nextLine();
                apellidoC = linea3.nextLine();
                habitacionC = linea3.nextLine();
                tablaC.addRow(new Object[]{documentoIDC, nombreC, apellidoC, habitacionC});
            }
            
            
             String A = "";
             int contA = 0;
             int hB=0, hC=0;
            for (int i = 0; i < this.tblDatosA.getRowCount(); i++) {
                A = tablaA.getValueAt(i, 3).toString();

                if (A.equals("A")) {
                    contA++;
                    contadorA.setText(contA + "");
                }
            }

            String B="";
            int contB = 0;
            for (int i = 0; i < this.tblDatosB.getRowCount(); i++) {
                B = tablaB.getValueAt(i, 3).toString();
                
                if (B.equals("B")) {
                    
                    contB++;
                    if(contB%2 == 0){
                        hB++;
                    }
                    contadorB.setText(hB+"");
                    
                }
            }

            String C = "";
            int contC = 0;
            for (int i = 0; i < this.tblDatosC.getRowCount(); i++) {
                C = tablaC.getValueAt(i, 3).toString();

                if (C.equals("C")) {
                    contC++;
                    if (contC % 4 == 0) {
                        hC++;
                    }
                    contadorC.setText(hC + "");

                }

            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error cargando el archivo" + error);

        }

    }//GEN-LAST:event_cargarbttnActionPerformed

    private void contadorCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contadorCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contadorCActionPerformed

    private void eliminarbttnAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnAActionPerformed
        eliminarA();
    }//GEN-LAST:event_eliminarbttnAActionPerformed

    private void eliminarbttnBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnBActionPerformed
        eliminarB();
    }//GEN-LAST:event_eliminarbttnBActionPerformed

    private void eliminarbttnCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnCActionPerformed
        eliminarC();
    }//GEN-LAST:event_eliminarbttnCActionPerformed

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
            java.util.logging.Logger.getLogger(Info_paciente_habitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_habitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_habitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_habitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_habitacion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbttn;
    private javax.swing.JTextField contadorA;
    private javax.swing.JTextField contadorB;
    private javax.swing.JTextField contadorC;
    private javax.swing.JButton eliminarbttnA;
    private javax.swing.JButton eliminarbttnB;
    private javax.swing.JButton eliminarbttnC;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel nombrecorp;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatosA;
    private javax.swing.JTable tblDatosB;
    private javax.swing.JTable tblDatosC;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
