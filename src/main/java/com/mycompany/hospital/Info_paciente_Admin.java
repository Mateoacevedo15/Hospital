
package com.mycompany.hospital;

import java.awt.Color;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;



public class Info_paciente_Admin extends javax.swing.JFrame {

    DecimalFormat m = new DecimalFormat("$#,##0.00");
    SimpleDateFormat fechas = new SimpleDateFormat("dd/MM/yyyy");
    DefaultTableModel tablaExamen = new DefaultTableModel();
    long dias = 0;
    
    public Info_paciente_Admin() {
        initComponents();
        this.setLocationRelativeTo(null);
        String[] titulo = new String[]{"Examen", "Tipo"};
        tablaExamen.setColumnIdentifiers(titulo);
        tblDatosExamen.setModel(tablaExamen);
    }
    
    void cotizar(){
        try {
            String Fecha_salida = ((JTextField) fechaAlta.getDateEditor().getUiComponent()).getText();
            long precio = 0, totalPagar = 0;

            Date fecha_ingreso = fechas.parse(fechaEntrada.getText());
            Date fecha_salida = fechas.parse(Fecha_salida);

            long Dias_hosp = fecha_salida.getTime() - fecha_ingreso.getTime();

            TimeUnit unidadt = TimeUnit.DAYS;

            dias = unidadt.convert(Dias_hosp, TimeUnit.MILLISECONDS);
            
            if (tipoHabitacionPaciente.getText().equals("A")){
                precio = (dias*350000);
            }
            else if (tipoHabitacionPaciente.getText().equals("B")){
                precio = (dias*175000);
            }
            else if (tipoHabitacionPaciente.getText().equals("C")){
                precio = (dias*85000);
            }
            
            for (int i = 0;i<this.tblDatosExamen.getRowCount();i++){
                
                if (tablaExamen.getValueAt(i, 1).toString().equals("A")){
                
                    precio += 150000;

                }
                else if(tablaExamen.getValueAt(i, 1).toString().equals("B")){
                    
                    precio += 120000;
                    
                }
                else if(tablaExamen.getValueAt(i, 1).toString().equals("C")){
                
                    precio += 80000;
                    
                }
            }         
            
            totalPagar = precio;
            
            cotizarTxt.setText(m.format(totalPagar));
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        nombrePaciente = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        tipoHabitacionPaciente = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        fechaAlta = new com.toedter.calendar.JDateChooser();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        fechaEntrada = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cargarbtton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatosExamen = new javax.swing.JTable();
        cotizarbttn = new javax.swing.JButton();
        cotizarTxt = new javax.swing.JTextField();
        infoPago = new javax.swing.JPanel();
        infotxt = new javax.swing.JLabel();
        guardarbttn = new javax.swing.JButton();
        wallpaper = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();
        docuPaciente1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, 250, 30));

        nombrePaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(nombrePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 300, 40));

        docuPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(docuPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 300, 40));

        tipoHabitacionPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(tipoHabitacionPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 300, 40));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Fecha de entrada");
        background.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 250, 120, 40));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Exámenes");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 200, 120, 30));

        fechaAlta.setBackground(new java.awt.Color(255, 255, 255));
        background.add(fechaAlta, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 300, 120, -1));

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
        background.add(fechaEntrada, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 300, 120, -1));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Fecha de alta");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 120, 30));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 330, -1, -1));

        tblDatosExamen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Examen", "Tipo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDatosExamen);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 230, 190, 90));

        cotizarbttn.setText("Cotizar");
        cotizarbttn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cotizarbttnMouseClicked(evt);
            }
        });
        background.add(cotizarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 390, -1, -1));
        background.add(cotizarTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 390, 90, -1));

        infoPago.setBackground(new java.awt.Color(77, 130, 164));

        infotxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        infotxt.setForeground(new java.awt.Color(255, 255, 255));
        infotxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        infotxt.setText("Información pago");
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

        javax.swing.GroupLayout infoPagoLayout = new javax.swing.GroupLayout(infoPago);
        infoPago.setLayout(infoPagoLayout);
        infoPagoLayout.setHorizontalGroup(
            infoPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, infoPagoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(infotxt)
                .addGap(40, 40, 40))
        );
        infoPagoLayout.setVerticalGroup(
            infoPagoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(infoPagoLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(infotxt)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        background.add(infoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 420, 130, 50));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 440, -1, -1));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo verde claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 712, 490));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 40));

        docuPaciente1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(docuPaciente1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 300, 40));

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

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String documento, fecha, examen, tipo;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\fecha de entrada.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {                    
                    fecha = linea.nextLine();

                    fechaEntrada.setText(fecha);
                }
            }
            
            String ruta2 = ("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\nombre_tipoExamen.txt");
            
            Scanner linea2 = null;
            
            File doc_leer2 = new File(ruta2);
            
            linea2 = new Scanner(doc_leer2);
            while (linea2.hasNextLine()) {
                if (documento.equals(linea2.nextLine())) {
                    examen = linea2.nextLine();
                    tipo = linea2.nextLine();

                    tablaExamen.addRow(new Object[]{examen, tipo});
                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void cotizarbttnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cotizarbttnMouseClicked
        try {
        cotizar();
 
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al cotizar: " + error);
        }
    }//GEN-LAST:event_cotizarbttnMouseClicked

    private void infotxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseClicked
        try {
            String rol = recibirTxt.getText();
            
            Info_paciente_pago_admin cambio = new Info_paciente_pago_admin();         
            cambio.setVisible(true);
            Info_paciente_pago_admin.docuPaciente.setText(docuPaciente.getText());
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

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            //Todos los datos
            FileWriter salvar = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\dias_total.txt", true);
                String documento  = docuPaciente.getText();
                
                salvar.write(documento + "\n");
                salvar.write(Long.toString(dias) + "\n");
                salvar.write(cotizarTxt.getText() + "\n");
            
            salvar.close();

            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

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
            java.util.logging.Logger.getLogger(Info_paciente_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_Admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JTextField cotizarTxt;
    private javax.swing.JButton cotizarbttn;
    public static javax.swing.JLabel docuPaciente;
    public static javax.swing.JLabel docuPaciente1;
    private com.toedter.calendar.JDateChooser fechaAlta;
    private javax.swing.JTextField fechaEntrada;
    private javax.swing.JButton guardarbttn;
    private javax.swing.JPanel infoPago;
    private javax.swing.JLabel infotxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelsignin;
    public static javax.swing.JLabel nombrePaciente;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatosExamen;
    public static javax.swing.JLabel tipoHabitacionPaciente;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
