import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final long STUDENT_ID = 1240505002L;
    private static final int N = 100000; // 10^5
    private static final int ITERATIONS = 100;
    private static final int K = 20; // Monte Carlo deneme sayısı

    public static void main(String[] args) {
        // Seed
        Random mainRandom = new Random(STUDENT_ID);
        int[] data = new int[N];
        int actualTargetCount = 0;

        // Veri Seti Oluşturma
        for (int i = 0; i < N; i++) {
            data[i] = mainRandom.nextInt(1000000);
            if (data[i] % 7 == 0) {
                actualTargetCount++;
            }
        }

        double p = (double) actualTargetCount / N;
        System.out.println("--- DENEY PARAMETRELERİ ---");
        System.out.println("Öğrenci No: " + STUDENT_ID);
        System.out.println("Veri Boyutu (n): " + N);
        System.out.println("Koşulu Sağlayan Eleman Sayısı: " + actualTargetCount);
        System.out.println("Başarı Olasılığı (p): " + p);
        System.out.println("Monte Carlo İterasyon Sayısı (k): " + K);
        System.out.println("---------------------------\n");

        List<Long> durations = new ArrayList<>();
        int errorCount = 0;

        for (int i = 0; i < ITERATIONS; i++) {
            long startTime = System.nanoTime();

            boolean found = runMonteCarlo(data, K);

            long endTime = System.nanoTime();
            durations.add(endTime - startTime);

            if (actualTargetCount > 0 && !found) {
                errorCount++;
            }
        }

        printResults(durations, errorCount, p);
    }

    public static boolean runMonteCarlo(int[] array, int k) {
        Random r = new Random();
        for (int i = 0; i < k; i++) {
            int randomIndex = r.nextInt(array.length);
            if (array[randomIndex] % 7 == 0) {
                return true;
            }
        }
        return false;
    }

    public static void printResults(List<Long> durations, int errors, double p) {
        double avgTime = durations.stream().mapToLong(Long::longValue).average().orElse(0.0);
        double errorRate = (double) errors / ITERATIONS;

        double sumSq = 0;
        for (long time : durations) {
            sumSq += Math.pow(time - avgTime, 2);
        }
        double stdDev = Math.sqrt(sumSq / ITERATIONS);

        double theoreticalError = Math.pow(1 - p, K);

        System.out.println("--- ANALİZ SONUÇLARI ---");
        System.out.println("Ortalama Çalışma Süresi: " + (avgTime / 1000.0) + " mikrosaniye");
        System.out.println("Süre Standart Sapması: " + (stdDev / 1000.0) + " mikrosaniye");
        System.out.println("Deneysel Hata Oranı: " + errorRate);
        System.out.println("Teorik Hata Olasılığı [P(error)]: " + theoreticalError);
        System.out.println("Fark (Teorik vs Deneysel): " + Math.abs(theoreticalError - errorRate));
    }
}