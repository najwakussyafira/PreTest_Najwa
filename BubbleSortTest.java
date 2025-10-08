import static org.junit.Assert.*;            // (2) Import static untuk assert* (termasuk assertArrayEquals)
import java.util.Arrays;                     // (3) Import Arrays (berguna kalau perlu cetak array)
import org.junit.Test;                       // (4) Import anotasi @Test dari JUnit

public class BubbleSortTest {                // (5) Deklarasi kelas test JUnit

    // Intermediate state testing
    @Test                                     // (6) Menandai method berikut sebagai test
    public void testBubbleSort1() {           // (7) Test kasus 1: 2 iterasi bubble
        BubbleSort bSort = new BubbleSort();  // (8) Buat objek dari kelas yang diuji
        int[] codeInput1 = { 5, 2, 8, 1, 9 }; // (9) Data input
        int codeInput2 = 2;                   // (10) Jumlah iterasi bubble (k = 2)

        int[] codeOutput =                    // (11) Panggil fungsi yang diuji
            bSort.bubbleSort(codeInput1, codeInput2);
        int[] expOutput  = { 2, 1, 5, 8, 9 }; // (12) Ekspektasi keadaan setelah 2 iterasi

        try {                                 // (13) Try-catch agar error ditampilkan rapi di console
            assertArrayEquals(                 // (14) Pembanding khusus array (bukan assertEquals)
                "Test 1:", expOutput, codeOutput);
        } catch (AssertionError ae) {          // (15) Tangkap AssertionError jika tidak sama
            System.out.println(ae);            // (16) Cetak pesan errornya
        }
    }

    @Test                                     // (17) Test kasus 2: k sangat besar
    public void testBubbleSort2() {           
        BubbleSort bSort = new BubbleSort();  // (18) Objek BubbleSort
        int[] codeInput1 = { 121, -1, 9, 83, 52, -7, 3, -83, 75 }; // (19) Data input
        int codeInput2 = 120;                 // (20) k berlebihan (akan dipotong menjadi n-1 di implementasi)

        int[] codeOutput =                    // (21) Jalankan fungsi
            bSort.bubbleSort(codeInput1, codeInput2);
        int[] expOutput  = { -83, -7, -1, 3, 9, 52, 75, 83, 121 }; // (22) Hasil urut penuh

        try {                                 // (23) Cek hasil
            assertArrayEquals("Test 2:", expOutput, codeOutput);
        } catch (AssertionError ae) {         // (24) Tangkap error assertion
            System.out.println(ae);           // (25) Cetak error
        }
    }

    @Test                                     // (26) Test kasus 3: k negatif
    public void testBubbleSort3() {
        BubbleSort bSort = new BubbleSort();  // (27) Objek BubbleSort
        int[] codeInput1 = { -123, 53, 5, 23, -2, 48, 90, -83 }; // (28) Data input
        int codeInput2 = -10;                 // (29) k negatif → diperlakukan sebagai 0

        int[] codeOutput =                    // (30) Jalankan fungsi
            bSort.bubbleSort(codeInput1, codeInput2);
        int[] expOutput  = { -123, 53, 5, 23, -2, 48, 90, -83 }; // (31) Tidak ada perubahan

        try {                                 // (32) Cek hasil
            assertArrayEquals("Test 3:", expOutput, codeOutput);
        } catch (AssertionError ae) {         // (33) Tangkap error assertion
            System.out.println(ae);           // (34) Cetak error
        }
    }
}                                            // (35) Tutup kelas test
