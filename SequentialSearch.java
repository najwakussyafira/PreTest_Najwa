    public class SequentialSearch {                    // (2) Kelas algoritma pencarian sekuensial (linear)

    /**
     * Mencari target di dalam array secara linear dari kiri ke kanan.
     * @param arr    array input
     * @param target nilai yang dicari
     * @return int[]{ indexDitemukanAtauMinusSatu, jumlahLangkahDibaca }
     */
    public int[] sequentialSearch(int[] arr, int target) { // (3) Method utama: kembalikan [index, langkah]
        if (arr == null || arr.length == 0) {              // (4) Guard clause: array kosong/null
            return new int[]{ -1, 0 };                     // (5) Tidak ketemu, 0 langkah
        }

        int steps = 0;                                     // (6) Counter berapa elemen yang dibaca
        for (int i = 0; i < arr.length; i++) {             // (7) Scan dari index 0 sampai akhir
            steps++;                                       // (8) Membaca arr[i] → tambah 1 langkah
            if (arr[i] == target) {                        // (9) Jika cocok
                return new int[]{ i, steps };              // (10) Kembalikan index & total langkah
            }
        }
        return new int[]{ -1, steps };                     // (11) Habis diskannya: tidak ketemu
    }
}                                                          // (12) Tutup kelas

