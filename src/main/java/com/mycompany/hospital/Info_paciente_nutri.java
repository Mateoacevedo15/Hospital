
package com.mycompany.hospital;

import java.awt.Color;
import javax.swing.JOptionPane;
import java.io.*;
import java.util.Scanner;
import javax.swing.table.DefaultTableModel;


public class Info_paciente_nutri extends javax.swing.JFrame {

    DefaultTableModel tablaNutricion = new DefaultTableModel();
    
    public Info_paciente_nutri() {
        initComponents();
        this.setLocationRelativeTo(null);
        String[] titulo = new String[]{"Desayuno", "Almuerzo", "Media tarde", "Comida"};
        tablaNutricion.setColumnIdentifiers(titulo);
        tblDatosNutri.setModel(tablaNutricion);
        examenesTxt.setEditable(false);
        
    }

    void agregar() {
        try {

            tablaNutricion.addRow(new Object[]{          
                desayunoPaciente.getText(), almuerzoPaciente.getText(), mediaTardePaciente.getText(), comidaPaciente.getText()

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el medicamento");
        }
    }
    
    void eliminar() {
        try {
            int fila = tblDatosNutri.getSelectedRow();
            tablaNutricion.removeRow(fila);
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
        pesoTxt = new javax.swing.JLabel();
        alturaTxt = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        desayunoPaciente = new javax.swing.JTextField();
        almuerzoPaciente = new javax.swing.JTextField();
        mediaTardePaciente = new javax.swing.JTextField();
        comidaPaciente = new javax.swing.JTextField();
        agregarbttn = new javax.swing.JButton();
        eliminarbttn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblDatosNutri = new javax.swing.JTable();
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
        jLabel1.setText("Examenes ordenados ");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 60, 190, 40));

        examenesTxt.setColumns(20);
        examenesTxt.setLineWrap(true);
        examenesTxt.setRows(5);
        examenesTxt.setWrapStyleWord(true);
        jScrollPane2.setViewportView(examenesTxt);

        background.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 260, 100));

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

        pesoTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        pesoTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(pesoTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 50, 20));

        alturaTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        alturaTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(alturaTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 180, 50, 20));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Peso");
        background.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, 20));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Altura");
        background.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 50, -1));

        desayunoPaciente.setBackground(new java.awt.Color(255, 255, 255));
        desayunoPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        desayunoPaciente.setForeground(new java.awt.Color(204, 204, 204));
        desayunoPaciente.setText("Desayuno");
        desayunoPaciente.setBorder(null);
        desayunoPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                desayunoPacienteMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                desayunoPacienteMouseClicked(evt);
            }
        });
        desayunoPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                desayunoPacienteActionPerformed(evt);
            }
        });
        background.add(desayunoPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 150, 30));

        almuerzoPaciente.setBackground(new java.awt.Color(255, 255, 255));
        almuerzoPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        almuerzoPaciente.setForeground(new java.awt.Color(204, 204, 204));
        almuerzoPaciente.setText("Almuerzo");
        almuerzoPaciente.setBorder(null);
        almuerzoPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                almuerzoPacienteMousePressed(evt);
            }
        });
        almuerzoPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                almuerzoPacienteActionPerformed(evt);
            }
        });
        background.add(almuerzoPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 250, 140, 30));

        mediaTardePaciente.setBackground(new java.awt.Color(255, 255, 255));
        mediaTardePaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        mediaTardePaciente.setForeground(new java.awt.Color(204, 204, 204));
        mediaTardePaciente.setText("Media tarde");
        mediaTardePaciente.setBorder(null);
        mediaTardePaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                mediaTardePacienteMousePressed(evt);
            }
        });
        mediaTardePaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mediaTardePacienteActionPerformed(evt);
            }
        });
        background.add(mediaTardePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 140, 30));

        comidaPaciente.setBackground(new java.awt.Color(255, 255, 255));
        comidaPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        comidaPaciente.setForeground(new java.awt.Color(204, 204, 204));
        comidaPaciente.setText("Comida");
        comidaPaciente.setBorder(null);
        comidaPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                comidaPacienteMousePressed(evt);
            }
        });
        comidaPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comidaPacienteActionPerformed(evt);
            }
        });
        background.add(comidaPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 250, 140, 30));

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

        tblDatosNutri.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Desayuno", "Almuerzo", "Media tarde", "Comida"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblDatosNutri);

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

        background.add(panelsignin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 70, 50));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo amarillo claro.jpg"))); // NOI18N
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 692, 498));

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

    private void desayunoPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_desayunoPacienteMousePressed
        try {

            if (desayunoPaciente.getText().equals("Desayuno")) {
                desayunoPaciente.setText("");
                desayunoPaciente.setForeground(Color.black);
            }
            if (almuerzoPaciente.getText().isEmpty()) {
                almuerzoPaciente.setText("Almuerzo");
                almuerzoPaciente.setForeground(Color.gray);
            }
            if (mediaTardePaciente.getText().isEmpty()) {
                mediaTardePaciente.setText("Media tarde");
                mediaTardePaciente.setForeground(Color.gray);
            }
            if (comidaPaciente.getText().isEmpty()) {
                comidaPaciente.setText("Comida");
                comidaPaciente.setForeground(Color.gray);
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_desayunoPacienteMousePressed

    private void desayunoPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_desayunoPacienteMouseClicked

    }//GEN-LAST:event_desayunoPacienteMouseClicked

    private void desayunoPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_desayunoPacienteActionPerformed

    }//GEN-LAST:event_desayunoPacienteActionPerformed

    private void almuerzoPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_almuerzoPacienteMousePressed
        try {
            if (desayunoPaciente.getText().isEmpty()) {
                desayunoPaciente.setText("Desayuno");
                desayunoPaciente.setForeground(Color.gray);
            }
            if (almuerzoPaciente.getText().equals("Almuerzo")) {
                almuerzoPaciente.setText("");
                almuerzoPaciente.setForeground(Color.black);
            }
            if (mediaTardePaciente.getText().isEmpty()) {
                mediaTardePaciente.setText("Media tarde");
                mediaTardePaciente.setForeground(Color.gray);
            }
            if (comidaPaciente.getText().isEmpty()) {
                comidaPaciente.setText("Comida");
                comidaPaciente.setForeground(Color.gray);
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_almuerzoPacienteMousePressed

    private void almuerzoPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_almuerzoPacienteActionPerformed

    }//GEN-LAST:event_almuerzoPacienteActionPerformed

    private void mediaTardePacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mediaTardePacienteMousePressed
        try {
            if (desayunoPaciente.getText().isEmpty()) {
                desayunoPaciente.setText("Desayuno");
                desayunoPaciente.setForeground(Color.gray);
            }
            if (almuerzoPaciente.getText().isEmpty()) {
                almuerzoPaciente.setText("Almuerzo");
                almuerzoPaciente.setForeground(Color.gray);
            }
            if (mediaTardePaciente.getText().equals("Media tarde")) {
                mediaTardePaciente.setText("");
                mediaTardePaciente.setForeground(Color.black);
            }
            if (comidaPaciente.getText().isEmpty()) {
                comidaPaciente.setText("Comida");
                comidaPaciente.setForeground(Color.gray);
            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_mediaTardePacienteMousePressed

    private void mediaTardePacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mediaTardePacienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mediaTardePacienteActionPerformed

    private void comidaPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_comidaPacienteMousePressed
        try {
            if (desayunoPaciente.getText().isEmpty()) {
                desayunoPaciente.setText("Desayuno");
                desayunoPaciente.setForeground(Color.gray);
            }
            if (almuerzoPaciente.getText().isEmpty()) {
                almuerzoPaciente.setText("Almuerzo");
                almuerzoPaciente.setForeground(Color.gray);
            }
            if (mediaTardePaciente.getText().isEmpty()) {
                mediaTardePaciente.setText("Media tarde");
                mediaTardePaciente.setForeground(Color.gray);
            }
            if (comidaPaciente.getText().equals("Comida")) {
                comidaPaciente.setText("");
                comidaPaciente.setForeground(Color.black);
            }
            
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_comidaPacienteMousePressed

    private void comidaPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comidaPacienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comidaPacienteActionPerformed

    private void agregarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarbttnActionPerformed
        try {

            if (desayunoPaciente.getText().equals("Comida") || almuerzoPaciente.getText().equals("Almuerzo") || mediaTardePaciente.getText().equals("Media hora") || comidaPaciente.getText().equals("Comida")) {
                JOptionPane.showMessageDialog(null, "Por favor llene todos los campos");
            }
            else{
                agregar();
            }

            desayunoPaciente.setText("Desayuno");
            comidaPaciente.setForeground(Color.gray);

            almuerzoPaciente.setText("Almuerzo");
            almuerzoPaciente.setForeground(Color.gray);

            mediaTardePaciente.setText("Media tarde");
            mediaTardePaciente.setForeground(Color.gray);

            comidaPaciente.setText("Comida");
            comidaPaciente.setForeground(Color.gray);

        } catch (Exception error) {
            comidaPaciente.setText("Comida");
            comidaPaciente.setForeground(Color.gray);

            almuerzoPaciente.setText("Almuerzo");
            almuerzoPaciente.setForeground(Color.gray);

            mediaTardePaciente.setText("Media tarde");
            mediaTardePaciente.setForeground(Color.gray);

            comidaPaciente.setText("Comida");
            comidaPaciente.setForeground(Color.gray);

            JOptionPane.showMessageDialog(null, "Ingrese un formato valido");
        }
    }//GEN-LAST:event_agregarbttnActionPerformed

    private void eliminarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnActionPerformed
        eliminar();
    }//GEN-LAST:event_eliminarbttnActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            //Todos los datos
            FileWriter salvarL = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Nutricion.txt", true);

            
            for (int i = 0; i < this.tblDatosNutri.getRowCount(); i++) {
                salvarL.write(docuPaciente.getText() + "\n");
                salvarL.write(tablaNutricion.getValueAt(i, 0).toString() + "\n");
                salvarL.write(tablaNutricion.getValueAt(i, 1).toString() + "\n");
                salvarL.write(tablaNutricion.getValueAt(i, 2).toString() + "\n");
                salvarL.write(tablaNutricion.getValueAt(i, 3).toString() + "\n");
                
            }
            salvarL.close();

            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String desayuno, almuerzo, mediaTarde, comida, documento;
            documento = docuPaciente.getText();
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Nutricion.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                if (documento.equals(linea.nextLine())) {
                    desayuno = linea.nextLine();
                    almuerzo = linea.nextLine();
                    mediaTarde = linea.nextLine();
                    comida = linea.nextLine();

                    tablaNutricion.addRow(new Object[]{desayuno, almuerzo, mediaTarde, comida});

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
            java.util.logging.Logger.getLogger(Info_paciente_nutri.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_nutri.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_nutri.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Info_paciente_nutri.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Info_paciente_nutri().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregarbttn;
    public static javax.swing.JTextField almuerzoPaciente;
    public static javax.swing.JLabel alturaTxt;
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarDocbtton;
    private javax.swing.JButton cargarbtton;
    public static javax.swing.JTextField comidaPaciente;
    public static javax.swing.JTextField desayunoPaciente;
    public static javax.swing.JLabel docuPaciente;
    private javax.swing.JButton eliminarbttn;
    private javax.swing.JTextArea examenesTxt;
    private javax.swing.JButton guardarbttn;
    public static javax.swing.JTextField horaExamen;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel labelsignin;
    public static javax.swing.JTextField mediaTardePaciente;
    public static javax.swing.JLabel nombrePaciente;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JPanel panelsignin;
    public static javax.swing.JLabel pesoTxt;
    public static javax.swing.JLabel recibirTxt;
    private javax.swing.JTable tblDatosNutri;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
