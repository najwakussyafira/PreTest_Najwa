import java.util.Arrays;                              // (2) Untuk menyalin array agar input asli tidak berubah

public class SelectionSort {                          // (3) Kelas SelectionSort

    // Selection sort "parsial": lakukan k pass.
    // k < 0 → 0 pass (tidak mengubah array), k > n-1 → diset n-1 (urut penuh).
    public int[] selectionSort(int[] arr, int k) {    // (4) Method utama: terima array & jumlah pass
        int n = arr.length;                            // (5) Panjang array

        if (k < 0) k = 0;                              // (6) Amankan k negatif
        if (k > n - 1) k = n - 1;                      // (7) Batasi k agar tidak berlebihan

        int[] a = Arrays.copyOf(arr, n);               // (8) Salin array agar input asli tidak dimodifikasi

        for (int i = 0; i < k; i++) {                  // (9) Lakukan pass dari i=0 s.d. k-1
            int minIdx = i;                            // (10) Asumsikan posisi i adalah yang terkecil
            for (int j = i + 1; j < n; j++) {          // (11) Cari elemen terkecil di sisa bagian kanan
                if (a[j] < a[minIdx]) {                // (12) Jika ketemu yang lebih kecil
                    minIdx = j;                        // (13) Simpan indeks minimum baru
                }
            }
            // (14) Tukar elemen di i dengan elemen terkecil yang ditemukan
            int tmp = a[i];
            a[i] = a[minIdx];
            a[minIdx] = tmp;
        }

        return a;                                      // (15) Kembalikan hasil (parsial/akhir)
    }
}                                                      // (16) Tutup kelas

