 
package praktikum8;

class Kasir {
    double harga;
    int jumlah;
    double diskon;

     
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

   
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double total() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }
}

