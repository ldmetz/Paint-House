//Levi Metzger
//Program Project 2: Drawing a picture of a house

import javax.swing.*;
public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("House");
        frame.setSize(614,650);
        JComponent canvas = new Picture();
        frame.add(canvas);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
