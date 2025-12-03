 
package praktikum8;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Angka: ");
        int a = s.nextInt();

        System.out.print("Pangkat: ");
        int p = s.nextInt();

        Pangkat pk = new Pangkat(a, p);
        System.out.println("Hasil = " + pk.hitung());
    }
}