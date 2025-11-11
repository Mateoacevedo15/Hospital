/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.hospital;

import java.awt.Color;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Mateo Acevedo
 */
public class PacientesFrame extends javax.swing.JFrame {

    DefaultTableModel tabla = new DefaultTableModel();

    public PacientesFrame() {
        try {
            initComponents();
            this.setLocationRelativeTo(null);
            String[] titulo = new String[]{"Documento ID", "Nombre", "Apellido", "Motivo de consulta", "Hospitalización", "Habitacion", "Peso", "Altura"};
            tabla.setColumnIdentifiers(titulo);
            tblDatos.setModel(tabla);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error en Pacientes Frame");
        }
    }

    void agregar() {
        try {

            tabla.addRow(new Object[]{
                documentoID.getText(), nombrePacientetxt.getText(), apellidoPaciente.getText(), movConsulta.getText(), cb_hosp.getSelectedItem(), tipoHabitacion.getText(), pesoPaciente.getText(), alturaPaciente.getText()

            });
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error agregando el paciente");
        }
    }

    void eliminar() {
        try {
            int fila = tblDatos.getSelectedRow();
            tabla.removeRow(fila);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error eliminando el paciente");
        }
    }

    void actualizar() {
        try {
            int fila = tblDatos.getSelectedRow();
            tabla.setValueAt(documentoID.getText(), fila, 0);
            tabla.setValueAt(nombrePacientetxt.getText(), fila, 1);
            tabla.setValueAt(apellidoPaciente.getText(), fila, 2);
            tabla.setValueAt(movConsulta.getText(), fila, 3);
            tabla.setValueAt(cb_hosp.getSelectedItem(), fila, 4);
            tabla.setValueAt(tipoHabitacion.getText(), fila, 5);
            tabla.setValueAt(pesoPaciente.getText(), fila, 6);
            tabla.setValueAt(alturaPaciente.getText(), fila, 7);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error actualizando");
        }
    }

