/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */
package com.iub.zapateria.gui;

import com.iub.zapateria.bd.DataBase;
import com.iub.zapateria.entidades.Bodega;
import com.iub.zapateria.entidades.LoteMateriaPrima;
import com.iub.zapateria.entidades.MateriaPrima;
import com.iub.zapateria.util.Utilidades;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz gráfica para registrar y consultar: LoteMateriaPrima.
 *
 * @author IUB Software Incorporated
 */
public class FrameLoteMateriaPrima extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameLoteMateriaPrima.class.getName());

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Código de lote", "Materia prima", "Bodega", "Fecha de ingreso", "Cantidad"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    /**
     * Creates new form FrameLoteMateriaPrima
     */
    public FrameLoteMateriaPrima() {
        initComponents();
        setLocationRelativeTo(null);
        tblDatos.setModel(modeloTabla);
        actualizarListas();
        limpiarCampos();
        // Cada vez que la ventana se activa se recargan las listas desplegables y la tabla
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                actualizarListas();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblCodigoLote = new javax.swing.JLabel();
        txtCodigoLote = new javax.swing.JTextField();
        lblMateriaPrima = new javax.swing.JLabel();
        cmbMateriaPrima = new javax.swing.JComboBox();
        lblBodega = new javax.swing.JLabel();
        cmbBodega = new javax.swing.JComboBox();
        lblFechaIngreso = new javax.swing.JLabel();
        txtFechaIngreso = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lotes de materia prima");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setText("Lotes de materia prima");

        lblCodigoLote.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCodigoLote.setText("Código de lote:");

        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMateriaPrima.setText("Materia prima:");

        lblBodega.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBodega.setText("Bodega:");

        lblFechaIngreso.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaIngreso.setText("Fecha de ingreso:");

        txtFechaIngreso.setToolTipText("Formato AAAA-MM-DD");

        lblCantidad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCantidad.setText("Cantidad:");

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnActualizar.setText("Actualizar listas");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        jScrollPane1.setViewportView(tblDatos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCodigoLote, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(txtCodigoLote, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(cmbMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(cmbBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblFechaIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(txtFechaIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE))
                    .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(15, 15, 15)
                    .addComponent(lblTitulo)
                    .addGap(15, 15, 15)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCodigoLote)
                        .addComponent(txtCodigoLote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblMateriaPrima)
                        .addComponent(cmbMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblBodega)
                        .addComponent(cmbBodega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblFechaIngreso)
                        .addComponent(txtFechaIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCantidad)
                        .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(15, 15, 15)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(15, 15, 15)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            String codigoLote = Utilidades.texto(txtCodigoLote, "Código de lote", true);
            MateriaPrima materiaPrima = Utilidades.seleccion(cmbMateriaPrima, "Materia prima");
            Bodega bodega = Utilidades.seleccion(cmbBodega, "Bodega");
            String fechaIngreso = Utilidades.fecha(txtFechaIngreso, "Fecha de ingreso", true);
            double cantidad = Utilidades.decimal(txtCantidad, "Cantidad");
            for (LoteMateriaPrima existente : DataBase.listaLotesMateriaPrima) {
                if (existente.getCodigoLote().equalsIgnoreCase(codigoLote)) {
                    throw new IllegalArgumentException("Ya existe un registro con Código de lote " + codigoLote + ".");
                }
            }
            int id = 1;
            for (LoteMateriaPrima existente : DataBase.listaLotesMateriaPrima) {
                id = Math.max(id, existente.getIdLote() + 1);
            }
            LoteMateriaPrima loteMateriaPrima = new LoteMateriaPrima(id, codigoLote, materiaPrima, bodega, fechaIngreso, cantidad);
            DataBase.listaLotesMateriaPrima.add(loteMateriaPrima);
            JOptionPane.showMessageDialog(this, "Registro guardado correctamente (LoteMateriaPrima): " + loteMateriaPrima);
            limpiarCampos();
            cargarTabla();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos inválidos", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblDatos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla.");
            return;
        }
        LoteMateriaPrima seleccionado = DataBase.listaLotesMateriaPrima.get(tblDatos.convertRowIndexToModel(fila));
        if (DataBase.estaReferenciado(seleccionado)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el registro está siendo usado por otra entidad.",
                    "Integridad referencial", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Desea eliminar " + seleccionado + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            DataBase.listaLotesMateriaPrima.remove(seleccionado);
            cargarTabla();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizarListas();
    }//GEN-LAST:event_btnActualizarActionPerformed

    /**
     * Recarga las listas desplegables con los datos del repositorio y la tabla.
     */
    private void actualizarListas() {
        Utilidades.llenarCombo(cmbMateriaPrima, DataBase.listaMateriasPrimas);
        Utilidades.llenarCombo(cmbBodega, DataBase.listaBodegas);
        cargarTabla();
    }

    private void limpiarCampos() {
        txtCodigoLote.setText("");
        cmbMateriaPrima.setSelectedIndex(-1);
        cmbBodega.setSelectedIndex(-1);
        txtFechaIngreso.setText(LocalDate.now().toString());
        txtCantidad.setText("");
        txtCodigoLote.requestFocus();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (LoteMateriaPrima x : DataBase.listaLotesMateriaPrima) {
            modeloTabla.addRow(new Object[]{
                x.getIdLote(),
                Utilidades.celda(x.getCodigoLote()),
                Utilidades.celda(x.getMateriaPrima()),
                Utilidades.celda(x.getBodega()),
                Utilidades.celda(x.getFechaIngreso()),
                Utilidades.celda(x.getCantidad())
            });
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrameLoteMateriaPrima().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox cmbBodega;
    private javax.swing.JComboBox cmbMateriaPrima;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBodega;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCodigoLote;
    private javax.swing.JLabel lblFechaIngreso;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigoLote;
    private javax.swing.JTextField txtFechaIngreso;
    // End of variables declaration//GEN-END:variables
}
