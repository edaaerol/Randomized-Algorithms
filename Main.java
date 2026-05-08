import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Main {

    // Ogrenci numarasi seed olarak kullaniliyor
    private static final long STUDENT_ID = 1240505002L;

    // Veri seti boyutu
    private static final int N = 100000; // 10^5

    // Deney tekrar sayisi
    private static final int ITERATIONS = 100;

    // Monte Carlo deneme sayisi
    private static final int K = 20;

    public static void main(String[] args) {

        // Seed degeri ile rastgele sayi uretici
        Random mainRandom = new Random(STUDENT_ID);

        // Veri seti dizisi
        int[] data = new int[N];

        // Kosulu saglayan eleman sayisi
        int actualTargetCount = 0;

        // Veri Seti Olusturma
        for (int i = 0; i < N; i++) {

            // 0 - 999999 arasi rastgele sayi uret
            data[i] = mainRandom.nextInt(1000000);

            // 7 ile tam bolunuyorsa sayaci arttir
            if (data[i] % 7 == 0) {
                actualTargetCount++;
            }
        }

        // Basari olasiligi hesaplama
        double p = (double) actualTargetCount / N;

        // Deney parametrelerini yazdirma
        System.out.println("--- DENEY PARAMETRELERI ---");
        System.out.println("Ogrenci No: " + STUDENT_ID);
        System.out.println("Veri Boyutu (n): " + N);
        System.out.println("Kosulu Saglayan Eleman Sayisi: " + actualTargetCount);
        System.out.println("Basari Olasiligi (p): " + p);
        System.out.println("Monte Carlo Iterasyon Sayisi (k): " + K);
        System.out.println("---------------------------\n");

        // Calisma surelerini tutacak liste
        List<Long> durations = new ArrayList<>();

        // Hatali sonuc sayisi
        int errorCount = 0;

        // Algoritmayi tekrar tekrar calistir
        for (int i = 0; i < ITERATIONS; i++) {

            // Baslangic zamani
            long startTime = System.nanoTime();

            // Monte Carlo algoritmasini calistir
            boolean found = runMonteCarlo(data, K);

            // Bitis zamani
            long endTime = System.nanoTime();

            // Calisma suresini listeye ekle
            durations.add(endTime - startTime);

            // Eger eleman var ama bulunamadiysa hata say
            if (actualTargetCount > 0 && !found) {
                errorCount++;
            }
        }

        // Analiz sonuclarini yazdir
        printResults(durations, errorCount, p);
    }

    // Monte Carlo algoritmasi
    public static boolean runMonteCarlo(int[] array, int k) {

        // Rastgele sayi uretici
        Random r = new Random();

        // k kez rastgele deneme yap
        for (int i = 0; i < k; i++) {

            // Rastgele indeks sec
            int randomIndex = r.nextInt(array.length);

            // Eleman 7 ile tam bolunuyorsa true don
            if (array[randomIndex] % 7 == 0) {
                return true;
            }
        }

        // Hedef bulunamazsa false don
        return false;
    }

    // Analiz sonuclarini hesaplayan metod
    public static void printResults(List<Long> durations, int errors, double p) {

        // Ortalama calisma suresi
        double avgTime = durations.stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(0.0);

        // Deneysel hata orani
        double errorRate = (double) errors / ITERATIONS;

        // Standart sapma hesabi
        double sumSq = 0;

        for (long time : durations) {
            sumSq += Math.pow(time - avgTime, 2);
        }

        double stdDev = Math.sqrt(sumSq / ITERATIONS);

        // Teorik hata olasiligi
        double theoreticalError = Math.pow(1 - p, K);

        // Sonuclari ekrana yazdir
        System.out.println("--- ANALIZ SONUCLARI ---");
        System.out.println("Ortalama Calisma Suresi: " + (avgTime / 1000.0) + " mikrosaniye");
        System.out.println("Sure Standart Sapmasi: " + (stdDev / 1000.0) + " mikrosaniye");
        System.out.println("Deneysel Hata Orani: " + errorRate);
        System.out.println("Teorik Hata Olasiligi [P(error)]: " + theoreticalError);
        System.out.println("Fark (Teorik vs Deneysel): " + Math.abs(theoreticalError - errorRate));
    }
}
