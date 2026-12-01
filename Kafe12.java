import java.util.Scanner;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    boolean isMember = true;
    Menu("Andi", isMember);

    System.out.print("Berapa menu yang ingin dipesan: ");
    int menuDipesan = sc.nextInt();
    int totalSemua=0;
    for (int i = 0; i < menuDipesan; i++) {
        System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();
        int subTotal = hitungTotalHarga12(pilihanMenu, banyakItem);
        totalSemua += subTotal;
        System.out.println("Total harga untuk pesanan Anda: Rp"+ subTotal);
        
    }
    sc.nextLine();
    System.out.print("Masukkan kode promo (misal DISKON50 / DISKON30): ");
    String kodePromo = sc.nextLine();
    double besarDiskon = hitungDiskon(totalSemua, kodePromo, isMember);
    double totalBayar = totalSemua - besarDiskon;
    System.out.println("Total harga seluruh pesanan Anda: Rp."+ totalSemua);
    System.out.println("Besar diskon: Rp."+ besarDiskon);
    System.out.println("Total pembayaran pesanan Anda: Rp."+ totalBayar);
    }
    
public static void Menu(String namaPelanggan, boolean isMember) {
    System.out.println("Selamat datang, "+ namaPelanggan + "!");

    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian");
    }

    System.out.println("===== MENU RESTO KAFE =====");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuccino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("===========================");
    System.out.println("Silakan pilih menu yang Anda inginkan.");
}   
public static int hitungTotalHarga12(int pilihanMenu, int banyakItem) {
    int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
    
    int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
    return hargaTotal;
}

public static double hitungDiskon(int total, String kodePromo, boolean isMember){
    int diskonPromo = 0;
        if ("DISKON50".equals(kodePromo)) {
            diskonPromo = total * 50 / 100;
        } else if ("DISKON30".equals(kodePromo)) {
            diskonPromo = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        int diskonMember = 0;
        if (isMember) {
            diskonMember = total * 10 / 100;
        }
        return diskonPromo + diskonMember;
}