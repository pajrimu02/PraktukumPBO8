 
package praktikum8;

import java.util.Scanner;

 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        int x = sc.nextInt();

        Faktorial f = new Faktorial(x);
        System.out.println("Faktorial = " + f.hitung());
    }
}