/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.bd;

import com.iub.zapateria.entidades.AreaEmpresa;
import com.iub.zapateria.entidades.Bodega;
import com.iub.zapateria.entidades.Cargo;
import com.iub.zapateria.entidades.CategoriaCliente;
import com.iub.zapateria.entidades.Cliente;
import com.iub.zapateria.entidades.Contrato;
import com.iub.zapateria.entidades.DetallePedido;
import com.iub.zapateria.entidades.DetalleRecepcion;
import com.iub.zapateria.entidades.Devolucion;
import com.iub.zapateria.entidades.DireccionEnvio;
import com.iub.zapateria.entidades.Envio;
import com.iub.zapateria.entidades.EstadoDevolucion;
import com.iub.zapateria.entidades.EstadoEnvio;
import com.iub.zapateria.entidades.EstadoOrdenCompra;
import com.iub.zapateria.entidades.EstadoPedido;
import com.iub.zapateria.entidades.EstadoProduccion;
import com.iub.zapateria.entidades.EtapaProduccion;
import com.iub.zapateria.entidades.Factura;
import com.iub.zapateria.entidades.FichaTecnica;
import com.iub.zapateria.entidades.LoteMateriaPrima;
import com.iub.zapateria.entidades.MateriaPrima;
import com.iub.zapateria.entidades.MetodoPago;
import com.iub.zapateria.entidades.ModeloZapato;
import com.iub.zapateria.entidades.NivelEducativo;
import com.iub.zapateria.entidades.Nomina;
import com.iub.zapateria.entidades.NotaCredito;
import com.iub.zapateria.entidades.OrdenCompra;
import com.iub.zapateria.entidades.OrdenProduccion;
import com.iub.zapateria.entidades.Pago;
import com.iub.zapateria.entidades.Pedido;
import com.iub.zapateria.entidades.Proveedor;
import com.iub.zapateria.entidades.RecepcionCompra;
import com.iub.zapateria.entidades.Sexo;
import com.iub.zapateria.entidades.TipoContrato;
import com.iub.zapateria.entidades.TipoDocumento;
import com.iub.zapateria.entidades.TipoVehiculo;
import com.iub.zapateria.entidades.Trabajador;
import com.iub.zapateria.entidades.Turno;
import com.iub.zapateria.entidades.UnidadMedida;
import com.iub.zapateria.entidades.VarianteZapato;
import com.iub.zapateria.entidades.Vehiculo;
import java.util.ArrayList;

/**
 * Repositorio en memoria: una lista por cada entidad del modelo.
 * Los datos viven mientras la aplicación esté abierta.
 *
 * @author IUB Software Incorporated
 */
public class DataBase {

    public static ArrayList<TipoDocumento> listaTiposDocumento = new ArrayList<>();
    public static ArrayList<CategoriaCliente> listaCategoriasCliente = new ArrayList<>();
    public static ArrayList<Cliente> listaClientes = new ArrayList<>();
    public static ArrayList<DireccionEnvio> listaDireccionesEnvio = new ArrayList<>();
    public static ArrayList<Sexo> listaSexos = new ArrayList<>();
    public static ArrayList<NivelEducativo> listaNivelesEducativos = new ArrayList<>();
    public static ArrayList<AreaEmpresa> listaAreasEmpresa = new ArrayList<>();
    public static ArrayList<Cargo> listaCargos = new ArrayList<>();
    public static ArrayList<Turno> listaTurnos = new ArrayList<>();
    public static ArrayList<Trabajador> listaTrabajadores = new ArrayList<>();
    public static ArrayList<TipoContrato> listaTiposContrato = new ArrayList<>();
    public static ArrayList<Contrato> listaContratos = new ArrayList<>();
    public static ArrayList<Nomina> listaNominas = new ArrayList<>();
    public static ArrayList<ModeloZapato> listaModelosZapato = new ArrayList<>();
    public static ArrayList<VarianteZapato> listaVariantesZapato = new ArrayList<>();
    public static ArrayList<UnidadMedida> listaUnidadesMedida = new ArrayList<>();
    public static ArrayList<MateriaPrima> listaMateriasPrimas = new ArrayList<>();
    public static ArrayList<FichaTecnica> listaFichasTecnicas = new ArrayList<>();
    public static ArrayList<EtapaProduccion> listaEtapasProduccion = new ArrayList<>();
    public static ArrayList<EstadoProduccion> listaEstadosProduccion = new ArrayList<>();
    public static ArrayList<OrdenProduccion> listaOrdenesProduccion = new ArrayList<>();
    public static ArrayList<Proveedor> listaProveedores = new ArrayList<>();
    public static ArrayList<Bodega> listaBodegas = new ArrayList<>();
    public static ArrayList<EstadoOrdenCompra> listaEstadosOrdenCompra = new ArrayList<>();
    public static ArrayList<OrdenCompra> listaOrdenesCompra = new ArrayList<>();
    public static ArrayList<RecepcionCompra> listaRecepcionesCompra = new ArrayList<>();
    public static ArrayList<DetalleRecepcion> listaDetallesRecepcion = new ArrayList<>();
    public static ArrayList<LoteMateriaPrima> listaLotesMateriaPrima = new ArrayList<>();
    public static ArrayList<EstadoPedido> listaEstadosPedido = new ArrayList<>();
    public static ArrayList<Pedido> listaPedidos = new ArrayList<>();
    public static ArrayList<DetallePedido> listaDetallesPedido = new ArrayList<>();
    public static ArrayList<Factura> listaFacturas = new ArrayList<>();
    public static ArrayList<MetodoPago> listaMetodosPago = new ArrayList<>();
    public static ArrayList<Pago> listaPagos = new ArrayList<>();
    public static ArrayList<EstadoDevolucion> listaEstadosDevolucion = new ArrayList<>();
    public static ArrayList<Devolucion> listaDevoluciones = new ArrayList<>();
    public static ArrayList<NotaCredito> listaNotasCredito = new ArrayList<>();
    public static ArrayList<TipoVehiculo> listaTiposVehiculo = new ArrayList<>();
    public static ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
    public static ArrayList<EstadoEnvio> listaEstadosEnvio = new ArrayList<>();
    public static ArrayList<Envio> listaEnvios = new ArrayList<>();

