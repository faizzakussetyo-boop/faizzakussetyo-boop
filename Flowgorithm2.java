import java.util.Scanner;

public class Flowgorithm2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double massa, kecepatan, ketinggian, potensial, kinetik, mekanik;
        System.out.print("Masukkan Massa =");
        massa = input.nextDouble();
        System.out.print("Masukkan Kecepatan =");
        kecepatan = input.nextDouble();
        System.out.print("Masukkan Ketinggian=");
        ketinggian = input.nextDouble();

        potensial = massa*10*ketinggian;
        kinetik   = massa*kecepatan*1/2;
        mekanik   = potensial + kinetik;

        System.out.println("Energi Potensial = " + potensial);
        System.out.println("Energi Kinetik = " + kinetik);
        System.out.println("Energi Mekanik = " + mekanik);
 
    }
}
