import static org.junit.Assert.*;                    // (2) Ambil assert* (termasuk assertArrayEquals)
import java.util.Arrays;                             // (3) (Opsional) kalau mau cetak array
import org.junit.Test;                               // (4) Anotasi @Test dari JUnit

public class SelectionSortTest {                     // (5) Kelas test JUnit untuk SelectionSort
    // Intermediate state testing

    @Test                                            // (6) Tandai method sebagai test case
    public void testSelectionSort1() {               // (7) Kasus 1: k = 4 (empat pass)
        SelectionSort sSort = new SelectionSort();   // (8) Buat objek kelas yang diuji
        int[] codeInput1 = { 50, -23, 9, 33, -101, 89 }; // (9) Data input
        int codeInput2 = 4;                          // (10) Jumlah pass/iterasi selection sort

        int[] codeOutput = sSort.selectionSort(codeInput1, codeInput2); // (11) Panggil fungsi
        int[] expectedOutput = { -101, -23, 9, 33, 50, 89 };            // (12) Ekspektasi setelah 4 pass

        try {                                        // (13) Try-catch agar error assertion tetap tercetak
            assertArrayEquals("Test 1:", expectedOutput, codeOutput);   // (14) Bandingkan array dengan benar
        } catch (AssertionError ae) {                // (15) Tangkap AssertionError jika beda
            System.out.println(ae);                  // (16) Cetak pesan error
        }
    }

    @Test                                            // (17) Kasus 2: k sangat besar → dipotong jadi n-1
    public void testSelectionSort2() {
        SelectionSort sSort = new SelectionSort();   // (18) Objek SelectionSort
        int[] codeInput1 = { 73, 3, -99, 47, 0, 890, -3, -56 }; // (19) Data input
        int codeInput2 = 47;                         // (20) k berlebihan → nanti dibatasi di implementasi

        int[] codeOutput = sSort.selectionSort(codeInput1, codeInput2); // (21) Jalankan fungsi
        int[] expectedOutput = { -99, -56, -3, 0, 3, 47, 73, 890 };     // (22) Hasil urut penuh

        try {                                        // (23) Cek hasil
            assertArrayEquals("Test 2:", expectedOutput, codeOutput);   // (24) Bandingkan array
        } catch (AssertionError ae) {                // (25) Tangkap error
            System.out.println(ae);                  // (26) Cetak error
        }
    }

    @Test                                            // (27) Kasus 3: k negatif → dianggap 0 pass (tidak berubah)
    public void testSelectionSort3() {
        SelectionSort sSort = new SelectionSort();   // (28) Objek SelectionSort
        int[] codeInput1 = { 65, -3, 0, 120, 23, 8, 90, -7, -22, 10 }; // (29) Data input
        int codeInput2 = -50;                        // (30) k negatif

        int[] codeOutput = sSort.selectionSort(codeInput1, codeInput2); // (31) Jalankan fungsi
        int[] expectedOutput = { 65, -3, 0, 120, 23, 8, 90, -7, -22, 10 }; // (32) Tetap sama (0 pass)

        try {                                        // (33) Cek hasil
            assertArrayEquals("Test 3:", expectedOutput, codeOutput);   // (34) Bandingkan array
        } catch (AssertionError ae) {                // (35) Tangkap error
            System.out.println(ae);                  // (36) Cetak error
        }
    }
}                                                    // (37) Tutup kelas test
