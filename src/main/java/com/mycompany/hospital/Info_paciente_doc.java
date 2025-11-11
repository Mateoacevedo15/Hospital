package com.mycompany.hospital;

import java.awt.Color;
import javax.swing.JOptionPane;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import javax.swing.JTextField;

/**
 *
 * @author Mateo Acevedo
 */
public class Info_paciente_doc extends javax.swing.JFrame {

    
    public Info_paciente_doc() {
        initComponents();
        this.setLocationRelativeTo(null);
        
    }
    
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        nombrePaciente = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        movConsultaPaciente = new javax.swing.JLabel();
        tituloReco = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        recomendacionesTxt = new javax.swing.JTextArea();
        tituloExa = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        examenesTxt = new javax.swing.JTextArea();
        guardarbttn = new javax.swing.JButton();
        cargarbtton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        fechaCon = new com.toedter.calendar.JDateChooser();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        wallpaper = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 250, 30));

        nombrePaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(nombrePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 300, 40));

        docuPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(docuPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 300, 40));

        movConsultaPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        movConsultaPaciente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        background.add(movConsultaPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 330, 40));

        tituloReco.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        tituloReco.setForeground(new java.awt.Color(0, 0, 0));
        tituloReco.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tituloReco.setText("Recomendaciones");
        background.add(tituloReco, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 190, 170, 30));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        recomendacionesTxt.setColumns(20);
        recomendacionesTxt.setLineWrap(true);
        recomendacionesTxt.setRows(5);
        recomendacionesTxt.setWrapStyleWord(true);
        jScrollPane1.setViewportView(recomendacionesTxt);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 230, 260, 110));

        tituloExa.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        tituloExa.setForeground(new java.awt.Color(0, 0, 0));
        tituloExa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tituloExa.setText("Examenes");
        background.add(tituloExa, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 350, 200, 30));

        examenesTxt.setColumns(20);
        examenesTxt.setLineWrap(true);
        examenesTxt.setRows(5);
        examenesTxt.setWrapStyleWord(true);
        jScrollPane2.setViewportView(examenesTxt);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 380, 260, 110));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 280, 80, -1));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 420, 80, -1));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Fecha de consulta");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 120, 30));

        fechaCon.setBackground(new java.awt.Color(255, 255, 255));
        background.add(fechaCon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 120, -1));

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

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo azul claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 690, 500));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 130, 220, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            FileWriter arc_recomendaciones = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\recomendaciones.txt", true);
            String recomendaciones = recomendacionesTxt.getText();
            
            arc_recomendaciones.write(docuPaciente.getText() + "\n");
            arc_recomendaciones.write(recomendaciones + "\n");
            
            arc_recomendaciones.close();
            
            FileWriter arc_examenes = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\examenes.txt", true);
            String examenes = examenesTxt.getText();
            
            arc_examenes.write(docuPaciente.getText() + "\n");
            arc_examenes.write(examenes + "\n"); 
            
            arc_examenes.close();
            
            FileWriter arc_fechaIngreso = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\fecha de entrada.txt", true);
            String fecha_ingreso = ((JTextField) fechaCon.getDateEditor().getUiComponent()).getText(); 
            
            arc_fechaIngreso.write(docuPaciente.getText() + "\n");
            arc_fechaIngreso.write(fecha_ingreso + "\n");
            
            arc_fechaIngreso.close();
            
            JOptionPane.showMessageDialog(null, "Datos guardados");
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
        String documento, recomendacion, sebo, examenes;
        documento = docuPaciente.getText();
        String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\recomendaciones.txt";
        String ruta2 = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\examenes.txt";

        Scanner linea = null;
        Scanner linea2 = null;

        File doc_leer = new File(ruta);

        linea = new Scanner(doc_leer);
        while (linea.hasNextLine()) {
            if (documento.equals(linea.nextLine())) {
                recomendacion = linea.nextLine();
                

                recomendacionesTxt.setText(recomendacion);
            }
        }

        File doc_leer2 = new File(ruta2);
        
        linea2 = new Scanner(doc_leer2);
        while (linea2.hasNextLine()) {
            if (documento.equals(linea2.nextLine())) {
                    examenes = linea2.nextLine();
                     

                    examenesTxt.setText(examenes);
            }
        }
        
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al cargar el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
        try {
            String rol = recibirTxt.getText();
            
            PacientesFrame cambio = new PacientesFrame();
            PacientesFrame.recibirTxt.setText(rol);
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
            java.util.logging.Logger.getLogger(Info_paciente_doc.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_doc.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_doc.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_doc.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_doc().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbtton;
    public static javax.swing.JLabel docuPaciente;
    private javax.swing.JTextArea examenesTxt;
    private com.toedter.calendar.JDateChooser fechaCon;
    private javax.swing.JButton guardarbttn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelsignin;
    public static javax.swing.JLabel movConsultaPaciente;
    public static javax.swing.JLabel nombrePaciente;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTextArea recomendacionesTxt;
    private javax.swing.JLabel tituloExa;
    private javax.swing.JLabel tituloReco;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