    void limpiar_tabla() {
        try {
            int filas = tabla.getRowCount();
            for (int i = 0; i < filas; i++) {
                tabla.removeRow(0);
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error limpiando la tabla");
        }
    }

    void informacion() {
        try {
            int fila_select = -1;
            fila_select = tblDatos.getRowCount();

            if (fila_select == -1) {
                JOptionPane.showMessageDialog(null, "Seleccione un paciente");
            } else {

            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "No se ha podido cargar la información del paciente");
        }

    }
    
    void mouseData() {
        try {
            documentoID.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 0) + "");
            documentoID.setForeground(Color.black);
            
            nombrePacientetxt.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 1) + "");
            nombrePacientetxt.setForeground(Color.black);
            
            apellidoPaciente.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 2) + "");
            apellidoPaciente.setForeground(Color.black);
            
            movConsulta.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 3) + "");
            movConsulta.setForeground(Color.black);
            
            if (tabla.getValueAt(tblDatos.getSelectedRow(), 4).equals("Si")) {
                cb_hosp.setSelectedIndex(0);
            } else {
                cb_hosp.setSelectedIndex(1);
            }
            
            tipoHabitacion.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 5) + "");
            tipoHabitacion.setForeground(Color.black);
                    
            pesoPaciente.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 6) + "");
            pesoPaciente.setForeground(Color.black);
                    
            alturaPaciente.setText(tabla.getValueAt(tblDatos.getSelectedRow(), 7) + "");
            alturaPaciente.setForeground(Color.black);

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "No se ha podido cargar la información del paciente a los campos de texto" + error);
        }

    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        nombrecorp = new javax.swing.JLabel();
        recibirTxt = new javax.swing.JLabel();
        recibirTxt2 = new javax.swing.JLabel();
        pacienteslabel = new javax.swing.JLabel();
        documentoID = new javax.swing.JTextField();
        pesoPaciente = new javax.swing.JTextField();
        alturaPaciente = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cb_hosp = new javax.swing.JComboBox<>();
        nombrePacientetxt = new javax.swing.JTextField();
        apellidoPaciente = new javax.swing.JTextField();
        movConsulta = new javax.swing.JTextField();
        tipoHabitacion = new javax.swing.JTextField();
        agregarbttn = new javax.swing.JButton();
        eliminarbttn = new javax.swing.JButton();
        actualizarbttn = new javax.swing.JButton();
        limpiarbtton = new javax.swing.JButton();
        guardarbttn = new javax.swing.JButton();
        cargarbtton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        panelsignin = new javax.swing.JPanel();
        labelsignin = new javax.swing.JLabel();
        info = new javax.swing.JPanel();
        infotxt = new javax.swing.JLabel();
        panelsignin1 = new javax.swing.JPanel();
        labelsignin1 = new javax.swing.JLabel();
        wallpaper = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setBackground(new java.awt.Color(255, 255, 255));
        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nombrecorp.setBackground(new java.awt.Color(0, 0, 0));
        nombrecorp.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        nombrecorp.setForeground(new java.awt.Color(0, 0, 0));
        nombrecorp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/favicon.png"))); // NOI18N
        nombrecorp.setText("Hospital Baraux");
        background.add(nombrecorp, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 250, 30));

        recibirTxt.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 220, 40));

        recibirTxt2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        recibirTxt2.setForeground(new java.awt.Color(0, 0, 0));
        background.add(recibirTxt2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 170, 40));

        pacienteslabel.setBackground(new java.awt.Color(255, 255, 255));
        pacienteslabel.setFont(new java.awt.Font("Roboto Light", 1, 24)); // NOI18N
        pacienteslabel.setForeground(new java.awt.Color(0, 0, 0));
        pacienteslabel.setText("Pacientes");
        background.add(pacienteslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 60, 120, 40));

        documentoID.setBackground(new java.awt.Color(255, 255, 255));
        documentoID.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        documentoID.setForeground(new java.awt.Color(204, 204, 204));
        documentoID.setText("Documento ID");
        documentoID.setBorder(null);
        documentoID.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                documentoIDMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                documentoIDMouseClicked(evt);
            }
        });
        documentoID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                documentoIDActionPerformed(evt);
            }
        });
        background.add(documentoID, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 170, 30));

        pesoPaciente.setBackground(new java.awt.Color(255, 255, 255));
        pesoPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        pesoPaciente.setForeground(new java.awt.Color(204, 204, 204));
        pesoPaciente.setText("Peso");
        pesoPaciente.setBorder(null);
        pesoPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pesoPacienteMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pesoPacienteMouseClicked(evt);
            }
        });
        pesoPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesoPacienteActionPerformed(evt);
            }
        });
        background.add(pesoPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 120, 170, 30));

        alturaPaciente.setBackground(new java.awt.Color(255, 255, 255));
        alturaPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        alturaPaciente.setForeground(new java.awt.Color(204, 204, 204));
        alturaPaciente.setText("Altura");
        alturaPaciente.setBorder(null);
        alturaPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                alturaPacienteMousePressed(evt);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                alturaPacienteMouseClicked(evt);
            }
        });
        alturaPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alturaPacienteActionPerformed(evt);
            }
        });
        background.add(alturaPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 120, 170, 30));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Hospitalización");
        background.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 120, -1, 20));

        cb_hosp.setBackground(new java.awt.Color(255, 255, 255));
        cb_hosp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Si", "No" }));
        background.add(cb_hosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 120, -1, -1));

        nombrePacientetxt.setBackground(new java.awt.Color(255, 255, 255));
        nombrePacientetxt.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        nombrePacientetxt.setForeground(new java.awt.Color(204, 204, 204));
        nombrePacientetxt.setText("Nombre");
        nombrePacientetxt.setBorder(null);
        nombrePacientetxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                nombrePacientetxtMousePressed(evt);
            }
        });
        nombrePacientetxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombrePacientetxtActionPerformed(evt);
            }
        });
        background.add(nombrePacientetxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, 170, 30));

        apellidoPaciente.setBackground(new java.awt.Color(255, 255, 255));
        apellidoPaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        apellidoPaciente.setForeground(new java.awt.Color(204, 204, 204));
        apellidoPaciente.setText("Apellido");
        apellidoPaciente.setBorder(null);
        apellidoPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                apellidoPacienteMousePressed(evt);
            }
        });
        apellidoPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apellidoPacienteActionPerformed(evt);
            }
        });
        background.add(apellidoPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 170, 170, 30));

        movConsulta.setBackground(new java.awt.Color(255, 255, 255));
        movConsulta.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        movConsulta.setForeground(new java.awt.Color(204, 204, 204));
        movConsulta.setText("Motivo consulta");
        movConsulta.setBorder(null);
        movConsulta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                movConsultaMousePressed(evt);
            }
        });
        movConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                movConsultaActionPerformed(evt);
            }
        });
        background.add(movConsulta, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 170, 160, 30));

        tipoHabitacion.setBackground(new java.awt.Color(255, 255, 255));
        tipoHabitacion.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        tipoHabitacion.setForeground(new java.awt.Color(204, 204, 204));
        tipoHabitacion.setText("Tipo de habitación");
        tipoHabitacion.setBorder(null);
        tipoHabitacion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tipoHabitacionMousePressed(evt);
            }
        });
        tipoHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tipoHabitacionActionPerformed(evt);
            }
        });
        background.add(tipoHabitacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 170, 170, 30));

        agregarbttn.setText("Agregar");
        agregarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarbttnActionPerformed(evt);
            }
        });
        background.add(agregarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 340, -1, -1));

        eliminarbttn.setText("Eliminar");
        eliminarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarbttnActionPerformed(evt);
            }
        });
        background.add(eliminarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 340, -1, -1));

        actualizarbttn.setText("Actualizar");
        actualizarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualizarbttnActionPerformed(evt);
            }
        });
        background.add(actualizarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 340, -1, -1));

        limpiarbtton.setText("Limpiar");
        limpiarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarbttonActionPerformed(evt);
            }
        });
        background.add(limpiarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 340, -1, -1));

        guardarbttn.setText("Guardar");
        guardarbttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarbttnActionPerformed(evt);
            }
        });
        background.add(guardarbttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 370, -1, -1));

        cargarbtton.setText("Cargar");
        cargarbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargarbttonActionPerformed(evt);
            }
        });
        background.add(cargarbtton, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 370, -1, -1));

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Documento ID", "Nombre", "Apellido", "Motivo de consulta", "Hospitalización", "Tipo de habitación", "Peso", "Altura"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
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
        if (tblDatos.getColumnModel().getColumnCount() > 0) {
            tblDatos.getColumnModel().getColumn(6).setPreferredWidth(25);
            tblDatos.getColumnModel().getColumn(7).setPreferredWidth(25);
        }

        background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 790, 90));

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
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(labelsignin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelsigninLayout.setVerticalGroup(
            panelsigninLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsigninLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(labelsignin, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            .addGroup(infoLayout.createSequentialGroup()
                .addComponent(infotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        infoLayout.setVerticalGroup(
            infoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, infoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(infotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        background.add(info, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 420, 170, 50));

        panelsignin1.setBackground(new java.awt.Color(77, 130, 164));

        labelsignin1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        labelsignin1.setForeground(new java.awt.Color(255, 255, 255));
        labelsignin1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelsignin1.setText("Regresar");
        labelsignin1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        labelsignin1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                labelsignin1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                labelsignin1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                labelsignin1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout panelsignin1Layout = new javax.swing.GroupLayout(panelsignin1);
        panelsignin1.setLayout(panelsignin1Layout);
        panelsignin1Layout.setHorizontalGroup(
            panelsignin1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelsignin1, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
        );
        panelsignin1Layout.setVerticalGroup(
            panelsignin1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelsignin1, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        background.add(panelsignin1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 420, 70, 50));

        wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo azul claro.jpg"))); // NOI18N
        wallpaper.setText("jLabel1");
        background.add(wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 490));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(background, javax.swing.GroupLayout.PREFERRED_SIZE, 815, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void labelsigninMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseClicked
        try {
            Hospital_form cambio = new Hospital_form();
            cambio.setVisible(true);
            dispose();
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }

    }//GEN-LAST:event_labelsigninMouseClicked

    private void labelsigninMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseExited
        try {
            panelsignin.setBackground(new Color(77, 130, 164));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsigninMouseExited

    private void labelsigninMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsigninMouseEntered
        try {
            panelsignin.setBackground(new Color(222, 233, 239));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsigninMouseEntered

    private void nombrePacientetxtMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nombrePacientetxtMousePressed
       try{
        
        if (recibirTxt.getText().equals("Bienvenido Doctor")) {

            if (documentoID.getText().isEmpty()) {
                documentoID.setText("Documento ID");
                documentoID.setForeground(Color.gray);
            }
            if (nombrePacientetxt.getText().equals("Nombre")) {
                nombrePacientetxt.setText("");
                nombrePacientetxt.setForeground(Color.black);
            }
            if (apellidoPaciente.getText().isEmpty()) {
                apellidoPaciente.setText("Apellido");
                apellidoPaciente.setForeground(Color.gray);
            }
            if (movConsulta.getText().isEmpty()) {
                movConsulta.setText("Motivo consulta");
                movConsulta.setForeground(Color.gray);
            }
            if (tipoHabitacion.getText().isEmpty()) {
                tipoHabitacion.setText("Tipo de habitación");
                tipoHabitacion.setForeground(Color.gray);
            }
            if (pesoPaciente.getText().isEmpty()) {
                pesoPaciente.setText("Peso");
                pesoPaciente.setForeground(Color.gray);
            }
            if (alturaPaciente.getText().isEmpty()) {
                alturaPaciente.setText("Altura");
                alturaPaciente.setForeground(Color.gray);
            }
            
        } else {
            nombrePacientetxt.setEditable(false);
        }
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_nombrePacientetxtMousePressed

    private void nombrePacientetxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombrePacientetxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombrePacientetxtActionPerformed

    private void apellidoPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_apellidoPacienteMousePressed
       try{
        if (recibirTxt.getText().equals("Bienvenido Doctor")) {

            if (documentoID.getText().isEmpty()) {
                documentoID.setText("Documento ID");
                documentoID.setForeground(Color.gray);
            }
            if (nombrePacientetxt.getText().isEmpty()) {
                nombrePacientetxt.setText("Nombre");
                nombrePacientetxt.setForeground(Color.gray);
            }
            if (apellidoPaciente.getText().equals("Apellido")) {
                apellidoPaciente.setText("");
                apellidoPaciente.setForeground(Color.black);
            }
            if (movConsulta.getText().isEmpty()) {
                movConsulta.setText("Motivo consulta");
                movConsulta.setForeground(Color.gray);
            }
            if (tipoHabitacion.getText().isEmpty()) {
                tipoHabitacion.setText("Tipo de habitación");
                tipoHabitacion.setForeground(Color.gray);
            }
            if (pesoPaciente.getText().isEmpty()) {
                pesoPaciente.setText("Peso");
                pesoPaciente.setForeground(Color.gray);
            }
            if (alturaPaciente.getText().isEmpty()) {
                alturaPaciente.setText("Altura");
                alturaPaciente.setForeground(Color.gray);
            }
            
        } else {
            apellidoPaciente.setEditable(false);
        }
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_apellidoPacienteMousePressed

    private void apellidoPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apellidoPacienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_apellidoPacienteActionPerformed

    private void movConsultaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_movConsultaMousePressed
       try{
        if (recibirTxt.getText().equals("Bienvenido Doctor")) {

            if (documentoID.getText().isEmpty()) {
                documentoID.setText("Documento ID");
                documentoID.setForeground(Color.gray);
            }
            if (nombrePacientetxt.getText().isEmpty()) {
                nombrePacientetxt.setText("Nombre");
                nombrePacientetxt.setForeground(Color.gray);
            }
            if (apellidoPaciente.getText().isEmpty()) {
                apellidoPaciente.setText("Apellido");
                apellidoPaciente.setForeground(Color.gray);
            }
            if (movConsulta.getText().equals("Motivo consulta")) {
                movConsulta.setText("");
                movConsulta.setForeground(Color.black);
            }
            if (tipoHabitacion.getText().isEmpty()) {
                tipoHabitacion.setText("Tipo de habitación");
                tipoHabitacion.setForeground(Color.gray);
            }
            if (pesoPaciente.getText().isEmpty()) {
                pesoPaciente.setText("Peso");
                pesoPaciente.setForeground(Color.gray);
            }
            if (alturaPaciente.getText().isEmpty()) {
                alturaPaciente.setText("Altura");
                alturaPaciente.setForeground(Color.gray);
            }
            
        } else {
            movConsulta.setEditable(false);
        }
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_movConsultaMousePressed

    private void movConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_movConsultaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_movConsultaActionPerformed

    private void tipoHabitacionMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tipoHabitacionMousePressed
       try{
        if (recibirTxt.getText().equals("Bienvenido Doctor")) {

            if (documentoID.getText().isEmpty()) {
                documentoID.setText("Documento ID");
                documentoID.setForeground(Color.gray);
            }
            if (nombrePacientetxt.getText().isEmpty()) {
                nombrePacientetxt.setText("Nombre");
                nombrePacientetxt.setForeground(Color.gray);
            }
            if (apellidoPaciente.getText().isEmpty()) {
                apellidoPaciente.setText("Apellido");
                apellidoPaciente.setForeground(Color.gray);
            }
            if (movConsulta.getText().isEmpty()) {
                movConsulta.setText("Motivo consulta");
                movConsulta.setForeground(Color.gray);
            }
            if (tipoHabitacion.getText().equals("Tipo de habitación")) {
                tipoHabitacion.setText("");
                tipoHabitacion.setForeground(Color.black);
            }
            if (pesoPaciente.getText().isEmpty()) {
                pesoPaciente.setText("Peso");
                pesoPaciente.setForeground(Color.gray);
            }
            if (alturaPaciente.getText().isEmpty()) {
                alturaPaciente.setText("Altura");
                alturaPaciente.setForeground(Color.gray);
            }
            
        } else {
            tipoHabitacion.setEditable(false);
        }
       }catch(Exception error){
           JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
       }
    }//GEN-LAST:event_tipoHabitacionMousePressed

    private void tipoHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipoHabitacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tipoHabitacionActionPerformed

    private void agregarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarbttnActionPerformed
        try {

            if (cb_hosp.getSelectedItem().equals("Si")) {
                if (documentoID.getText().equals("Documento ID") || nombrePacientetxt.getText().equals("Nombre") || apellidoPaciente.getText().equals("Apellido")
                        || movConsulta.getText().equals("Motivo Consulta") || tipoHabitacion.getText().equals("Tipo de habitación") || pesoPaciente.getText().equals("Peso") || alturaPaciente.getText().equals("Altura"))  {
                    JOptionPane.showMessageDialog(null, "Por favor llene todos los campos");
                } else {
                    if (Double.parseDouble(documentoID.getText()) > 1000000000 && Double.parseDouble(documentoID.getText()) < 2100000000) {
                        agregar();
                    }
                }
            } else {
                if (documentoID.getText().equals("Documento ID") || nombrePacientetxt.getText().equals("Nombre") || apellidoPaciente.getText().equals("Apellido")
                        || movConsulta.getText().equals("Motivo Consulta") || pesoPaciente.getText().equals("Peso") || alturaPaciente.getText().equals("Altura")) {
                    JOptionPane.showMessageDialog(null, "Por favor llene todos los campos");
                } else {
                    if (Double.parseDouble(documentoID.getText()) > 1000000000 && Double.parseDouble(documentoID.getText()) < 2100000000) {                   
                        tipoHabitacion.setText("N/A");
                        agregar();
                    }
                }
            }

            documentoID.setText("Documento ID");
            documentoID.setForeground(Color.gray);

            nombrePacientetxt.setText("Nombre");
            nombrePacientetxt.setForeground(Color.gray);

            apellidoPaciente.setText("Apellido");
            apellidoPaciente.setForeground(Color.gray);

            movConsulta.setText("Motivo consulta");
            movConsulta.setForeground(Color.gray);

            tipoHabitacion.setText("Tipo de habitación");
            tipoHabitacion.setForeground(Color.gray);
                      
            pesoPaciente.setText("Peso");
            pesoPaciente.setForeground(Color.gray);
                        
            alturaPaciente.setText("Altura");
            alturaPaciente.setForeground(Color.gray);
            

            cb_hosp.setSelectedIndex(0);

        } catch (Exception error) {
            documentoID.setText("Documento ID");
            documentoID.setForeground(Color.gray);

            nombrePacientetxt.setText("Nombre");
            nombrePacientetxt.setForeground(Color.gray);

            apellidoPaciente.setText("Apellido");
            apellidoPaciente.setForeground(Color.gray);

            movConsulta.setText("Motivo consulta");
            movConsulta.setForeground(Color.gray);

            tipoHabitacion.setText("Tipo de habitación");
            tipoHabitacion.setForeground(Color.gray);
            
            pesoPaciente.setText("Peso");
            pesoPaciente.setForeground(Color.gray);
                        
            alturaPaciente.setText("Altura");
            alturaPaciente.setForeground(Color.gray);

            cb_hosp.setSelectedIndex(0);
            JOptionPane.showMessageDialog(null, "Ingrese un formato valido");
        }

    }//GEN-LAST:event_agregarbttnActionPerformed

    private void eliminarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarbttnActionPerformed
        eliminar();
    }//GEN-LAST:event_eliminarbttnActionPerformed

    private void actualizarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizarbttnActionPerformed
        try {
            
        actualizar();
        
        documentoID.setText("Documento ID");
        documentoID.setForeground(Color.gray);

        nombrePacientetxt.setText("Nombre");
        nombrePacientetxt.setForeground(Color.gray);

        apellidoPaciente.setText("Apellido");
        apellidoPaciente.setForeground(Color.gray);

        movConsulta.setText("Motivo consulta");
        movConsulta.setForeground(Color.gray);

        tipoHabitacion.setText("Tipo de habitación");
        tipoHabitacion.setForeground(Color.gray);
            
        pesoPaciente.setText("Peso");
        pesoPaciente.setForeground(Color.gray);
                        
        alturaPaciente.setText("Altura");
        alturaPaciente.setForeground(Color.gray);
        
        cb_hosp.setSelectedIndex(0);
            
        } catch (Exception error) {
             JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
        
    }//GEN-LAST:event_actualizarbttnActionPerformed

    private void limpiarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarbttonActionPerformed
        limpiar_tabla();
    }//GEN-LAST:event_limpiarbttonActionPerformed

    private void guardarbttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarbttnActionPerformed
        try {
            
            //Todos los datos
            FileWriter salvar = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\registro.txt");
            for (int i = 0; i < this.tblDatos.getRowCount(); i++) {
                salvar.write(tabla.getValueAt(i, 0).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 1).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 2).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 3).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 4).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 5).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 6).toString() + "\n");
                salvar.write(tabla.getValueAt(i, 7).toString() + "\n");
            }
            salvar.close();

            FileWriter admin = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\Administracion.txt");
            for (int i = 0; i < this.tblDatos.getRowCount(); i++) {
                if (tabla.getValueAt(i, 4).equals("Si")) {
                    admin.write(tabla.getValueAt(i, 0).toString() + "\n");
                    admin.write(tabla.getValueAt(i, 1).toString() + "\n");
                    admin.write(tabla.getValueAt(i, 2).toString() + "\n");
                    admin.write(tabla.getValueAt(i, 5).toString() + "\n");
                }
            }
            admin.close();
            
            FileWriter adminPago = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\InfoPacientePago.txt");
            for (int i = 0; i < this.tblDatos.getRowCount(); i++) {
                
                    adminPago.write("ID: " + tabla.getValueAt(i, 0).toString() + "\n");
                    adminPago.write(tabla.getValueAt(i, 0).toString() + "\n");
                    adminPago.write(tabla.getValueAt(i, 1).toString() + "\n");
                    adminPago.write(tabla.getValueAt(i, 2).toString() + "\n");
                    adminPago.write(tabla.getValueAt(i, 5).toString() + "\n");
                
            }
            adminPago.close();
            
            //Tabla A
            FileWriter TablaA = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones A.txt");
            for (int f = 0; f < this.tblDatos.getRowCount(); f++) {

                if (tabla.getValueAt(f, 5).equals("A")) {

                    TablaA.write(tabla.getValueAt(f, 0).toString() + "\n");
                    TablaA.write(tabla.getValueAt(f, 1).toString() + "\n");
                    TablaA.write(tabla.getValueAt(f, 2).toString() + "\n");
                    TablaA.write(tabla.getValueAt(f, 5).toString() + "\n");

                }
            }
            TablaA.close();
            
            //Tabla B
            FileWriter TablaB = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones B.txt");
            for (int f = 0; f < this.tblDatos.getRowCount(); f++) {

                if (tabla.getValueAt(f, 5).equals("B")) {

                    TablaB.write(tabla.getValueAt(f, 0).toString() + "\n");
                    TablaB.write(tabla.getValueAt(f, 1).toString() + "\n");
                    TablaB.write(tabla.getValueAt(f, 2).toString() + "\n");
                    TablaB.write(tabla.getValueAt(f, 5).toString() + "\n");

                }
            }
            TablaB.close();
            
            //Tabla C
            FileWriter TablaC = new FileWriter("C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\habitaciones C.txt");
            for (int f = 0; f < this.tblDatos.getRowCount(); f++) {

                if (tabla.getValueAt(f, 5).equals("C")) {

                    TablaC.write(tabla.getValueAt(f, 0).toString() + "\n");
                    TablaC.write(tabla.getValueAt(f, 1).toString() + "\n");
                    TablaC.write(tabla.getValueAt(f, 2).toString() + "\n");
                    TablaC.write(tabla.getValueAt(f, 5).toString() + "\n");

                }
            }
            TablaC.close();
            
            JOptionPane.showMessageDialog(null, "Datos guardados");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al subir el archivo: " + error);
        }
    }//GEN-LAST:event_guardarbttnActionPerformed

    private void cargarbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarbttonActionPerformed
        try {
            String documentoID, nombre, apellido, movConsulta, cb_hosp, habitacion, peso, altura;
            String ruta = "C:\\Users\\Mateo Acevedo\\OneDrive\\Imágenes\\Documentos\\NetBeansProjects\\Hospital\\registro.txt";

            Scanner linea = null;

            File doc_leer = new File(ruta);

            linea = new Scanner(doc_leer);
            while (linea.hasNextLine()) {
                documentoID = linea.nextLine();
                nombre = linea.nextLine();
                apellido = linea.nextLine();
                movConsulta = linea.nextLine();
                cb_hosp = linea.nextLine();
                habitacion = linea.nextLine();
                peso = linea.nextLine();
                altura = linea.nextLine();

                tabla.addRow(new Object[]{documentoID, nombre, apellido, movConsulta, cb_hosp, habitacion, peso, altura});

            }

        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al leer el archivo: " + error);
        }

    }//GEN-LAST:event_cargarbttonActionPerformed

    //Nombre Paciente
    private void infotxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_infotxtMouseClicked
        try {
            String rol = recibirTxt.getText();
            
            Object docuPaciente = "";
            Object nombrePaciente = "";
            Object apellidoPaciente = "";
            Object movConsultaPaciente = "";
            Object tipoHabitacionPaciente = "";
            Object pesoPaciente = "";
            Object alturaPaciente = "";

            docuPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 0);
            nombrePaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 1);
            apellidoPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 2);
            movConsultaPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 3);
            tipoHabitacionPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 5);
            pesoPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 6);
            alturaPaciente = tabla.getValueAt(tblDatos.getSelectedRow(), 7);
            
            String cadena = recibirTxt.getText();
            String subcadena = "Doctor";
            String subcadenaE = "Enfermera";
            String subcadenaL  = "Laboratorista";
            String subcadenaN = "Nutricionista";
            

            if (cadena.contains(subcadena)) {
                

                Info_paciente_doc cambio = new Info_paciente_doc();
                Info_paciente_doc.nombrePaciente.setText("Paciente " + nombrePaciente + " " + apellidoPaciente);
                Info_paciente_doc.docuPaciente.setText("ID: " + docuPaciente);
                Info_paciente_doc.movConsultaPaciente.setText("" + movConsultaPaciente);
                Info_paciente_doc.recibirTxt.setText(rol);
                cambio.setVisible(true);
                dispose();
            } else if (cadena.contains(subcadenaE)) {
                Info_paciente_enfermera cambio2 = new Info_paciente_enfermera();
                Info_paciente_enfermera.nombrePaciente.setText("Paciente " + nombrePaciente + " " + apellidoPaciente);
                Info_paciente_enfermera.docuPaciente.setText("ID: " + docuPaciente);
                Info_paciente_enfermera.tipoHabitacionPaciente.setText("Habitación: " + tipoHabitacionPaciente);
                Info_paciente_enfermera.recibirTxt.setText(rol);
                        
                cambio2.setVisible(true);
                dispose();
            }else if (cadena.contains(subcadenaL)){
                Info_paciente_lab cambio3 = new Info_paciente_lab();
                Info_paciente_lab.nombrePaciente.setText("Paciente " + nombrePaciente + " " + apellidoPaciente);
                Info_paciente_lab.docuPaciente.setText("ID: " + docuPaciente);
                Info_paciente_lab.recibirTxt.setText(rol);
                
                cambio3.setVisible(true);
                dispose();              
            }else if (cadena.contains(subcadenaN)){
                Info_paciente_nutri cambio4 = new Info_paciente_nutri();
                Info_paciente_nutri.nombrePaciente.setText("Paciente " + nombrePaciente + " " + apellidoPaciente);
                Info_paciente_nutri.docuPaciente.setText("ID: " + docuPaciente);
                Info_paciente_nutri.recibirTxt.setText(rol);
                Info_paciente_nutri.pesoTxt.setText("" + pesoPaciente);
                Info_paciente_nutri.alturaTxt.setText("" + alturaPaciente);
                
                cambio4.setVisible(true);
                dispose();            
            }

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

    private void documentoIDMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_documentoIDMousePressed
        try{
        if (recibirTxt.getText().equals("Bienvenido Doctor")) {

            if (documentoID.getText().equals("Documento ID")) {
                documentoID.setText("");
                documentoID.setForeground(Color.black);
            }
            if (nombrePacientetxt.getText().isEmpty()) {
                nombrePacientetxt.setText("Nombre");
                nombrePacientetxt.setForeground(Color.gray);
            }
            if (apellidoPaciente.getText().isEmpty()) {
                apellidoPaciente.setText("Apellido");
                apellidoPaciente.setForeground(Color.gray);
            }
            if (movConsulta.getText().isEmpty()) {
                movConsulta.setText("Motivo consulta");
                movConsulta.setForeground(Color.gray);
            }
            if (tipoHabitacion.getText().isEmpty()) {
                tipoHabitacion.setText("Tipo de habitación");
                tipoHabitacion.setForeground(Color.black);
            }
            if (pesoPaciente.getText().isEmpty()) {
                pesoPaciente.setText("Peso");
                pesoPaciente.setForeground(Color.gray);
            }
            if (alturaPaciente.getText().isEmpty()) {
                alturaPaciente.setText("Altura");
                alturaPaciente.setForeground(Color.gray);
            }
            
        } else {
            documentoID.setEditable(false);
        }
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }


    }//GEN-LAST:event_documentoIDMousePressed

    private void documentoIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_documentoIDActionPerformed

    }//GEN-LAST:event_documentoIDActionPerformed

    private void documentoIDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_documentoIDMouseClicked

    }//GEN-LAST:event_documentoIDMouseClicked

    private void pesoPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesoPacienteMousePressed
        try {
            if (recibirTxt.getText().equals("Bienvenido Doctor")) {

                if (documentoID.getText().isEmpty()) {
                    documentoID.setText("Documento ID");
                    documentoID.setForeground(Color.gray);
                }
                if (nombrePacientetxt.getText().isEmpty()) {
                    nombrePacientetxt.setText("Nombre");
                    nombrePacientetxt.setForeground(Color.gray);
                }
                if (apellidoPaciente.getText().isEmpty()) {
                    apellidoPaciente.setText("Apellido");
                    apellidoPaciente.setForeground(Color.gray);
                }
                if (movConsulta.getText().isEmpty()) {
                    movConsulta.setText("Motivo consulta");
                    movConsulta.setForeground(Color.gray);
                }
                if (tipoHabitacion.getText().isEmpty()) {
                    tipoHabitacion.setText("Tipo de habitación");
                    tipoHabitacion.setForeground(Color.gray);
                }
                if (pesoPaciente.getText().equals("Peso")) {
                    pesoPaciente.setText("");
                    pesoPaciente.setForeground(Color.black);
                }
                if (alturaPaciente.getText().isEmpty()) {
                    alturaPaciente.setText("Altura");
                    alturaPaciente.setForeground(Color.gray);
                }

            } else {
                pesoPaciente.setEditable(false);
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_pesoPacienteMousePressed

    private void pesoPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesoPacienteMouseClicked

    }//GEN-LAST:event_pesoPacienteMouseClicked

    private void pesoPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesoPacienteActionPerformed

    }//GEN-LAST:event_pesoPacienteActionPerformed

    private void alturaPacienteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_alturaPacienteMousePressed
        try {
            if (recibirTxt.getText().equals("Bienvenido Doctor")) {

                if (documentoID.getText().isEmpty()) {
                    documentoID.setText("Documento ID");
                    documentoID.setForeground(Color.gray);
                }
                if (nombrePacientetxt.getText().isEmpty()) {
                    nombrePacientetxt.setText("Nombre");
                    nombrePacientetxt.setForeground(Color.gray);
                }
                if (apellidoPaciente.getText().isEmpty()) {
                    apellidoPaciente.setText("Apellido");
                    apellidoPaciente.setForeground(Color.gray);
                }
                if (movConsulta.getText().isEmpty()) {
                    movConsulta.setText("Motivo consulta");
                    movConsulta.setForeground(Color.gray);
                }
                if (tipoHabitacion.getText().isEmpty()) {
                    tipoHabitacion.setText("Tipo de habitación");
                    tipoHabitacion.setForeground(Color.gray);
                }
                if (pesoPaciente.getText().isEmpty()) {
                    pesoPaciente.setText("Peso");
                    pesoPaciente.setForeground(Color.gray);
                }
                if (alturaPaciente.getText().equals("Altura")) {
                    alturaPaciente.setText("");
                    alturaPaciente.setForeground(Color.black);
                }

            } else {
                alturaPaciente.setEditable(false);
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error desconocido");
        }
    }//GEN-LAST:event_alturaPacienteMousePressed

    private void alturaPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_alturaPacienteMouseClicked

    }//GEN-LAST:event_alturaPacienteMouseClicked

    private void alturaPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alturaPacienteActionPerformed

    }//GEN-LAST:event_alturaPacienteActionPerformed

    private void tblDatosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDatosMouseClicked
        mouseData();
    }//GEN-LAST:event_tblDatosMouseClicked

    private void labelsignin1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseClicked
        try {
            String rol = recibirTxt.getText();

            PacientesAdmin cambio = new PacientesAdmin();
            PacientesAdmin.recibirTxt.setText(rol);
            cambio.setVisible(true);
            dispose();
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsignin1MouseClicked

    private void labelsignin1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseEntered
        try {
            panelsignin.setBackground(new Color(222, 233, 239));
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error desconocido");
        }
    }//GEN-LAST:event_labelsignin1MouseEntered

    private void labelsignin1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelsignin1MouseExited
        try {
            panelsignin.setBackground(new Color(77, 130, 164));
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
            java.util.logging.Logger.getLogger(PacientesFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PacientesFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PacientesFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PacientesFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PacientesFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton actualizarbttn;
    private javax.swing.JButton agregarbttn;
    public static javax.swing.JTextField alturaPaciente;
    public static javax.swing.JTextField apellidoPaciente;
    private javax.swing.JPanel background;
    private javax.swing.JButton cargarbtton;
    private javax.swing.JComboBox<String> cb_hosp;
    public static javax.swing.JTextField documentoID;
    private javax.swing.JButton eliminarbttn;
    private javax.swing.JButton guardarbttn;
    private javax.swing.JPanel info;
    private javax.swing.JLabel infotxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelsignin;
    private javax.swing.JLabel labelsignin1;
    private javax.swing.JButton limpiarbtton;
    public static javax.swing.JTextField movConsulta;
    public static javax.swing.JTextField nombrePacientetxt;
    private javax.swing.JLabel nombrecorp;
    private javax.swing.JLabel pacienteslabel;
    private javax.swing.JPanel panelsignin;
    private javax.swing.JPanel panelsignin1;
    public static javax.swing.JTextField pesoPaciente;
    public static javax.swing.JLabel recibirTxt;
    public static javax.swing.JLabel recibirTxt2;
    private javax.swing.JTable tblDatos;
    public static javax.swing.JTextField tipoHabitacion;
    private javax.swing.JLabel wallpaper;
    // End of variables declaration//GEN-END:variables
}
