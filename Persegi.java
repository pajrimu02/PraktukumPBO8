 
package praktikum8;

class Persegi {
    int panjang, lebar;

    Persegi(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int luas() {
        return panjang * lebar;
    }
}

class Hitam {
    static int luasHitam(Persegi luar, Persegi dalam) {
        return luar.luas() - dalam.luas();
    }
}
