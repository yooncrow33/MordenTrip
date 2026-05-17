package com.mt.base;

import com.mt.core.transit.data.*;
import com.mt.utils.RU;
import com.ss.access.SS;

import java.awt.*;

public class Main extends SS {

    public dlc dlcFilter = null;
    public country countryFilter = null;

    int cityListScrollY;

    @Override
    public void update(double v) {

    }

    @Override
    public void render(Graphics g) {
        renderCityList(g);
    }

    public void renderCityList(Graphics g) {
        int x = 0;
        int y = 0;
        int width = 300;
        int height = 400;
        int i = 0;

        g.setColor(new Color(150,150,150));
        g.fillRect(x,y,width,height);

        for (Cities c : Cities.values()) {
            if (dlcFilter!=null) {
                if (c.getDlcType()==dlcFilter) {
                    renderOnceLineForList(g,c.getCityName(),x,y,width,height,i,cityListScrollY);
                    i++;
                } else if (countryFilter==null) { continue; }
            }
            if (countryFilter!=null) {
                if (c.getCountryType()==countryFilter) {
                    renderOnceLineForList(g,c.getCityName(),x,y,width,height,i,cityListScrollY);
                    i++;
                } else { continue; }
            }

            renderOnceLineForList(g,c.getCityName(),x,y,width,height,i,cityListScrollY);
            i++;
        }

        //end
        g.setColor(new Color(40,40,40));
        g.fillRect(x,y,width,30);
        g.fillRect(x,y+height-30,width,30);
    }

    public void renderOnceLineForList(Graphics g,String value, int x,int y,int width,int height, int index, int scrollY) {
        int lineHeight = 30;
        int startY = (index*lineHeight)+scrollY+y;
        if (startY >= height-30) return;
        if (startY <= y) return;
        if ((index & 1) == 0) { g.setColor(new Color(200,200,200)); } else { g.setColor(new Color(160,160,160)); }
        g.fillRect(x,startY,width,lineHeight);
        g.setColor(Color.white);
        g.setFont(new Font(Font.MONOSPACED,Font.BOLD,24));
        RU.drawStringCenter(g,value, x+(width/2), startY+15);
    }

    public static void main(String[] args) {
        new Main();
    }
}
