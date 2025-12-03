
package praktikum8;

class RataRata {
    int[] nilai;

    RataRata(int[] nilai) {
        this.nilai = nilai;
    }

    double hitung() {
        int total = 0;
        for (int n : nilai) total += n;
        return (double) total / nilai.length;
    }
}
