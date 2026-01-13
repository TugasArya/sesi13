import java.util.Scanner;

public class aktivitas5 {
    public static void main(String[] args) {
        int[] nilaiMahasiswa = {60, 75, 80, 85, 90, 95, 100};
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai yang ingin dicari: ");
        int target = input.nextInt();

        int low = 0;
        int high = nilaiMahasiswa.length - 1;
        int langkah = 0;
        int hasilIndeks = -1;

        while (low <= high) {
            langkah++;
            int mid = (low + high) / 2;

            if (nilaiMahasiswa[mid] == target) {
                hasilIndeks = mid;
                break;
            } else if (target < nilaiMahasiswa[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("--- Hasil Pencarian ---");
        if (hasilIndeks != -1) {
            System.out.println("Status: Ditemukan");
            System.out.println("Indeks ditemukan: " + hasilIndeks);
        } else {
            System.out.println("Status: Tidak ditemukan");
        }
        System.out.println("Jumlah langkah pencarian: " + langkah);
    }
}
