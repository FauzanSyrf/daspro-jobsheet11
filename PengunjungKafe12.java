static void daftarPengunjung(String... namaPengunjung) {
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- "+ nama);
    }
}
public static void main(String[] args) {
    String[] tamu = {"Ali","Budi","Citra"};
    daftarPengunjung(tamu);
    int total1 = hitungTotalBelanja(10000);
    System.out.println("Total belanja 1 argumen: "+total1);
    int total3 = hitungTotalBelanja(10000, 15000, 20000);
    System.out.println("Total belanja 3 argumen: "+ total3);
    int total5 = hitungTotalBelanja(10000, 10000, 5000, 30000, 15000);
    System.out.println("Total belanja 5 argumen: "+ total5);
}
public static int hitungTotalBelanja(int... harga){
    int total = 0;
    for (int i : harga) {
        total += i;
    }
    return total;
}