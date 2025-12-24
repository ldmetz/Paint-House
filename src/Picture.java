//Levi Metzger
//Program Project 2: Drawing a picture of a house

import java.awt.*;
import javax.swing.JComponent;

public class Picture extends JComponent {
    private static final int CANVAS_WIDTH = 600;
    private static final int CANVAS_HEIGHT = 650;
    private static final int GROUND_HEIGHT = 500;
    private static final int TREE_LOCATION = 70;

    public void paintComponent(Graphics g){
        drawScenery(g);
        drawHouse(g, (CANVAS_WIDTH / 2), GROUND_HEIGHT, 320, 240);
        g.drawString("Levi Metzger", 2, 609);
    }

    public static void drawScenery(Graphics g){
        drawSky(g);
        drawGround(g);
        drawTree(g, TREE_LOCATION, GROUND_HEIGHT, 100);
        drawTree(g, (CANVAS_WIDTH - TREE_LOCATION), GROUND_HEIGHT, 100);
    }

    public static void drawHouse(Graphics g, int x, int y, int width, int height){
        drawHouseFrame(g, x, y, width, height);
        drawRoof(g, x, (y - height), (int)(width * 1.125), (height / 2));
        drawRectWindow(g, x - (width / 2) + 65, y - (height / 6), (width / 2) - 80, (height / 4));
        drawRectWindow(g, x + (width / 2) - 65, y - (height / 6), (width / 2) - 80, (height / 4));
        drawRectWindow(g, x - (width / 2) + 65, y - (int)(height * .75) + 30, 40, 60);
        drawRectWindow(g, x + (width / 2) - 65, y - (int)(height * .75) + 30, 40, 60);
        drawOvalWindow(g, x, y - (int)(height * 0.75), 40, 40);
        drawDoor(g, x, y, 60, 110);
    }

    public static void drawSky(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect(0,0,CANVAS_WIDTH,CANVAS_HEIGHT);
    }

    public static void drawGround(Graphics g){
        g.setColor(new Color(90,60,10));
        g.fillRect(0,GROUND_HEIGHT,CANVAS_WIDTH,150);
        g.setColor(Color.GRAY);
        g.fillRect(0,GROUND_HEIGHT,CANVAS_WIDTH,1);
    }

    public static void drawTree(Graphics g, int x, int y, int height){
        g.setColor(new Color(100,60,10));
        g.fillRect(x - (height / 10),y - (height / 5),(height / 5),(height / 5));
        fillIsosTriangle(g, x, y - (height / 5), height, (int)(height * .5), Color.GREEN);
        fillIsosTriangle(g, x, y - (int)(height * .4), height - (int)(height * .2), (int)(height * .4), Color.GREEN);
        fillIsosTriangle(g, x, y - (int)(height * .6), height - (int)(height * .4), (int)(height * .3), Color.GREEN);
        fillIsosTriangle(g, x, y - (int)(height * .8), height - (int)(height * .6), (int)(height * .2), Color.GREEN);

    }

    public static void drawHouseFrame(Graphics g, int x, int y, int width, int height){
        g.setColor(new Color(255, 241, 118));
        g.fillRect(x - (width / 2), (y - height), width, height);

    }

    public static void drawRoof(Graphics g, int x, int y, int width, int height){
        int chimneyX = x + (int)(((width * 8) / 9.0) / 4.0);
        int chimneyY = y - (int)((height * 5) / 6.0);
        g.setColor(new Color(90,60,10));
        g.fillRect(chimneyX, chimneyY, (int)(width / 9.0), (int)((height * 5) / 6.0));
        fillIsosTriangle(g, x, y, width, height, Color.DARK_GRAY);
        g.setColor(Color.WHITE);
        g.fillOval(chimneyX, chimneyY - 35, 40, 25);
        g.fillOval(chimneyX + 35, chimneyY - 65, 40, 25);
        g.fillOval(chimneyX + 70, chimneyY - 95, 40, 25);
    }

    public static void drawRectWindow(Graphics g, int x, int y, int width, int height){
        g.setColor(Color.WHITE);
        g.fillRect(x - (width / 2), y - (height), width, height);
        g.setColor(Color.BLACK);
        g.drawLine(x, y, x, (y - height));
        g.drawLine(x - (width / 2), y - (height / 2), x + (width / 2), y - (height / 2));
        g.drawRect(x - (width / 2), y - (height), width, height);
    }

    public static void drawOvalWindow(Graphics g, int x, int y, int width, int height){
        g.setColor(Color.WHITE);
        g.fillOval(x - (width / 2), y - (height / 2), width, height);
        g.setColor(Color.BLACK);
        g.drawLine(x, y - (height / 2), x, y + (height / 2));
        g.drawLine(x - (height / 2), y, x + (height / 2), y);
        g.drawOval(x - (width / 2), y - (height / 2), width, height);
    }

    public static void drawDoor(Graphics g, int x, int y, int width, int height){
        g.setColor(new Color(165,214,167));
        g.fillRect(x - (width / 2), (y - height), width, height);
        g.setColor(Color.BLACK);
        g.fillOval(x + (int)(width * .4) - 10, y - (int)(height * .5), 10, 10);
        g.drawRect(x - (width / 2), (y - height), width, height);
    }

    public static void fillIsosTriangle(Graphics g, int x, int y, int width, int height, Color color){
        int[] xPoints = new int[] {x + (width / 2), x - (width / 2), x};
        int[] yPoints = new int[] {y, y, y - height};

        g.setColor(color);
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
