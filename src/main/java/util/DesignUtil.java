package util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;

public class DesignUtil {

    public static final Color AZUL_HOVER = new Color(0, 51, 70);
   
    public static void aplicarEstilo(AbstractButton botao) {
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color corOriginal = botao.getBackground();
        botao.setBackground(corOriginal);

        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botao.setBackground(AZUL_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botao.setBackground(corOriginal);
            }
        });

        botao.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                botao.setBackground(AZUL_HOVER);
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                botao.setBackground(corOriginal);
            }
        });

        botao.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    botao.doClick();
                } 
            }
        });
    }
}