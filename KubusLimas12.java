import java.util.Scanner;

public class KubusLimas12 {
    public static int LuasPersegi(int sisi){
        return sisi * sisi;
    }
    public static int VolumeKubus(int sisi2){
        return sisi2 *sisi2*sisi2;
    }
    public static int luasPermukaankubus(int sisi3){
        return 6 * LuasPersegi(sisi3);
    }
    public static double volumeLimasPersegi(int sisi4,int tinggi){
        return LuasPersegi(sisi4) * tinggi / 3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nomer;
        do {
            System.out.println("Menu Perhitungan");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih angka perhitungan: ");
            nomer = sc.nextInt();
        
        
        switch (nomer) {
            case 1:
                System.out.print("masukkan panjang sisi: ");
                int sisi = sc.nextInt();
                System.out.println("Luas persegi: "+ LuasPersegi(sisi));
                break;
            case 2:
                System.out.print("masukkan panjang sisi: ");
                int sisi2 = sc.nextInt();
                System.out.println("volume kubus: "+ sisi2);
                break;
            case 3:
                System.out.print("masukkan panjang sisi: ");
                int sisi3 = sc.nextInt();
                System.out.println("Luas permukaan kubus: "+ sisi3);
                break;
            case 4:
                System.out.print("Masukkan panjang sisi: ");
                int sisi4 = sc.nextInt();
                System.out.print("masukkan tinggi limas: ");
                int tinggi  = sc.nextInt();
                System.out.println("Volule limas persegi: "+ sisi4);
                break;
            case 0:
                System.out.println("program selesai");
                break;
            default:
                System.out.println("pilihan tidak valid, masukkan angka kembali");
                
            }
        } while (nomer != 0);
    }

}
