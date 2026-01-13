public class aktivitas2 {

    public static int binarySearch(int[] data, int key) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == key) {
                return mid; // Data ditemukan
            } else if (key < data[mid]) {
                high = mid - 1; // Cari di bagian kiri
            } else {
                low = mid + 1; // Cari di bagian kanan
            }
        }
        return -1; // Data tidak ditemukan
    }

    public static void main(String[] args) {
        int[] data = {5, 7, 23, 32, 34, 62};
        int cari = 23;

        int hasil = binarySearch(data, cari);

        System.out.println("Nilai yang dicari: " + cari);
        if (hasil != -1) {
            System.out.println("Data ditemukan pada indeks ke-" + hasil);
            System.out.println("Status: Ditemukan");
        } else {
            System.out.println("Data tidak ditemukan");
            System.out.println("Status: Tidak ditemukan");
        }
    }
}