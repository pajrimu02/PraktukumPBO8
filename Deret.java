 
package praktikum8;

class Deret {
    void kali2(int[] data) {
        for (int i = 1; i < data.length; i++) {
            data[i] = data[i - 1] * 2;
        }
    }
}
