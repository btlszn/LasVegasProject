import java.util.Random;

public class LasVegasYaklasimi {

    static final int N = 100000;
    static final int TEST_COUNT = 100;

    public static void main(String[] args) {

        Random random = new Random(43);

        long totalTime = 0;
        long totalSteps = 0;

        for (int test = 1; test <= TEST_COUNT; test++) {

            int[] array = new int[N];

            // Dizi rastgele oluşturuluyor
            for (int i = 0; i < N; i++) {
                array[i] = random.nextInt(1000000);
            }
            long startTime = System.nanoTime();

            int steps = 0;
            int foundValue = -1;
            int foundIndex = -1;

            // Las Vegas yaklaşımı
            while (true) {

                int randomIndex = random.nextInt(N);
                steps++;

                if (array[randomIndex] % 7 == 0) {
                    foundValue = array[randomIndex];
                    foundIndex = randomIndex;
                    break;
                }
            }

            long endTime = System.nanoTime();

            long duration = endTime - startTime;

            totalTime += duration;
            totalSteps += steps;

            System.out.println("Test " + test);
            System.out.println("Bulunan değer: " + foundValue);
            System.out.println("Bulunan index: " + foundIndex);
            System.out.println("Adım sayısı: " + steps);
            System.out.println("Çalışma süresi (ns): " + duration);
            System.out.println("-----------------------------");
        }

        double averageTime = totalTime / (double) TEST_COUNT;
        double averageSteps = totalSteps / (double) TEST_COUNT;

        System.out.println("===== GENEL SONUÇLAR =====");
        System.out.println("Ortalama çalışma süresi (ns): " + averageTime);
        System.out.println("Ortalama adım sayısı: " + averageSteps);
        System.out.println("Teorik beklenen adım sayısı: 7");
    }
}
