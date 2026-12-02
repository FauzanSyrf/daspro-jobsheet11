public class HitungBalok12 {
    public static void main(String[] args) {
        // Balok 1: p = 4, l = 3, t = 5
        int p1 = 4, l1 = 3, t1 = 5;
        int lp1 = 2 * ((p1 * l1) + (p1 * t1) + (l1 * t1));
        int vol1 = p1 * l1 * t1;
        System.out.println("=== Balok ke-1 (" + p1 + " x " + l1 + " x " + t1 + ") ===");
        System.out.println("Luas Permukaan : " + lp1);
        System.out.println("Volume         : " + vol1);
        System.out.println();

        // Balok 2: p = 6, l = 4, t = 2
        int p2 = 6, l2 = 4, t2 = 2;
        int lp2 = 2 * ((p2 * l2) + (p2 * t2) + (l2 * t2));
        int vol2 = p2 * l2 * t2;
        System.out.println("=== Balok ke-2 (" + p2 + " x " + l2 + " x " + t2 + ") ===");
        System.out.println("Luas Permukaan : " + lp2);
        System.out.println("Volume         : " + vol2);
        System.out.println();

        // Balok 3: p = 10, l = 5, t = 3
        int p3 = 10, l3 = 5, t3 = 3;
        int lp3 = 2 * ((p3 * l3) + (p3 * t3) + (l3 * t3));
        int vol3 = p3 * l3 * t3;
        System.out.println("=== Balok ke-3 (" + p3 + " x " + l3 + " x " + t3 + ") ===");
        System.out.println("Luas Permukaan : " + lp3);
        System.out.println("Volume         : " + vol3);
    }
}