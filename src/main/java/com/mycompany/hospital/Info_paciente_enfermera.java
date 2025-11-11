
package com.mycompany.hospital;

import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Scanner;

/**
 *
 * @author Mateo Acevedo
 */
public class Info_paciente_enfermera extends javax.swing.JFrame {

    DefaultTableModel tablaEnfermera = new DefaultTableModel();

    public Info_paciente_enfermera() {
        try {
            initComponents();            
            this.setLocationRelativeTo(null);
            String[] titulo = new String[]{"Medicamento", "Cantidad", "Fecha", "Hora"};
            tablaEnfermera.setColumnIdentifiers(titulo);
            tblDatosEnfermera.setModel(tablaEnfermera);
            recomendacionesTxt.setEditable(false);

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error en Info_paciente_enfermera");
        }
    }
    
    
    
    void agregar() {
        try {

            tablaEnfermera.addRow(new Object[]{
                Medicamento.getText(), cantidadMedicamento.getText(), fechaMedicamento.getText(), horaMedicamento.getText()

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el medicamento");
        }
    }
    
    void eliminar() {
        try {
            int fila = tblDatosEnfermera.getSelectedRow();
            tablaEnfermera.removeRow(fila);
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
        jScrollPane1 = new javax.swing.JScrollPane();
        recomendacionesTxt = new javax.swing.JTextArea();
        cargarDocbtton = new javax.swing.JButton();
        nombrePaciente = new javax.swing.JLabel();
        docuPaciente = new javax.swing.JLabel();
        tipoHabitacionPaciente = new javax.swing.JLabel();
        Medicamento = new javax.swing.JTextField();
        cantidadMedicamento = new javax.swing.JTextField();
        fechaMedicamento = new javax.swing.JTextField();
        horaMedicamento = new javax.swing.JTextField();
        agregarbttn = new javax.swing.JButton();
        eliminarbttn = new javax.swing.JButton();
        guardarbttn = new javax.swing.JButton();
        cargarbtton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDatosEnfermera = new javax.swing.JTable();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        info = new javax.swing.JPanel();
        infotxt = new javax.swing.JLabel();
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
        jLabel1.setText("Recomendaciones del doctor");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 60, 190, 40));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        recomendacionesTxt.setColumns(20);
        recomendacionesTxt.setLineWrap(true);
        recomendacionesTxt.setRows(5);
        recomendacionesTxt.setWrapStyleWord(true);
        jScrollPane1.setViewportView(recomendacionesTxt);

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 100, 260, 110));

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

