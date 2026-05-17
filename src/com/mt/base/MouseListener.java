package com.mt.base;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public class MouseListener extends MouseAdapter implements MouseWheelListener {
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int notches = e.getWheelRotation(); // 음수: 위로, 양수: 아래로
        if (notches < 0) {
            //up scroll

        } else {
            //down scroll

        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        click();
    }

    public static void click() {

    }
}
