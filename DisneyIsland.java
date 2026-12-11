
import java.util.Scanner;

public class DisneyIsland {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Umur, Tinggi, Tarif = 0;

        System.out.print("Umur   : ");
        Umur = sc.nextInt();

        System.out.print("Tinggi : ");
        Tinggi = sc.nextInt();

        if (Umur < 1) {
            System.out.println("Di Larang Masuk");
        }
        else if (Umur < 3) {
            Tarif = 30000;

            if (Umur >= 2 && Tinggi > 70) {
                Tarif += 10000;
            }
        }
        else if (Umur < 7) {
            Tarif = 40000;

            if (Tinggi > 120) {
                Tarif += 15000;
            }
        }
        else if (Umur < 10) {
            Tarif = 50000;

            if (Tinggi > 150) {
                Tarif += 20000;
            }
        }
        else {
            Tarif = 80000;
        }

        if (Umur >= 1) {
            System.out.println("Total Tarif Anda Adalah " + Tarif);
        }

        sc.close();
    }
}
