 
package praktikum8;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int n = sc.nextInt();

        Biner b = new Biner(n);
        System.out.println("Biner = " + b.konversi());
    }
}