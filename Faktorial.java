 
package praktikum8;

class Faktorial {
    int n;

    Faktorial(int n) {
        this.n = n;
    }

    int hitung() {
        int hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}


