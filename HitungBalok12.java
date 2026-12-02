import java.util.Scanner;

public class HitungBalok12 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int L, vol, Lp;

       int[][] balok = {
            {4, 3, 5},   
            {6, 4, 2},   
            {10, 5, 3}   
        };

        for (int i = 0; i < balok.length; i++) {
            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        Lp = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan balok adalah "+ Lp);

        input.close();
    }
    }
    public static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t)+ hitungLuas(l, t));
        return luasPermukaan;
    }
}