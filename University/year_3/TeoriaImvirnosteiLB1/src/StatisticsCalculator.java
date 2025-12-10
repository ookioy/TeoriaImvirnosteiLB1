import java.util.*;

public class StatisticsCalculator {
    private final int[] data;
    private final int n;
    private final int min;
    private final int max;
    private final int h;
    private final List<String> intervals = new ArrayList<>();
    private final List<Integer> frequencies = new ArrayList<>();

    public StatisticsCalculator(int[] rawData) {
        this.data = rawData;
        this.n = data.length;
        this.min = Arrays.stream(data).min().getAsInt();
        this.max = Arrays.stream(data).max().getAsInt();

        // Формула Стерджеса для кроку
        double k = 1 + 3.322 * Math.log10(n);
        this.h = (int) Math.round((max - min) / k);

        calculate();
    }

    private void calculate() {
        double currentLower = min - (double) h / 2;

        while (currentLower < max) {
            double currentUpper = currentLower + h;
            int count = 0;

            for (int val : data) {
                if (currentUpper >= max) {
                    if (val >= currentLower && val <= max) count++;
                } else {
                    if (val >= currentLower && val < currentUpper) count++;
                }
            }

            intervals.add(String.format("%.1f-%.1f", currentLower, currentUpper));
            frequencies.add(count);
            currentLower = currentUpper;
        }
    }

    // Геттери для другого класу
    public List<String> getIntervalLabels() { return intervals; }
    public List<Integer> getFrequencies() { return frequencies; }
    public int getMaxFrequency() { return Collections.max(frequencies); }
}