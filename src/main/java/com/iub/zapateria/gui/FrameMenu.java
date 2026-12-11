/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */
package com.iub.zapateria.gui;

/**
 * Menú principal: abre la interfaz de cada una de las 41 entidades.
 *
 * @author IUB Software Incorporated
 */
public class FrameMenu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameMenu.class.getName());

    /**
     * Creates new form FrameMenu
     */
    public FrameMenu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblSeccion1 = new javax.swing.JLabel();
        btnTipoDocumento = new javax.swing.JButton();
        btnCategoriaCliente = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        btnDireccionEnvio = new javax.swing.JButton();
        lblSeccion2 = new javax.swing.JLabel();
        btnEstadoPedido = new javax.swing.JButton();
        btnPedido = new javax.swing.JButton();
        btnDetallePedido = new javax.swing.JButton();
        btnFactura = new javax.swing.JButton();
        btnMetodoPago = new javax.swing.JButton();
        btnPago = new javax.swing.JButton();
        btnEstadoDevolucion = new javax.swing.JButton();
        btnDevolucion = new javax.swing.JButton();
        btnNotaCredito = new javax.swing.JButton();
        lblSeccion3 = new javax.swing.JLabel();
        btnSexo = new javax.swing.JButton();
        btnNivelEducativo = new javax.swing.JButton();
        btnAreaEmpresa = new javax.swing.JButton();
        btnCargo = new javax.swing.JButton();
        btnTurno = new javax.swing.JButton();
        btnTrabajador = new javax.swing.JButton();
        btnTipoContrato = new javax.swing.JButton();
        btnContrato = new javax.swing.JButton();
        btnNomina = new javax.swing.JButton();
        lblSeccion4 = new javax.swing.JLabel();
        btnModeloZapato = new javax.swing.JButton();
        btnVarianteZapato = new javax.swing.JButton();
        btnUnidadMedida = new javax.swing.JButton();
        btnMateriaPrima = new javax.swing.JButton();
        btnFichaTecnica = new javax.swing.JButton();
        btnEtapaProduccion = new javax.swing.JButton();
        btnEstadoProduccion = new javax.swing.JButton();
        btnOrdenProduccion = new javax.swing.JButton();
        lblSeccion5 = new javax.swing.JLabel();
        btnProveedor = new javax.swing.JButton();
        btnBodega = new javax.swing.JButton();
        btnEstadoOrdenCompra = new javax.swing.JButton();
        btnOrdenCompra = new javax.swing.JButton();
        btnRecepcionCompra = new javax.swing.JButton();
        btnDetalleRecepcion = new javax.swing.JButton();
        btnLoteMateriaPrima = new javax.swing.JButton();
        lblSeccion6 = new javax.swing.JLabel();
        btnTipoVehiculo = new javax.swing.JButton();
        btnVehiculo = new javax.swing.JButton();
        btnEstadoEnvio = new javax.swing.JButton();
        btnEnvio = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menú principal - Zapatería");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitulo.setText("Zapatería - Sistema de gestión");

        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitulo.setText("IUB Software Incorporated");

        lblSeccion1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion1.setText("Clientes");

        btnTipoDocumento.setText("Tipos de documento");
        btnTipoDocumento.addActionListener(this::btnTipoDocumentoActionPerformed);

        btnCategoriaCliente.setText("Categoría de cliente");
        btnCategoriaCliente.addActionListener(this::btnCategoriaClienteActionPerformed);

        btnCliente.setText("Clientes");
        btnCliente.addActionListener(this::btnClienteActionPerformed);

        btnDireccionEnvio.setText("Direcciones de envío");
        btnDireccionEnvio.addActionListener(this::btnDireccionEnvioActionPerformed);

        lblSeccion2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion2.setText("Ventas");

        btnEstadoPedido.setText("Estados de pedido");
        btnEstadoPedido.addActionListener(this::btnEstadoPedidoActionPerformed);

        btnPedido.setText("Pedidos");
        btnPedido.addActionListener(this::btnPedidoActionPerformed);

        btnDetallePedido.setText("Detalle de pedido");
        btnDetallePedido.addActionListener(this::btnDetallePedidoActionPerformed);

        btnFactura.setText("Facturas");
        btnFactura.addActionListener(this::btnFacturaActionPerformed);

        btnMetodoPago.setText("Métodos de pago");
        btnMetodoPago.addActionListener(this::btnMetodoPagoActionPerformed);

        btnPago.setText("Pagos");
        btnPago.addActionListener(this::btnPagoActionPerformed);

        btnEstadoDevolucion.setText("Estados de devolución");
        btnEstadoDevolucion.addActionListener(this::btnEstadoDevolucionActionPerformed);

        btnDevolucion.setText("Devoluciones");
        btnDevolucion.addActionListener(this::btnDevolucionActionPerformed);

        btnNotaCredito.setText("Notas crédito");
        btnNotaCredito.addActionListener(this::btnNotaCreditoActionPerformed);

        lblSeccion3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion3.setText("Talento humano");

        btnSexo.setText("Sexo");
        btnSexo.addActionListener(this::btnSexoActionPerformed);

        btnNivelEducativo.setText("Niveles educativos");
        btnNivelEducativo.addActionListener(this::btnNivelEducativoActionPerformed);

        btnAreaEmpresa.setText("Áreas de la empresa");
        btnAreaEmpresa.addActionListener(this::btnAreaEmpresaActionPerformed);

        btnCargo.setText("Cargos");
        btnCargo.addActionListener(this::btnCargoActionPerformed);

        btnTurno.setText("Turnos");
        btnTurno.addActionListener(this::btnTurnoActionPerformed);

        btnTrabajador.setText("Trabajadores");
        btnTrabajador.addActionListener(this::btnTrabajadorActionPerformed);

        btnTipoContrato.setText("Tipos de contrato");
        btnTipoContrato.addActionListener(this::btnTipoContratoActionPerformed);

        btnContrato.setText("Contratos");
        btnContrato.addActionListener(this::btnContratoActionPerformed);

        btnNomina.setText("Nómina");
        btnNomina.addActionListener(this::btnNominaActionPerformed);

        lblSeccion4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion4.setText("Producción");

        btnModeloZapato.setText("Modelos de zapato");
        btnModeloZapato.addActionListener(this::btnModeloZapatoActionPerformed);

        btnVarianteZapato.setText("Variantes de zapato");
        btnVarianteZapato.addActionListener(this::btnVarianteZapatoActionPerformed);

        btnUnidadMedida.setText("Unidades de medida");
        btnUnidadMedida.addActionListener(this::btnUnidadMedidaActionPerformed);

        btnMateriaPrima.setText("Materias primas");
        btnMateriaPrima.addActionListener(this::btnMateriaPrimaActionPerformed);

        btnFichaTecnica.setText("Fichas técnicas");
        btnFichaTecnica.addActionListener(this::btnFichaTecnicaActionPerformed);

        btnEtapaProduccion.setText("Etapas de producción");
        btnEtapaProduccion.addActionListener(this::btnEtapaProduccionActionPerformed);

        btnEstadoProduccion.setText("Estados de producción");
        btnEstadoProduccion.addActionListener(this::btnEstadoProduccionActionPerformed);

        btnOrdenProduccion.setText("Órdenes de producción");
        btnOrdenProduccion.addActionListener(this::btnOrdenProduccionActionPerformed);

        lblSeccion5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion5.setText("Compras e inventario");

        btnProveedor.setText("Proveedores");
        btnProveedor.addActionListener(this::btnProveedorActionPerformed);

        btnBodega.setText("Bodegas");
        btnBodega.addActionListener(this::btnBodegaActionPerformed);

        btnEstadoOrdenCompra.setText("Estados de orden de compra");
        btnEstadoOrdenCompra.addActionListener(this::btnEstadoOrdenCompraActionPerformed);

        btnOrdenCompra.setText("Órdenes de compra");
        btnOrdenCompra.addActionListener(this::btnOrdenCompraActionPerformed);

        btnRecepcionCompra.setText("Recepciones de compra");
        btnRecepcionCompra.addActionListener(this::btnRecepcionCompraActionPerformed);

        btnDetalleRecepcion.setText("Detalle de recepción");
        btnDetalleRecepcion.addActionListener(this::btnDetalleRecepcionActionPerformed);

        btnLoteMateriaPrima.setText("Lotes de materia prima");
        btnLoteMateriaPrima.addActionListener(this::btnLoteMateriaPrimaActionPerformed);

        lblSeccion6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion6.setText("Logística");

        btnTipoVehiculo.setText("Tipos de vehículo");
        btnTipoVehiculo.addActionListener(this::btnTipoVehiculoActionPerformed);

        btnVehiculo.setText("Vehículos");
        btnVehiculo.addActionListener(this::btnVehiculoActionPerformed);

        btnEstadoEnvio.setText("Estados de envío");
        btnEstadoEnvio.addActionListener(this::btnEstadoEnvioActionPerformed);

        btnEnvio.setText("Envíos");
        btnEnvio.addActionListener(this::btnEnvioActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo)
                        .addComponent(lblSubtitulo)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion1)
                                .addComponent(btnTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCategoriaCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDireccionEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion2)
                                .addComponent(btnEstadoPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDetallePedido, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnPago, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEstadoDevolucion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDevolucion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnNotaCredito, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion3)
                                .addComponent(btnSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnNivelEducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnAreaEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnNomina, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion4)
                                .addComponent(btnModeloZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnVarianteZapato, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnUnidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnFichaTecnica, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEtapaProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEstadoProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnOrdenProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion5)
                                .addComponent(btnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnBodega, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEstadoOrdenCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnOrdenCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnRecepcionCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDetalleRecepcion, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnLoteMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblSeccion6)
                                .addComponent(btnTipoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEstadoEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnEnvio, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGap(20, 20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblTitulo)
                    .addGap(4, 4, 4)
                    .addComponent(lblSubtitulo)
                    .addGap(25, 25, 25)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion1)
                            .addGap(12, 12, 12)
                            .addComponent(btnTipoDocumento)
                            .addGap(8, 8, 8)
                            .addComponent(btnCategoriaCliente)
                            .addGap(8, 8, 8)
                            .addComponent(btnCliente)
                            .addGap(8, 8, 8)
                            .addComponent(btnDireccionEnvio))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion2)
                            .addGap(12, 12, 12)
                            .addComponent(btnEstadoPedido)
                            .addGap(8, 8, 8)
                            .addComponent(btnPedido)
                            .addGap(8, 8, 8)
                            .addComponent(btnDetallePedido)
                            .addGap(8, 8, 8)
                            .addComponent(btnFactura)
                            .addGap(8, 8, 8)
                            .addComponent(btnMetodoPago)
                            .addGap(8, 8, 8)
                            .addComponent(btnPago)
                            .addGap(8, 8, 8)
                            .addComponent(btnEstadoDevolucion)
                            .addGap(8, 8, 8)
                            .addComponent(btnDevolucion)
                            .addGap(8, 8, 8)
                            .addComponent(btnNotaCredito))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion3)
                            .addGap(12, 12, 12)
                            .addComponent(btnSexo)
                            .addGap(8, 8, 8)
                            .addComponent(btnNivelEducativo)
                            .addGap(8, 8, 8)
                            .addComponent(btnAreaEmpresa)
                            .addGap(8, 8, 8)
                            .addComponent(btnCargo)
                            .addGap(8, 8, 8)
                            .addComponent(btnTurno)
                            .addGap(8, 8, 8)
                            .addComponent(btnTrabajador)
                            .addGap(8, 8, 8)
                            .addComponent(btnTipoContrato)
                            .addGap(8, 8, 8)
                            .addComponent(btnContrato)
                            .addGap(8, 8, 8)
                            .addComponent(btnNomina))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion4)
                            .addGap(12, 12, 12)
                            .addComponent(btnModeloZapato)
                            .addGap(8, 8, 8)
                            .addComponent(btnVarianteZapato)
                            .addGap(8, 8, 8)
                            .addComponent(btnUnidadMedida)
                            .addGap(8, 8, 8)
                            .addComponent(btnMateriaPrima)
                            .addGap(8, 8, 8)
                            .addComponent(btnFichaTecnica)
                            .addGap(8, 8, 8)
                            .addComponent(btnEtapaProduccion)
                            .addGap(8, 8, 8)
                            .addComponent(btnEstadoProduccion)
                            .addGap(8, 8, 8)
                            .addComponent(btnOrdenProduccion))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion5)
                            .addGap(12, 12, 12)
                            .addComponent(btnProveedor)
                            .addGap(8, 8, 8)
                            .addComponent(btnBodega)
                            .addGap(8, 8, 8)
                            .addComponent(btnEstadoOrdenCompra)
                            .addGap(8, 8, 8)
                            .addComponent(btnOrdenCompra)
                            .addGap(8, 8, 8)
                            .addComponent(btnRecepcionCompra)
                            .addGap(8, 8, 8)
                            .addComponent(btnDetalleRecepcion)
                            .addGap(8, 8, 8)
                            .addComponent(btnLoteMateriaPrima))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSeccion6)
                            .addGap(12, 12, 12)
                            .addComponent(btnTipoVehiculo)
                            .addGap(8, 8, 8)
                            .addComponent(btnVehiculo)
                            .addGap(8, 8, 8)
                            .addComponent(btnEstadoEnvio)
                            .addGap(8, 8, 8)
                            .addComponent(btnEnvio)))
                    .addGap(25, 25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTipoDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoDocumentoActionPerformed
        new FrameTipoDocumento().setVisible(true);
    }//GEN-LAST:event_btnTipoDocumentoActionPerformed

    private void btnCategoriaClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriaClienteActionPerformed
        new FrameCategoriaCliente().setVisible(true);
    }//GEN-LAST:event_btnCategoriaClienteActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        new FrameCliente().setVisible(true);
    }//GEN-LAST:event_btnClienteActionPerformed

    private void btnDireccionEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDireccionEnvioActionPerformed
        new FrameDireccionEnvio().setVisible(true);
    }//GEN-LAST:event_btnDireccionEnvioActionPerformed

    private void btnEstadoPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoPedidoActionPerformed
        new FrameEstadoPedido().setVisible(true);
    }//GEN-LAST:event_btnEstadoPedidoActionPerformed

    private void btnPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidoActionPerformed
        new FramePedido().setVisible(true);
    }//GEN-LAST:event_btnPedidoActionPerformed

    private void btnDetallePedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetallePedidoActionPerformed
        new FrameDetallePedido().setVisible(true);
    }//GEN-LAST:event_btnDetallePedidoActionPerformed

    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        new FrameFactura().setVisible(true);
    }//GEN-LAST:event_btnFacturaActionPerformed

    private void btnMetodoPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMetodoPagoActionPerformed
        new FrameMetodoPago().setVisible(true);
    }//GEN-LAST:event_btnMetodoPagoActionPerformed

    private void btnPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagoActionPerformed
        new FramePago().setVisible(true);
    }//GEN-LAST:event_btnPagoActionPerformed

    private void btnEstadoDevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoDevolucionActionPerformed
        new FrameEstadoDevolucion().setVisible(true);
    }//GEN-LAST:event_btnEstadoDevolucionActionPerformed

    private void btnDevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolucionActionPerformed
        new FrameDevolucion().setVisible(true);
    }//GEN-LAST:event_btnDevolucionActionPerformed

    private void btnNotaCreditoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotaCreditoActionPerformed
        new FrameNotaCredito().setVisible(true);
    }//GEN-LAST:event_btnNotaCreditoActionPerformed

    private void btnSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSexoActionPerformed
        new FrameSexo().setVisible(true);
    }//GEN-LAST:event_btnSexoActionPerformed

    private void btnNivelEducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNivelEducativoActionPerformed
        new FrameNivelEducativo().setVisible(true);
    }//GEN-LAST:event_btnNivelEducativoActionPerformed

    private void btnAreaEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAreaEmpresaActionPerformed
        new FrameAreaEmpresa().setVisible(true);
    }//GEN-LAST:event_btnAreaEmpresaActionPerformed

    private void btnCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargoActionPerformed
        new FrameCargo().setVisible(true);
    }//GEN-LAST:event_btnCargoActionPerformed

    private void btnTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTurnoActionPerformed
        new FrameTurno().setVisible(true);
    }//GEN-LAST:event_btnTurnoActionPerformed

    private void btnTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrabajadorActionPerformed
        new FrameTrabajador().setVisible(true);
    }//GEN-LAST:event_btnTrabajadorActionPerformed

    private void btnTipoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoContratoActionPerformed
        new FrameTipoContrato().setVisible(true);
    }//GEN-LAST:event_btnTipoContratoActionPerformed

    private void btnContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContratoActionPerformed
        new FrameContrato().setVisible(true);
    }//GEN-LAST:event_btnContratoActionPerformed

    private void btnNominaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNominaActionPerformed
        new FrameNomina().setVisible(true);
    }//GEN-LAST:event_btnNominaActionPerformed

    private void btnModeloZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModeloZapatoActionPerformed
        new FrameModeloZapato().setVisible(true);
    }//GEN-LAST:event_btnModeloZapatoActionPerformed

    private void btnVarianteZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVarianteZapatoActionPerformed
        new FrameVarianteZapato().setVisible(true);
    }//GEN-LAST:event_btnVarianteZapatoActionPerformed

    private void btnUnidadMedidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUnidadMedidaActionPerformed
        new FrameUnidadMedida().setVisible(true);
    }//GEN-LAST:event_btnUnidadMedidaActionPerformed

    private void btnMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMateriaPrimaActionPerformed
        new FrameMateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnMateriaPrimaActionPerformed

    private void btnFichaTecnicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFichaTecnicaActionPerformed
        new FrameFichaTecnica().setVisible(true);
    }//GEN-LAST:event_btnFichaTecnicaActionPerformed

    private void btnEtapaProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEtapaProduccionActionPerformed
        new FrameEtapaProduccion().setVisible(true);
    }//GEN-LAST:event_btnEtapaProduccionActionPerformed

    private void btnEstadoProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoProduccionActionPerformed
        new FrameEstadoProduccion().setVisible(true);
    }//GEN-LAST:event_btnEstadoProduccionActionPerformed

    private void btnOrdenProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenProduccionActionPerformed
        new FrameOrdenProduccion().setVisible(true);
    }//GEN-LAST:event_btnOrdenProduccionActionPerformed

    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        new FrameProveedor().setVisible(true);
    }//GEN-LAST:event_btnProveedorActionPerformed

    private void btnBodegaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBodegaActionPerformed
        new FrameBodega().setVisible(true);
    }//GEN-LAST:event_btnBodegaActionPerformed

    private void btnEstadoOrdenCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoOrdenCompraActionPerformed
        new FrameEstadoOrdenCompra().setVisible(true);
    }//GEN-LAST:event_btnEstadoOrdenCompraActionPerformed

    private void btnOrdenCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenCompraActionPerformed
        new FrameOrdenCompra().setVisible(true);
    }//GEN-LAST:event_btnOrdenCompraActionPerformed

    private void btnRecepcionCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecepcionCompraActionPerformed
        new FrameRecepcionCompra().setVisible(true);
    }//GEN-LAST:event_btnRecepcionCompraActionPerformed

    private void btnDetalleRecepcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleRecepcionActionPerformed
        new FrameDetalleRecepcion().setVisible(true);
    }//GEN-LAST:event_btnDetalleRecepcionActionPerformed

    private void btnLoteMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoteMateriaPrimaActionPerformed
        new FrameLoteMateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnLoteMateriaPrimaActionPerformed

    private void btnTipoVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoVehiculoActionPerformed
        new FrameTipoVehiculo().setVisible(true);
    }//GEN-LAST:event_btnTipoVehiculoActionPerformed

    private void btnVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVehiculoActionPerformed
        new FrameVehiculo().setVisible(true);
    }//GEN-LAST:event_btnVehiculoActionPerformed

    private void btnEstadoEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoEnvioActionPerformed
        new FrameEstadoEnvio().setVisible(true);
    }//GEN-LAST:event_btnEstadoEnvioActionPerformed

    private void btnEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnvioActionPerformed
        new FrameEnvio().setVisible(true);
    }//GEN-LAST:event_btnEnvioActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrameMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAreaEmpresa;
    private javax.swing.JButton btnBodega;
    private javax.swing.JButton btnCargo;
    private javax.swing.JButton btnCategoriaCliente;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnContrato;
    private javax.swing.JButton btnDetallePedido;
    private javax.swing.JButton btnDetalleRecepcion;
    private javax.swing.JButton btnDevolucion;
    private javax.swing.JButton btnDireccionEnvio;
    private javax.swing.JButton btnEnvio;
    private javax.swing.JButton btnEstadoDevolucion;
    private javax.swing.JButton btnEstadoEnvio;
    private javax.swing.JButton btnEstadoOrdenCompra;
    private javax.swing.JButton btnEstadoPedido;
    private javax.swing.JButton btnEstadoProduccion;
    private javax.swing.JButton btnEtapaProduccion;
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnFichaTecnica;
    private javax.swing.JButton btnLoteMateriaPrima;
    private javax.swing.JButton btnMateriaPrima;
    private javax.swing.JButton btnMetodoPago;
    private javax.swing.JButton btnModeloZapato;
    private javax.swing.JButton btnNivelEducativo;
    private javax.swing.JButton btnNomina;
    private javax.swing.JButton btnNotaCredito;
    private javax.swing.JButton btnOrdenCompra;
    private javax.swing.JButton btnOrdenProduccion;
    private javax.swing.JButton btnPago;
    private javax.swing.JButton btnPedido;
    private javax.swing.JButton btnProveedor;
    private javax.swing.JButton btnRecepcionCompra;
    private javax.swing.JButton btnSexo;
    private javax.swing.JButton btnTipoContrato;
    private javax.swing.JButton btnTipoDocumento;
    private javax.swing.JButton btnTipoVehiculo;
    private javax.swing.JButton btnTrabajador;
    private javax.swing.JButton btnTurno;
    private javax.swing.JButton btnUnidadMedida;
    private javax.swing.JButton btnVarianteZapato;
    private javax.swing.JButton btnVehiculo;
    private javax.swing.JLabel lblSeccion1;
    private javax.swing.JLabel lblSeccion2;
    private javax.swing.JLabel lblSeccion3;
    private javax.swing.JLabel lblSeccion4;
    private javax.swing.JLabel lblSeccion5;
    private javax.swing.JLabel lblSeccion6;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