        tipoHabitacionPaciente.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        background.add(tipoHabitacionPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 300, 40));

        Medicamento.setBackground(new java.awt.Color(255, 255, 255));
        Medicamento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        Medicamento.setForeground(new java.awt.Color(204, 204, 204));
        Medicamento.setText("Medicamento");
        Medicamento.setBorder(null);
        Medicamento.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                MedicamentoMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MedicamentoMouseClicked(evt);
            }
        });
        Medicamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MedicamentoActionPerformed(evt);
            }
        });
        background.add(Medicamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 150, 30));

        cantidadMedicamento.setBackground(new java.awt.Color(255, 255, 255));
        cantidadMedicamento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        cantidadMedicamento.setForeground(new java.awt.Color(204, 204, 204));
        cantidadMedicamento.setText("Cantidad");
        cantidadMedicamento.setBorder(null);
        cantidadMedicamento.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                cantidadMedicamentoMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cantidadMedicamentoMouseClicked(evt);
            }
        });
        cantidadMedicamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cantidadMedicamentoActionPerformed(evt);
            }
        });
        background.add(cantidadMedicamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 250, 140, 30));

        fechaMedicamento.setBackground(new java.awt.Color(255, 255, 255));
        fechaMedicamento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        fechaMedicamento.setForeground(new java.awt.Color(204, 204, 204));
        fechaMedicamento.setText("Fecha");
        fechaMedicamento.setBorder(null);
        fechaMedicamento.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                fechaMedicamentoMousePressed(evt);
            }
        });
        fechaMedicamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fechaMedicamentoActionPerformed(evt);
            }
        });
        background.add(fechaMedicamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 250, 140, 30));

        horaMedicamento.setBackground(new java.awt.Color(255, 255, 255));
        horaMedicamento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        horaMedicamento.setForeground(new java.awt.Color(204, 204, 204));
        horaMedicamento.setText("Hora");
        horaMedicamento.setBorder(null);
        horaMedicamento.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                horaMedicamentoMousePressed(evt);
            }
        });
        horaMedicamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                horaMedicamentoActionPerformed(evt);
            }
        });
        background.add(horaMedicamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 250, 140, 30));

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

        tblDatosEnfermera.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Medicamento", "Cantidad", "Fecha", "Hora"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblDatosEnfermera);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 350, 600, 70));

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
                .addGap(15, 15, 15)
                .addComponent(labelsignin)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 70, 50));

        info.setBackground(new java.awt.Color(77, 130, 164));

        infotxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        infotxt.setForeground(new java.awt.Color(255, 255, 255));
        infotxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        infotxt.setText("Dieta paciente");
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, infoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(infotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        background.add(info, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 440, 170, 50));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Fondo_rosado.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 500));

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

    private void MedicamentoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MedicamentoMousePressed
        try {

            if (Medicamento.getText().equals("Medicamento")) {
                Medicamento.setText("");
                Medicamento.setForeground(Color.black);
            }
            if (cantidadMedicamento.getText().isEmpty()) {
                cantidadMedicamento.setText("Cantidad");
                cantidadMedicamento.setForeground(Color.gray);
            }
            if (fechaMedicamento.getText().isEmpty()) {
                fechaMedicamento.setText("Fecha");
                fechaMedicamento.setForeground(Color.gray);
            }
            if (horaMedicamento.getText().isEmpty()) {
                horaMedicamento.setText("Hora");
                horaMedicamento.setForeground(Color.gray);
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_MedicamentoMousePressed

    private void MedicamentoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MedicamentoMouseClicked

    }//GEN-LAST:event_MedicamentoMouseClicked

    private void MedicamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MedicamentoActionPerformed

    }//GEN-LAST:event_MedicamentoActionPerformed

    private void cantidadMedicamentoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cantidadMedicamentoMousePressed
        try{
            if (Medicamento.getText().isEmpty()) {
                Medicamento.setText("Medicamento");
                Medicamento.setForeground(Color.gray);
            }
            if (cantidadMedicamento.getText().equals("Cantidad")) {
                cantidadMedicamento.setText("");
                cantidadMedicamento.setForeground(Color.black);        
            }
            if (fechaMedicamento.getText().isEmpty()) {
                fechaMedicamento.setText("Fecha");
                fechaMedicamento.setForeground(Color.gray);
            }
            if (horaMedicamento.getText().isEmpty()) {
                horaMedicamento.setText("Hora");
                horaMedicamento.setForeground(Color.gray);
            }

        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_cantidadMedicamentoMousePressed

    private void cantidadMedicamentoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cantidadMedicamentoMouseClicked

    }//GEN-LAST:event_cantidadMedicamentoMouseClicked

    private void cantidadMedicamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cantidadMedicamentoActionPerformed

    }//GEN-LAST:event_cantidadMedicamentoActionPerformed

    private void horaMedicamentoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_horaMedicamentoMousePressed
        try {

            if (Medicamento.getText().isEmpty()) {
                Medicamento.setText("Medicamento");
                Medicamento.setForeground(Color.gray);                
            }
            if (cantidadMedicamento.getText().isEmpty()) {
                cantidadMedicamento.setText("Cantidad");
                cantidadMedicamento.setForeground(Color.gray);
            }
            if (fechaMedicamento.getText().isEmpty()) {
                fechaMedicamento.setText("Fecha");
                fechaMedicamento.setForeground(Color.gray);
            }
            if (horaMedicamento.getText().equals("Hora")) {
                horaMedicamento.setText("");
                horaMedicamento.setForeground(Color.black);
            }
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }

    }//GEN-LAST:event_horaMedicamentoMousePressed

    private void horaMedicamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_horaMedicamentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_horaMedicamentoActionPerformed

    private void fechaMedicamentoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fechaMedicamentoMousePressed
         try {
            if (Medicamento.getText().isEmpty()) {
                Medicamento.setText("Medicamento");
                Medicamento.setForeground(Color.gray);                
            }
            if (cantidadMedicamento.getText().isEmpty()) {
                cantidadMedicamento.setText("Cantidad");
                cantidadMedicamento.setForeground(Color.gray);
            }
            if (fechaMedicamento.getText().equals("Fecha")) {
                fechaMedicamento.setText("");
                fechaMedicamento.setForeground(Color.black);
            }
            if (horaMedicamento.getText().isEmpty()) {
                horaMedicamento.setText("Hora");
                horaMedicamento.setForeground(Color.gray);
            }
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_fechaMedicamentoMousePressed

    private void fechaMedicamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fechaMedicamentoActionPerformed
           
    }//GEN-LAST:event_fechaMedicamentoActionPerformed

    private void agregarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarbttnActionPerformed
        try {

            if (Medicamento.getText().equals("Medicamento") || cantidadMedicamento.getText().equals("Cantidad") || fechaMedicamento.getText().equals("Fecha")
                    || horaMedicamento.getText().equals("Hora")) {
                JOptionPane.showMessageDialog(null, "Por favor llene todos los campos");
            }
            else{
                agregar();
            }

            Medicamento.setText("Medicamento");
            Medicamento.setForeground(Color.gray);

            cantidadMedicamento.setText("Cantidad");
            cantidadMedicamento.setForeground(Color.gray);

            fechaMedicamento.setText("Fecha");
            fechaMedicamento.setForeground(Color.gray);

            horaMedicamento.setText("Hora");
            horaMedicamento.setForeground(Color.gray);

        } catch (Exception error) {
            Medicamento.setText("Medicamento");
            Medicamento.setForeground(Color.gray);

            cantidadMedicamento.setText("Cantidad");
            cantidadMedicamento.setForeground(Color.gray);

            fechaMedicamento.setText("Fecha");
            fechaMedicamento.setForeground(Color.gray);

            horaMedicamento.setText("Hora");
            horaMedicamento.setForeground(Color.gray);

            JOptionPane.showMessageDialog(null, "Ingrese un formato valido");
        }
    }//GEN-LAST:event_agregarbttnActionPerformed

    private void eliminarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnActionPerformed
        eliminar();
    }//GEN-LAST:event_eliminarbttnActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            //Todos los datos
            FileWriter salvarE = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\medicamentos.txt", true);
            
            
            
            
            for (int i = 0; i < this.tblDatosEnfermera.getRowCount(); i++) {
                salvarE.write(docuPaciente.getText() + "\n");
                salvarE.write(tablaEnfermera.getValueAt(i, 0).toString() + "\n");
                salvarE.write(tablaEnfermera.getValueAt(i, 1).toString() + "\n");
                salvarE.write(tablaEnfermera.getValueAt(i, 2).toString() + "\n");
                salvarE.write(tablaEnfermera.getValueAt(i, 3).toString() + "\n");
                
            }
            salvarE.close();
            
            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String medicamento, cantidadMedicamento, fechaMedicamento, horaMedicamento, documento;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\medicamentos.txt";
            

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    medicamento = linea.nextLine();
                    cantidadMedicamento = linea.nextLine();
                    fechaMedicamento = linea.nextLine();
                    horaMedicamento = linea.nextLine();

                    tablaEnfermera.addRow(new Object[]{medicamento, cantidadMedicamento, fechaMedicamento, horaMedicamento});

                }
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarbttonActionPerformed

    private void cargarDocbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarDocbttonActionPerformed
        try {
            String documento, recomendacion;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\recomendaciones.txt";
            Scanner linea = null;
            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    recomendacion = linea.nextLine();

                    recomendacionesTxt.setText(recomendacion);
                }
            }
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }
    }//GEN-LAST:event_cargarDocbttonActionPerformed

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

    private void infotxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseClicked
        try {
            
            info_paciente_dieta_enfermera cambio = new info_paciente_dieta_enfermera();         
            cambio.setVisible(true);
            info_paciente_dieta_enfermera.docuPaciente.setText(docuPaciente.getText());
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
            java.util.logging.Logger.getLogger(Info_paciente_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_enfermera.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_enfermera().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JTextField Medicamento;
    private javax.swing.JButton agregarbttn;
    private javax.swing.JPanel background;
    public static javax.swing.JTextField cantidadMedicamento;
    private javax.swing.JButton cargarDocbtton;
    private javax.swing.JButton cargarbtton;
    public static javax.swing.JLabel docuPaciente;
    private javax.swing.JButton eliminarbttn;
    public static javax.swing.JTextField fechaMedicamento;
    private javax.swing.JButton guardarbttn;
    public static javax.swing.JTextField horaMedicamento;
    private javax.swing.JPanel info;
    private javax.swing.JLabel infotxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelsignin;
    public static javax.swing.JLabel nombrePaciente;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel recibirTxt;
    public static javax.swing.JTextArea recomendacionesTxt;
    private javax.swing.JTable tblDatosEnfermera;
    public static javax.swing.JLabel tipoHabitacionPaciente;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
