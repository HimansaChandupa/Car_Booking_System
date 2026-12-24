/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.h.CarBooking;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatDarculaLaf;
import javax.swing.JLabel;
import javax.swing.*;
import java.awt.*;

public class ThemeManager {

    private static boolean darkTheme = false;

    // Initialize application theme
    public static void initialize() {
        try {
            FlatIntelliJLaf.setup();
            darkTheme = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Change theme
    public static void setDark(boolean dark) {

        try {

            if (dark) {
                FlatDarculaLaf.setup();
            } else {
                FlatIntelliJLaf.setup();
            }

            darkTheme = dark;

            // Update all opened windows
            FlatLaf.updateUI();

            // Apply custom panel colors AFTER UI update
            for (Window window : Window.getWindows()) {

                updateCustomPanels(window);

                window.revalidate();
                window.repaint();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Change custom panel colors
    public static void updateCustomPanels(Component component) {

        if (component instanceof JPanel) {

            JPanel panel = (JPanel) component;

            String name = panel.getName();

            // 01. HEADER PANEL
            if ("jPanel2_header".equals(name)) {

                if (darkTheme) {
                    panel.setBackground(new Color(45, 48, 52));
                } else {
                    panel.setBackground(Color.WHITE);
                }

                panel.setOpaque(true);
            }

            // 02. MENU ITEM PANEL
            if ("menuitem".equals(name)) {

                if (darkTheme) {
                    panel.setBackground(new Color(55, 58, 62));
                } else {
                    panel.setBackground(new Color(240, 240, 240));
                }

                panel.setOpaque(true);
            }

            // 03. MAIN BACKGROUND PANEL
            if ("background".equals(name)) {

                if (darkTheme) {
                    panel.setBackground(new Color(60, 63, 65));
                } else {
                    panel.setBackground(Color.WHITE);
                }

                panel.setOpaque(true);
            }
        }

        // 04. MAIN PROJECT TITLE
        if (component instanceof JLabel) {

            JLabel label = (JLabel) component;

            if ("jLabel1_main".equals(label.getName())) {

                if (darkTheme) {
                    label.setForeground(Color.WHITE);
                } else {
                    label.setForeground(Color.BLACK);
                }
            }
        }

        // Check all child components
        if (component instanceof Container) {

            for (Component child
                    : ((Container) component).getComponents()) {

                updateCustomPanels(child);
            }
        }
    }

    // Check current theme
    public static boolean isDark() {
        return darkTheme;
    }
}