    /**
     * Indica si un objeto está siendo usado por otro registro (llave foránea).
     * Se usa para no permitir eliminar registros referenciados.
     */
    public static boolean estaReferenciado(Object objeto) {
        for (Cliente x : listaClientes) {
            if (x.getTipoDocumento() == objeto || x.getCategoriaCliente() == objeto) {
                return true;
            }
        }
        for (DireccionEnvio x : listaDireccionesEnvio) {
            if (x.getCliente() == objeto) {
                return true;
            }
        }
        for (Cargo x : listaCargos) {
            if (x.getAreaEmpresa() == objeto) {
                return true;
            }
        }
        for (Trabajador x : listaTrabajadores) {
            if (x.getSexo() == objeto || x.getNivelEducativo() == objeto || x.getCargo() == objeto || x.getTurno() == objeto) {
                return true;
            }
        }
        for (Contrato x : listaContratos) {
            if (x.getTrabajador() == objeto || x.getTipoContrato() == objeto) {
                return true;
            }
        }
        for (Nomina x : listaNominas) {
            if (x.getTrabajador() == objeto) {
                return true;
            }
        }
        for (VarianteZapato x : listaVariantesZapato) {
            if (x.getModeloZapato() == objeto || x.getBodega() == objeto) {
                return true;
            }
        }
        for (MateriaPrima x : listaMateriasPrimas) {
            if (x.getUnidadMedida() == objeto) {
                return true;
            }
        }
        for (FichaTecnica x : listaFichasTecnicas) {
            if (x.getVarianteZapato() == objeto || x.getMateriaPrima() == objeto) {
                return true;
            }
        }
        for (OrdenProduccion x : listaOrdenesProduccion) {
            if (x.getEstadoProduccion() == objeto || x.getVarianteZapato() == objeto || x.getTrabajador() == objeto || x.getEtapaProduccion() == objeto || x.getBodega() == objeto) {
                return true;
            }
        }
        for (OrdenCompra x : listaOrdenesCompra) {
            if (x.getProveedor() == objeto || x.getEstadoOrdenCompra() == objeto) {
                return true;
            }
        }
        for (RecepcionCompra x : listaRecepcionesCompra) {
            if (x.getOrdenCompra() == objeto || x.getBodega() == objeto) {
                return true;
            }
        }
        for (DetalleRecepcion x : listaDetallesRecepcion) {
            if (x.getRecepcionCompra() == objeto || x.getMateriaPrima() == objeto) {
                return true;
            }
        }
        for (LoteMateriaPrima x : listaLotesMateriaPrima) {
            if (x.getMateriaPrima() == objeto || x.getBodega() == objeto) {
                return true;
            }
        }
        for (Pedido x : listaPedidos) {
            if (x.getCliente() == objeto || x.getDireccionEnvio() == objeto || x.getTrabajador() == objeto || x.getEstadoPedido() == objeto) {
                return true;
            }
        }
        for (DetallePedido x : listaDetallesPedido) {
            if (x.getPedido() == objeto || x.getVarianteZapato() == objeto) {
                return true;
            }
        }
        for (Factura x : listaFacturas) {
            if (x.getPedido() == objeto) {
                return true;
            }
        }
        for (Pago x : listaPagos) {
            if (x.getFactura() == objeto || x.getMetodoPago() == objeto) {
                return true;
            }
        }
        for (Devolucion x : listaDevoluciones) {
            if (x.getFactura() == objeto || x.getVarianteZapato() == objeto || x.getEstadoDevolucion() == objeto) {
                return true;
            }
        }
        for (NotaCredito x : listaNotasCredito) {
            if (x.getDevolucion() == objeto || x.getFactura() == objeto) {
                return true;
            }
        }
        for (Vehiculo x : listaVehiculos) {
            if (x.getTipoVehiculo() == objeto) {
                return true;
            }
        }
        for (Envio x : listaEnvios) {
            if (x.getPedido() == objeto || x.getVehiculo() == objeto || x.getTrabajador() == objeto || x.getEstadoEnvio() == objeto) {
                return true;
            }
        }
        return false;
    }
}
