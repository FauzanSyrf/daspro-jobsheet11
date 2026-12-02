import java.util.Scanner;

public class BankSampah12 {
    public static double[] inputSetoran(int nasabah,Scanner sc){
        double[] setoran = new double[nasabah];
        for (int i = 0; i < nasabah; i++) {
            System.out.println("Berat setoran nasabah ke-"+ (i+1) +" (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran){
        System.out.println("\nDaftar Berat Setoran Nasabah");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-"+ (i+1)+ ": "+setoran[i]+" kg");
        }
    }
    static double hitungSaldo(double berat, double hargaPerKG){
        return berat*hargaPerKG;
    }
    static double totalSetoran(double[] setoran){
        double total= 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    static int nasabahTerbanyak(double[]setoran){
        int terberat = 0;
        for (int i = 0; i < setoran.length; i++) {
            if (setoran[i] > setoran[terberat]) {
                terberat = i;
            }
        }
        return terberat;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKG = 3000.0;
        System.out.print("Masukkan jumlah nasabah: ");
        int nasabah = sc.nextInt();
        double[]dataSetoran = inputSetoran(nasabah, sc); 
        tampilSetoran(dataSetoran);
        System.out.println("\nSaldo Nasabah (3000/kg) ");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKG);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nberat setoran semua nasabah "+ totalBerat+" kg");
        int terbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\nnasabah dengan setoran terbanyak:");
        System.out.println("Nasabah ke-"+ (terbanyak +1)+ " sebanyak" + dataSetoran[terbanyak]);
    }
}
