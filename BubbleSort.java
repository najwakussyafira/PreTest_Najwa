import java.util.Arrays;                      // (2) Dipakai untuk copy array (biar input asli tak berubah)

public class BubbleSort {                     // (3) Kelas yang berisi metode bubble sort parsial (k iterasi)

    public int[] bubbleSort(int[] arr, int k) {  // (4) Metode: menerima array & jumlah iterasi k
        int n = arr.length;                      // (5) Simpan panjang array

        if (k < 0) k = 0;                        // (6) Amankan k negatif → 0 (tidak ada iterasi)
        if (k > n - 1) k = n - 1;                // (7) Batasi k agar tidak lebih dari maksimum perlu

        int[] a = Arrays.copyOf(arr, n);         // (8) Salin input agar tidak memodifikasi array asli

        for (int pass = 0; pass < k; pass++) {   // (9) Lakukan bubble pass sebanyak k kali
            for (int i = 0; i < n - 1 - pass; i++) { // (10) Loop pasangan elemen yang tersisa
                if (a[i] > a[i + 1]) {               // (11) Jika urutannya salah (naik)
                    int tmp = a[i];                   // (12) Tukar elemen
                    a[i] = a[i + 1];                  // (13) Geser ke kiri
                    a[i + 1] = tmp;                   // (14) Geser ke kanan
                }
            }
        }
        return a;                                 // (15) Kembalikan array hasil (parsial/akhir)
    }
}                                                // (16) Tutup kelas
