# Diagrama entidad-relación — Zapatería (IUB Software Incorporated)

```mermaid
erDiagram
    TipoDocumento {
        int idTipoDocumento PK
        string nombre
    }
    CategoriaCliente {
        int idCategoria PK
        string nombre
    }
    Cliente {
        int idCliente PK
        string nombre
        string apellido
        int idTipoDocumento FK
        string numeroDocumento
        string direccion
        string telefono
        string correo
        int idCategoria FK
    }
    DireccionEnvio {
        int idDireccion PK
        int idCliente FK
        string direccion
        string ciudad
        string departamento
        string contacto
    }
    Sexo {
        int idSexo PK
        string nombre
    }
    NivelEducativo {
        int idNivelEducativo PK
        string nombre
    }
    AreaEmpresa {
        int idArea PK
        string nombre
    }
    Cargo {
        int idCargo PK
        string nombre
        int idArea FK
    }
    Turno {
        int idTurno PK
        string nombre
    }
    Trabajador {
        int idTrabajador PK
        string identificacion
        string contacto
        int idSexo FK
        int idNivelEducativo FK
        int idCargo FK
        int idTurno FK
    }
    TipoContrato {
        int idTipoContrato PK
        string nombre
    }
    Contrato {
        int idContrato PK
        int idTrabajador FK
        int idTipoContrato FK
        string fechaInicio
        string fechaFin
        double salarioPactado
    }
    Nomina {
        int idNomina PK
        int idTrabajador FK
        string periodo
        double devengado
        double deducciones
        double netoPagar
    }
    ModeloZapato {
        int idModelo PK
        string referencia
        string nombre
    }
    VarianteZapato {
        int idVariante PK
        int idModelo FK
        int idBodega FK
        int talla
        string color
        double precioUnitario
        int stock
    }
    UnidadMedida {
        int idUnidadMedida PK
        string abreviatura
        string nombre
    }
    MateriaPrima {
        int idMateriaPrima PK
        string nombre
        int idUnidadMedida FK
        double stock
    }
    FichaTecnica {
        int idFicha PK
        int idVariante FK
        int idMateriaPrima FK
        double cantidadRequerida
    }
    EtapaProduccion {
        int idEtapa PK
        string nombre
    }
    EstadoProduccion {
        int idEstadoProduccion PK
        string nombre
    }
    OrdenProduccion {
        int idOrdenProduccion PK
        string fechaInicio
        string fechaEstimadaEntrega
        int cantidadFabricar
        int idEstadoProduccion FK
        int idVariante FK
        int idTrabajador FK
        int idEtapa FK
        int idBodega FK
    }
    Proveedor {
        int idProveedor PK
        string nit
        string razonSocial
        string telefono
        string correo
        string direccion
    }
    Bodega {
        int idBodega PK
        string codigo
        string nombre
        string ubicacion
    }
    EstadoOrdenCompra {
        int idEstadoOrdenCompra PK
        string nombre
    }
    OrdenCompra {
        int idOrdenCompra PK
        int idProveedor FK
        int idEstadoOrdenCompra FK
        string fechaEmision
    }
    RecepcionCompra {
        int idRecepcion PK
        int idOrdenCompra FK
        int idBodega FK
        string fechaRecepcion
    }
    DetalleRecepcion {
        int idDetalleRecepcion PK
        int idRecepcion FK
        int idMateriaPrima FK
        double cantidadRecibida
    }
    LoteMateriaPrima {
        int idLote PK
        string codigoLote
        int idMateriaPrima FK
        int idBodega FK
        string fechaIngreso
        double cantidad
    }
    EstadoPedido {
        int idEstadoPedido PK
        string nombre
    }
    Pedido {
        int idPedido PK
        int idCliente FK
        int idDireccionEnvio FK
        int idTrabajador FK
        int idEstadoPedido FK
        string fecha
        double valorEstimado
    }
    DetallePedido {
        int idDetallePedido PK
        int idPedido FK
        int idVariante FK
        int cantidad
        double precioUnitario
    }
    Factura {
        int idFactura PK
        string numeroFactura
        int idPedido FK
        string fechaEmision
        double subtotal
        double impuestos
        double total
    }
    MetodoPago {
        int idMetodoPago PK
        string nombre
    }
    Pago {
        int idPago PK
        int idFactura FK
        int idMetodoPago FK
        string fecha
        double monto
        string referencia
    }
    EstadoDevolucion {
        int idEstadoDevolucion PK
        string nombre
    }
    Devolucion {
        int idDevolucion PK
        int idFactura FK
        int idVariante FK
        int idEstadoDevolucion FK
        string fecha
        string motivo
        int cantidadDevuelta
    }
    NotaCredito {
        int idNotaCredito PK
        int idDevolucion FK
        int idFactura FK
        string fechaEmision
        double montoSaldoFavor
    }
    TipoVehiculo {
        int idTipoVehiculo PK
        string nombre
    }
    Vehiculo {
        int idVehiculo PK
        string placa
        int idTipoVehiculo FK
    }
    EstadoEnvio {
        int idEstadoEnvio PK
        string nombre
    }
    Envio {
        int idEnvio PK
        string numeroGuia
        int idPedido FK
        int idVehiculo FK
        int idTrabajador FK
        int idEstadoEnvio FK
        string fechaEnvio
        string fechaEntrega
    }

    TipoDocumento ||--o{ Cliente : identifica
    CategoriaCliente ||--o{ Cliente : clasifica
    Cliente ||--o{ DireccionEnvio : tiene
    Cliente ||--o{ Pedido : realiza
    DireccionEnvio ||--o{ Pedido : destino

    Sexo ||--o{ Trabajador : define
    NivelEducativo ||--o{ Trabajador : acredita
    AreaEmpresa ||--o{ Cargo : agrupa
    Cargo ||--o{ Trabajador : ocupa
    Turno ||--o{ Trabajador : asigna
    Trabajador ||--o{ Contrato : firma
    TipoContrato ||--o{ Contrato : clasifica
    Trabajador ||--o{ Nomina : recibe
    Trabajador ||--o{ OrdenProduccion : ejecuta
    Trabajador ||--o{ Pedido : atiende
    Trabajador ||--o{ Envio : despacha

    ModeloZapato ||--o{ VarianteZapato : tiene
    Bodega ||--o{ VarianteZapato : almacena
    Bodega ||--o{ OrdenProduccion : surte
    VarianteZapato ||--o{ FichaTecnica : usa
    UnidadMedida ||--o{ MateriaPrima : mide
    MateriaPrima ||--o{ FichaTecnica : compone
    VarianteZapato ||--o{ OrdenProduccion : fabrica
    EtapaProduccion ||--o{ OrdenProduccion : etapa
    EstadoProduccion ||--o{ OrdenProduccion : estado_prod
    VarianteZapato ||--o{ DetallePedido : incluye
    VarianteZapato ||--o{ Devolucion : devuelve

    Proveedor ||--o{ OrdenCompra : recibe
    EstadoOrdenCompra ||--o{ OrdenCompra : estado_oc
    OrdenCompra ||--o{ RecepcionCompra : genera
    Bodega ||--o{ RecepcionCompra : ingresa
    RecepcionCompra ||--o{ DetalleRecepcion : detalla
    MateriaPrima ||--o{ DetalleRecepcion : entra
    MateriaPrima ||--o{ LoteMateriaPrima : forma_lote
    Bodega ||--o{ LoteMateriaPrima : guarda

    EstadoPedido ||--o{ Pedido : estado_ped
    Pedido ||--o{ DetallePedido : contiene
    Pedido ||--o| Factura : genera
    Factura ||--o{ Pago : abona
    MetodoPago ||--o{ Pago : paga_con
    EstadoDevolucion ||--o{ Devolucion : estado_dev
    Factura ||--o{ Devolucion : origina
    Devolucion ||--o| NotaCredito : emite
    Factura ||--o{ NotaCredito : aplica
    TipoVehiculo ||--o{ Vehiculo : clasifica
    EstadoEnvio ||--o{ Envio : estado_env
    Pedido ||--o{ Envio : envia
    Vehiculo ||--o{ Envio : transporta
```
