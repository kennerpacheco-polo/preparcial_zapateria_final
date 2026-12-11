/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */
package com.iub.zapateria.gui;

import com.iub.zapateria.bd.DataBase;
import com.iub.zapateria.entidades.DetalleRecepcion;
import com.iub.zapateria.entidades.MateriaPrima;
import com.iub.zapateria.entidades.RecepcionCompra;
import com.iub.zapateria.util.Utilidades;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz gráfica para registrar y consultar: DetalleRecepcion.
 *
 * @author IUB Software Incorporated
 */
public class FrameDetalleRecepcion extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameDetalleRecepcion.class.getName());

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Recepción", "Materia prima", "Cantidad recibida"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    /**
     * Creates new form FrameDetalleRecepcion
     */
    public FrameDetalleRecepcion() {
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
        lblRecepcionCompra = new javax.swing.JLabel();
        cmbRecepcionCompra = new javax.swing.JComboBox();
        lblMateriaPrima = new javax.swing.JLabel();
        cmbMateriaPrima = new javax.swing.JComboBox();
        lblCantidadRecibida = new javax.swing.JLabel();
        txtCantidadRecibida = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de recepción");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setText("Detalle de recepción");

        lblRecepcionCompra.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblRecepcionCompra.setText("Recepción:");

        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMateriaPrima.setText("Materia prima:");

        lblCantidadRecibida.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCantidadRecibida.setText("Cantidad recibida:");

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
                            .addComponent(lblRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(cmbRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(cmbMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(txtCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                        .addComponent(lblRecepcionCompra)
                        .addComponent(cmbRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblMateriaPrima)
                        .addComponent(cmbMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCantidadRecibida)
                        .addComponent(txtCantidadRecibida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            RecepcionCompra recepcionCompra = Utilidades.seleccion(cmbRecepcionCompra, "Recepción");
            MateriaPrima materiaPrima = Utilidades.seleccion(cmbMateriaPrima, "Materia prima");
            double cantidadRecibida = Utilidades.decimal(txtCantidadRecibida, "Cantidad recibida");
            int id = 1;
            for (DetalleRecepcion existente : DataBase.listaDetallesRecepcion) {
                id = Math.max(id, existente.getIdDetalleRecepcion() + 1);
            }
            DetalleRecepcion detalleRecepcion = new DetalleRecepcion(id, recepcionCompra, materiaPrima, cantidadRecibida);
            DataBase.listaDetallesRecepcion.add(detalleRecepcion);
            // La mercancía recibida aumenta el stock de la materia prima
            materiaPrima.setStock(materiaPrima.getStock() + cantidadRecibida);
            JOptionPane.showMessageDialog(this, "Registro guardado correctamente (DetalleRecepcion): " + detalleRecepcion + "." + " Stock de " + materiaPrima.getNombre() + ": " + materiaPrima.getStock());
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
        DetalleRecepcion seleccionado = DataBase.listaDetallesRecepcion.get(tblDatos.convertRowIndexToModel(fila));
        if (DataBase.estaReferenciado(seleccionado)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el registro está siendo usado por otra entidad.",
                    "Integridad referencial", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Desea eliminar " + seleccionado + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            DataBase.listaDetallesRecepcion.remove(seleccionado);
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
        Utilidades.llenarCombo(cmbRecepcionCompra, DataBase.listaRecepcionesCompra);
        Utilidades.llenarCombo(cmbMateriaPrima, DataBase.listaMateriasPrimas);
        cargarTabla();
    }

    private void limpiarCampos() {
        cmbRecepcionCompra.setSelectedIndex(-1);
        cmbMateriaPrima.setSelectedIndex(-1);
        txtCantidadRecibida.setText("");
        cmbRecepcionCompra.requestFocus();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (DetalleRecepcion x : DataBase.listaDetallesRecepcion) {
            modeloTabla.addRow(new Object[]{
                x.getIdDetalleRecepcion(),
                Utilidades.celda(x.getRecepcionCompra()),
                Utilidades.celda(x.getMateriaPrima()),
                Utilidades.celda(x.getCantidadRecibida())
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
        java.awt.EventQueue.invokeLater(() -> new FrameDetalleRecepcion().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox cmbMateriaPrima;
    private javax.swing.JComboBox cmbRecepcionCompra;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCantidadRecibida;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JLabel lblRecepcionCompra;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTextField txtCantidadRecibida;
    // End of variables declaration//GEN-END:variables
}
