/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */
package com.iub.zapateria.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Métodos de apoyo para leer y validar los datos de los formularios.
 * Cuando un dato no es válido se lanza IllegalArgumentException con un
 * mensaje que se le muestra al usuario.
 *
 * @author IUB Software Incorporated
 */
public final class Utilidades {

    private Utilidades() {
    }

    public static String texto(JTextField campo, String nombre, boolean obligatorio) {
        String valor = campo.getText().trim();
        if (obligatorio && valor.isEmpty()) {
            campo.requestFocus();
            throw new IllegalArgumentException("El campo \"" + nombre + "\" es obligatorio.");
        }
        return valor;
    }

    public static int entero(JTextField campo, String nombre) {
        String valor = texto(campo, nombre, true);
        try {
            int numero = Integer.parseInt(valor);
            if (numero < 0) {
                throw new IllegalArgumentException("El campo \"" + nombre + "\" no puede ser negativo.");
            }
            return numero;
        } catch (NumberFormatException ex) {
            campo.requestFocus();
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe ser un número entero.");
        }
    }

    public static double decimal(JTextField campo, String nombre) {
        String valor = texto(campo, nombre, true).replace(',', '.');
        try {
            double numero = Double.parseDouble(valor);
            if (numero < 0) {
                throw new IllegalArgumentException("El campo \"" + nombre + "\" no puede ser negativo.");
            }
            return numero;
        } catch (NumberFormatException ex) {
            campo.requestFocus();
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe ser un número.");
        }
    }

    /** Lee una fecha como texto y verifica que tenga el formato AAAA-MM-DD. */
    public static String fecha(JTextField campo, String nombre, boolean obligatorio) {
        String valor = texto(campo, nombre, obligatorio);
        if (valor.isEmpty()) {
            return valor;
        }
        try {
            LocalDate.parse(valor);
            return valor;
        } catch (DateTimeParseException ex) {
            campo.requestFocus();
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe tener el formato AAAA-MM-DD (ej. 2026-12-10).");
        }
    }

    /** Devuelve el objeto seleccionado en una lista desplegable de otra entidad. */
    @SuppressWarnings("unchecked")
    public static <T> T seleccion(JComboBox<?> combo, String nombre) {
        Object valor = combo.getSelectedItem();
        if (valor == null) {
            combo.requestFocus();
            throw new IllegalArgumentException("Debe seleccionar \"" + nombre
                    + "\". Si la lista está vacía, registre primero ese dato desde el menú.");
        }
        return (T) valor;
    }

    /** Llena una lista desplegable con los registros de una entidad, conservando la selección. */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static <T> void llenarCombo(JComboBox combo, List<T> lista) {
        Object seleccionado = combo.getSelectedItem();
        DefaultComboBoxModel<T> modelo = new DefaultComboBoxModel<>();
        modelo.addAll(lista);
        combo.setModel(modelo);
        if (seleccionado != null && lista.contains(seleccionado)) {
            combo.setSelectedItem(seleccionado);
        } else {
            combo.setSelectedIndex(-1);
        }
    }

    /** Ejecuta una acción cada vez que cambia el texto de alguno de los campos. */
    public static void alCambiar(Runnable accion, JTextField... campos) {
        DocumentListener oyente = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                accion.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                accion.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                accion.run();
            }
        };
        for (JTextField campo : campos) {
            campo.getDocument().addDocumentListener(oyente);
        }
    }

    /** Lee un número de un campo; si no es válido devuelve 0 (para cálculos en vivo). */
    public static double numeroOCero(JTextField campo) {
        try {
            return Double.parseDouble(campo.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    /** Valor para mostrar en una celda de la tabla. */
    public static Object celda(Object valor) {
        return valor == null ? "" : valor;
    }
}
