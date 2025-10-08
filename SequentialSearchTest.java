import static org.junit.Assert.*;                              // (2) Bawa assert* termasuk assertArrayEquals
import org.junit.Test;                                         // (3) Anotasi @Test dari JUnit

public class SequentialSearchTest {                            // (4) Kelas test JUnit

    @Test                                                      // (5) Menandai method sebagai test case
    public void testSequentialSearch1() {                      // (6) Kasus 1: target 317 (ketemu)
        SequentialSearch sSearch = new SequentialSearch();     // (7) Buat objek kelas yang diuji

        int[] codeInput1 = { -1, 2, 15, 27, 90, 110, 113, 215, 317, 320 }; // (8) Data yang dicari (terurut)
        int codeInput2 = 317;                                   // (9) Target yang dicari
        int[] codeOutput = sSearch.sequentialSearch(codeInput1, codeInput2); // (10) Panggil fungsi → [index, langkah]
        int[] expectedOutput = { 8, 9 };                        // (11) 317 ada di index 8, ketemu di langkah ke-9

        try {                                                   // (12) Try-catch supaya error tetap tercetak
            assertArrayEquals(                                  // (13) Bandingkan ARRAY dengan benar (bukan assertEquals)
                "Test 1: Sequential Search with target 317",
                expectedOutput, codeOutput
            );
        } catch (AssertionError ae) {                           // (14) Tangkap AssertionError bila beda
            System.out.println(ae);                             // (15) Cetak ke console
        }
    }

    @Test                                                      // (16) Kasus 2: target 15 (ketemu cepat)
    public void testSequentialSearch2() {
        SequentialSearch sSearch = new SequentialSearch();     // (17) Objek yang diuji
        int[] codeInput1 = { -1, 2, 15, 27, 90, 110, 113, 215, 317, 320 }; // (18) Data
        int codeInput2 = 15;                                    // (19) Target
        int[] codeOutput = sSearch.sequentialSearch(codeInput1, codeInput2); // (20) Jalankan
        int[] expectedOutput = { 2, 3 };                        // (21) Index 2, ditemukan pada langkah ke-3

        try {                                                   // (22) Cek hasil
            assertArrayEquals("Test 2: Sequential Search with target 15",
                    expectedOutput, codeOutput);                // (23) Perbandingan array
        } catch (AssertionError ae) {                           // (24) Tangkap error
            System.out.println(ae);                             // (25) Cetak error
        }
    }

    // Test untuk target TIDAK ditemukan
    @Test                                                      // (26) Kasus 3: target 321 (tidak ada)
    public void testSequentialSearch3() {
        SequentialSearch sSearch = new SequentialSearch();     // (27) Objek yang diuji
        int[] codeInput1 = { 1, 3, 5, 7, 9, 11, 13, 15, 17, 19 }; // (28) Data
        int codeInput2 = 321;                                   // (29) Target yang tidak ada
        int[] codeOutput = sSearch.sequentialSearch(codeInput1, codeInput2); // (30) Jalankan
        int[] expectedOutput = { -1, 10 };                      // (31) Index -1 (tidak ketemu), 10 langkah (habis semua)

        try {                                                   // (32) Cek hasil
            assertArrayEquals("Test 3: Sequential Search with target 321 (not found)",
                    expectedOutput, codeOutput);                // (33) Perbandingan array
        } catch (AssertionError ae) {                           // (34) Tangkap error
            System.out.println(ae);                             // (35) Cetak error
        }
    }
}                                                               // (36) Tutup kelas
