public class Day97 {

    static void hitung(int angka) {
        if (angka == 0) {
            return;
        }

        System.out.println(angka);
        hitung(angka - 1);
    }

    public static void main(String[] args) {
        hitung(5);
    }
}
