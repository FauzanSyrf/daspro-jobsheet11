import java.util.Scanner;

public class RekapLaundry12 {

    static void inputDataBerat(int[][] data, String[] layanan, String[] hari, Scanner sc) {
        System.out.println("Input Data Berat Cucian (kg)");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println("Rekap Berat Cucian (kg)");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTerberat(int[][] data, String[] layanan) {
        int idxTerberat = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSaatIni = totalPerLayanan(data, i);
            if (totalSaatIni > maxBerat) {
                maxBerat = totalSaatIni;
                idxTerberat = i;
            }
        }

        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + layanan[idxTerberat] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        long totalPendapatan = 0;
        System.out.println("\nPendapatan per Layanan");
        for (int i = 0; i < layanan.length; i++) {
            long totalKg = totalPerLayanan(data, i);
            long pendapatanLayanan = totalKg * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s : %3d kg x Rp%-6d = Rp%d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatanLayanan);
        }
        System.out.println("Total pendapatan selama periode: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8,  5,  10, 7,  6,  12},
            {3,  6,  2,  5,  8,  10}
        };

        
        // inputDataBerat(data, layanan, hari, sc);

        tampilTabel(data, layanan, hargaPerKg, hari);

        System.out.println("\nTotal Berat per Layanan");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTerberat(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        int totalHariSibuk = 0;
        for (int i = 0; i < data.length; i++) {
            totalHariSibuk += data[i][idxHariSibuk];
        }
        System.out.println("Hari tersibuk: " + hari[idxHariSibuk]
                + " (indeks " + idxHariSibuk + ", total " + totalHariSibuk + " kg)");

        tampilPendapatan(data, layanan, hargaPerKg);

        sc.close();
    }
}