# Zapatería — IUB Software Incorporated

Proyecto Java (Maven + Swing) para NetBeans, con la misma estructura del proyecto de ejemplo.

## Diagrama

<img width="12666" height="8679" alt="zapateria drawio" src="https://github.com/user-attachments/assets/1f4be51d-abc8-4f02-9ac3-0dde0c21cbd4" />

```
src/main/java/com/iub/zapateria/
├── Zapateria.java        Clase principal (abre el menú)
├── bd/DataBase.java      Repositorio en memoria: un ArrayList por entidad
├── entidades/            41 clases (atributos, constructor vacío y completo, getters/setters, toString)
├── gui/                  41 JFrame (.java + .form editables en NetBeans) + FrameMenu
└── util/Utilidades.java  Lectura y validación de los campos de los formularios
docs/diagrama.md          Diagrama entidad-relación (Mermaid)
```

## Cómo abrirlo en NetBeans
1. *File → Open Project* y elegir la carpeta `Zapateria` (la que tiene `pom.xml`).
2. Clic derecho en el proyecto → *Run* (o F6). Se abre el menú principal.
3. Cada formulario se puede editar visualmente (pestaña *Design*).

Requiere JDK 17 o superior.

## Cómo funciona cada formulario
- **Registrar**: valida los campos y guarda el objeto en `DataBase` (el ID es automático).
- **Eliminar**: borra el registro seleccionado en la tabla, si ningún otro registro lo usa.
- **Limpiar**: deja el formulario vacío.
- **Actualizar listas**: recarga las listas desplegables (también se hace solo al volver a la ventana).
- Las llaves foráneas se eligen en listas desplegables con los registros de la otra entidad.
- Las fechas se guardan como texto (`String`, como en el diagrama) con formato `AAAA-MM-DD`; el formulario verifica que la fecha sea válida.

## Datos
El sistema arranca **vacío**: no hay datos precargados. El usuario registra los valores de
cada lista (tipos de documento, sexo, niveles educativos, turnos, tipos de contrato,
unidades de medida, estados, tipos de vehículo, métodos de pago, etc.) desde su formulario
y luego esos valores aparecen en las listas desplegables de las demás ventanas.
Si una lista está vacía, al registrar aparece un mensaje indicando que primero se debe
registrar ese dato desde el menú.

## Reglas incluidas
- Campos obligatorios y opcionales; números no negativos; talla y stock enteros.
- Valores únicos: documento del cliente, identificación del trabajador, NIT, placa, número de factura, número de guía, código de bodega, referencia del modelo, código de lote y los nombres/códigos de los catálogos.
- Un pedido tiene como máximo una factura; una devolución, como máximo una nota crédito.
- La nota crédito se aplica a la misma factura de la devolución.
- La dirección de envío del pedido debe pertenecer al cliente.
- Fechas de fin/entrega no anteriores a las de inicio/envío.
- `Nomina.netoPagar = devengado - deducciones` y `Factura.total = subtotal + impuestos` se calculan solos.
- Registrar un detalle de recepción suma la cantidad al stock de la materia prima.

## Orden sugerido para probar
1. Catálogos: Tipo de documento, Categoría de cliente, Sexo, Nivel educativo, Área, Cargo, Turno,
   Tipo de contrato, Unidad de medida, Etapa y Estado de producción, Estado de orden de compra,
   Estado de pedido, Método de pago, Estado de devolución, Tipo de vehículo, Estado de envío.
2. Bodega → Cliente → Dirección de envío → Trabajador → Modelo → Variante → Pedido → Detalle de pedido → Factura → Pago → Devolución → Nota crédito → Vehículo → Envío.
