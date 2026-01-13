public class aktivitas3 {

    public static int binarySearch(int[] data, int key) {
        int low = 0;
        int high = data.length - 1;
        int langkah = 1;

        System.out.println("Memulai pencarian untuk nilai: " + key);
        
        while (low <= high) {
            int mid = (low + high) / 2;

            System.out.println("Langkah " + langkah + ": Low=" + low + ", High=" + high + ", Mid=" + mid);
            langkah++;

            if (data[mid] == key) {
                return mid; 
            } else if (key < data[mid]) {
                high = mid - 1; 
            } else {
                low = mid + 1; 
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {5, 7, 23, 32, 34, 62};
        int cari = 23;

        int hasil = binarySearch(data, cari);

        if (hasil != -1) {
            System.out.println("Data ditemukan pada indeks ke-" + hasil);
        } else {
            System.out.println("Data tidak ditemukan");
        }
    }
}