 
package praktikum8;

public class Main7 {
    public static void main(String[] args) {
        int[] angka = new int[5];
        angka[0] = 6;

        Deret d = new Deret();
        d.kali2(angka);

        System.out.print("Deret = ");
        for (int a : angka) {
            System.out.print(a + " ");
        }
    }
}
