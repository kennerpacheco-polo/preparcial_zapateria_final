/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */
package com.iub.zapateria;

import com.iub.zapateria.gui.FrameMenu;

/**
 * Clase principal: abre el menú. Todos los datos los ingresa el usuario.
 *
 * @author IUB Software Incorporated
 */
public class Zapateria {

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            System.err.println("No se pudo aplicar el tema Nimbus: " + ex.getMessage());
        }
        java.awt.EventQueue.invokeLater(() -> new FrameMenu().setVisible(true));
    }
}
