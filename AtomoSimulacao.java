import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AtomoSimulacao extends JPanel implements ActionListener {

    double angulo = 0;
    Timer timer;

    public AtomoSimulacao() {
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;

        // Núcleo
        g2.setColor(Color.RED);
        g2.fillOval(centroX - 20, centroY - 20, 40, 40);

        // Órbita
        g2.setColor(Color.GRAY);
        g2.drawOval(centroX - 100, centroY - 100, 200, 200);

        // Elétron
        int raio = 100;

        int x = (int) (centroX + raio * Math.cos(angulo));
        int y = (int) (centroY + raio * Math.sin(angulo));

        g2.setColor(Color.BLUE);
        g2.fillOval(x - 10, y - 10, 20, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        angulo += 0.05;
        repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simulação de Átomo");
        AtomoSimulacao painel = new AtomoSimulacao();

        frame.add(painel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}