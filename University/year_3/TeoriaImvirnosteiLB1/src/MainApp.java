import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        int[] data = {
                70, 73, 76, 74, 72, 77, 73, 74, 75, 78, 76, 82, 77, 71,
                74, 68, 70, 83, 75, 80, 72, 78, 70, 77, 75, 74, 74, 73,
                74, 77, 74, 75, 75, 78, 78, 74, 74, 72, 80, 76, 78, 74,
                76, 76, 74, 76, 78, 68, 75, 73, 73, 70, 76, 78, 80, 80,
                70, 82, 72, 82, 70, 73, 80, 77, 78, 73, 73, 76, 80, 72,
                69, 73, 74, 78, 70, 81, 74, 73, 77, 74, 76, 76, 70, 77,
                70, 81, 74, 74, 77, 75, 78, 69, 74, 75, 78, 73, 76, 76,
                76, 77, 80, 74, 76, 75, 74, 77, 81, 76, 76, 76, 76, 76,
                80, 77, 77, 80, 74, 76, 77, 77, 75, 76, 80, 82, 76, 76,
                72, 78, 78, 76, 77, 75, 74, 76, 78, 81, 79, 72, 75, 69
        };

        // 1. Створюємо калькулятор
        StatisticsCalculator calc = new StatisticsCalculator(data);

        // 2. Створюємо графіку, куди вкидаємо розраховані дані
        JFrame frame = new JFrame("Лабораторна 1");
        frame.add(new HistogramPanel(calc));

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}