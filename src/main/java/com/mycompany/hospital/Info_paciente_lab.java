/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.hospital;
import java.awt.Color;
import javax.swing.JOptionPane;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mateo Acevedo
 */
public class Info_paciente_lab extends javax.swing.JFrame {

    DefaultTableModel tablaLaboratorio = new DefaultTableModel();
    SimpleDateFormat Fecha1 = new SimpleDateFormat("dd/MM/yyyy");
    
    
    public Info_paciente_lab() {
        initComponents();
        this.setLocationRelativeTo(null);
        String[] titulo = new String[]{"Examen", "Fecha", "Hora", "Tipo de examen"};
        tablaLaboratorio.setColumnIdentifiers(titulo);
        tblDatosLab.setModel(tablaLaboratorio);
        examenesTxt.setEditable(false);
        fechaExamen.setText(Fecha());
        horaExamen.setText(Hora());
        fechaExamen.setEditable(false);
        horaExamen.setEditable(false);
    }
    
    public String Fecha(){
        
        Date fecha = new Date();
        
        
        
        return Fecha1.format(fecha);
    }
    public String Hora(){
        Date hora = new Date();
        SimpleDateFormat Hora1 = new SimpleDateFormat("HH:mm");
        return Hora1.format(hora);
    }
    
    
    void agregar() {
        try {

            tablaLaboratorio.addRow(new Object[]{          
                examenPaciente.getText(), fechaExamen.getText(), horaExamen.getText(), cb_tipoExamen.getSelectedItem()

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el medicamento");
        }
    }
    
    void eliminar() {
        try {
            int fila = tblDatosLab.getSelectedRow();
            tablaLaboratorio.removeRow(fila);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error eliminando el medicamento");
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        examenesTxt = new javax.swing.JTextArea();
        cargarDocbtton = new javax.swing.JButton();
        nombrePaciente = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        examenPaciente = new javax.swing.JTextField();
        fechaExamen = new javax.swing.JTextField();
        horaExamen = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cb_tipoExamen = new javax.swing.JComboBox<>();
        agregarbttn = new javax.swing.JButton();
        eliminarbttn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblDatosLab = new javax.swing.JTable();
        guardarbttn = new javax.swing.JButton();
        cargarbtton = new javax.swing.JButton();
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
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 250, 30));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Exámenes ordenados ");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 60, 190, 40));

        examenesTxt.setColumns(20);
        examenesTxt.setLineWrap(true);
        examenesTxt.setRows(5);
        examenesTxt.setWrapStyleWord(true);
        jScrollPane2.setViewportView(examenesTxt);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 260, 110));

        cargarDocbtton.setText("Cargar");
        cargarDocbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarDocbttonActionPerformed(evt);
            }
        });
        background.add(cargarDocbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 130, -1, -1));

        nombrePaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(nombrePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 300, 40));

        docuPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(docuPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 300, 40));

        examenPaciente.setBackground(new java.awt.Color(255, 255, 255));
        examenPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        examenPaciente.setForeground(new java.awt.Color(204, 204, 204));
        examenPaciente.setText("Examen");
        examenPaciente.setBorder(null);
        examenPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                examenPacienteMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                examenPacienteMouseClicked(evt);
            }
        });
        examenPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                examenPacienteActionPerformed(evt);
            }
        });
        background.add(examenPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 150, 30));

        fechaExamen.setBackground(new java.awt.Color(255, 255, 255));
        fechaExamen.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        fechaExamen.setForeground(new java.awt.Color(204, 204, 204));
        fechaExamen.setText("Fecha");
        fechaExamen.setBorder(null);
        fechaExamen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                fechaExamenMousePressed(evt);
            }
        });
        fechaExamen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fechaExamenActionPerformed(evt);
            }
        });
        background.add(fechaExamen, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 250, 140, 30));

        horaExamen.setBackground(new java.awt.Color(255, 255, 255));
        horaExamen.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        horaExamen.setForeground(new java.awt.Color(204, 204, 204));
        horaExamen.setText("Hora");
        horaExamen.setBorder(null);
        horaExamen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                horaExamenMousePressed(evt);
            }
        });
        horaExamen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                horaExamenActionPerformed(evt);
            }
        });
        background.add(horaExamen, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 140, 30));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Tipo de examen");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 250, -1, 20));

        cb_tipoExamen.setBackground(new java.awt.Color(255, 255, 255));
        cb_tipoExamen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C" }));
        background.add(cb_tipoExamen, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 250, -1, -1));

        agregarbttn.setText("Agregar");
        agregarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarbttnActionPerformed(evt);
            }
        });
        background.add(agregarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 300, -1, -1));

        eliminarbttn.setText("Eliminar");
        eliminarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarbttnActionPerformed(evt);
            }
        });
        background.add(eliminarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 300, -1, -1));

        tblDatosLab.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Examen", "Fecha", "Hora", "Tipo de examen"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblDatosLab);

        background.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 350, 600, 70));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 430, -1, -1));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 430, 80, -1));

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
                .addGap(17, 17, 17)
                .addComponent(labelsignin)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 70, 50));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo naranja claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 490));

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

    private void cargarDocbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarDocbttonActionPerformed
        try {
            String documento, examenes;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\examenes.txt";
            Scanner linea = null;
            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    examenes = linea.nextLine();

                    examenesTxt.setText(examenes);
                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarDocbttonActionPerformed

    private void examenPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_examenPacienteMousePressed
        try {

            if (examenPaciente.getText().equals("Examen")) {
                examenPaciente.setText("");
                examenPaciente.setForeground(Color.black);
            
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_examenPacienteMousePressed

    private void examenPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_examenPacienteMouseClicked

    }//GEN-LAST:event_examenPacienteMouseClicked

    private void examenPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_examenPacienteActionPerformed

    }//GEN-LAST:event_examenPacienteActionPerformed

    private void fechaExamenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fechaExamenMousePressed
        try {
            if (examenPaciente.getText().isEmpty()) {
                examenPaciente.setText("Examen");
                examenPaciente.setForeground(Color.gray);
            }
            

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_fechaExamenMousePressed

    private void fechaExamenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fechaExamenActionPerformed

    }//GEN-LAST:event_fechaExamenActionPerformed

    private void horaExamenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_horaExamenMousePressed
        try {
            if (examenPaciente.getText().isEmpty()) {
                examenPaciente.setText("Examen");
                examenPaciente.setForeground(Color.gray);
            }
           

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_horaExamenMousePressed

    private void horaExamenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_horaExamenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_horaExamenActionPerformed

    private void agregarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarbttnActionPerformed
        try {

            if (examenPaciente.getText().equals("Examen") || fechaExamen.getText().equals("Fecha") || horaExamen.getText().equals("Hora")) {
                JOptionPane.showMessageDialog(null, "Por favor llene todos los campos");
            }
            else{
                agregar();
            }

            examenPaciente.setText("Examen");
            examenPaciente.setForeground(Color.gray);

            fechaExamen.setText(Fecha());
            fechaExamen.setForeground(Color.black);
            
            horaExamen.setText(Hora());
            horaExamen.setForeground(Color.black);
            
            cb_tipoExamen.setSelectedIndex(0);

        } catch (Exception error) {
            examenPaciente.setText("Examen");
            examenPaciente.setForeground(Color.gray);

            fechaExamen.setText(Fecha());
            fechaExamen.setForeground(Color.black);
            
            horaExamen.setText(Hora());
            horaExamen.setForeground(Color.black);
            
            cb_tipoExamen.setSelectedIndex(0);

            JOptionPane.showMessageDialog(null, "Ingrese un formato valido");
        }
    }//GEN-LAST:event_agregarbttnActionPerformed

    private void eliminarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnActionPerformed
        eliminar();
    }//GEN-LAST:event_eliminarbttnActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            //Todos los datos
            FileWriter salvarE = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\examenesLab.txt", true);
                        
            for (int i = 0; i < this.tblDatosLab.getRowCount(); i++) {
                salvarE.write(docuPaciente.getText() + "\n");
                salvarE.write(tablaLaboratorio.getValueAt(i, 0).toString() + "\n");
                salvarE.write(tablaLaboratorio.getValueAt(i, 1).toString() + "\n");
                salvarE.write(tablaLaboratorio.getValueAt(i, 2).toString() + "\n");
                salvarE.write(tablaLaboratorio.getValueAt(i, 3).toString() + "\n");
            }
            salvarE.close();
            
            FileWriter salvarExamen = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\nombre_tipoExamen.txt", true);
            
            
            for (int i = 0; i < this.tblDatosLab.getRowCount(); i++) {
            salvarExamen.write(docuPaciente.getText() + "\n");
            salvarExamen.write(tablaLaboratorio.getValueAt(i, 0).toString() + "\n");
            salvarExamen.write(tablaLaboratorio.getValueAt(i, 3).toString() + "\n");
            }
            salvarExamen.close();

            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String examen, fechaMedicamento, horaMedicamento, tipoExamen, documento;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\examenesLab.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    examen = linea.nextLine();                  
                    fechaMedicamento = linea.nextLine();
                    horaMedicamento = linea.nextLine();
                    tipoExamen = linea.nextLine();

                    tablaLaboratorio.addRow(new Object[]{examen, fechaMedicamento, horaMedicamento, tipoExamen});

                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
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
            java.util.logging.Logger.getLogger(Info_paciente_lab.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_lab.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_lab.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_lab.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_lab().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregarbttn;
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarDocbtton;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JComboBox<String> cb_tipoExamen;
    public static javax.swing.JLabel docuPaciente;
    private javax.swing.JButton eliminarbttn;
    public static javax.swing.JTextField examenPaciente;
    private javax.swing.JTextArea examenesTxt;
    public static javax.swing.JTextField fechaExamen;
    private javax.swing.JButton guardarbttn;
    public static javax.swing.JTextField horaExamen;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel labelsignin;
    public static javax.swing.JLabel nombrePaciente;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatosLab;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
