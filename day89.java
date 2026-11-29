import java.util.Scanner;
public class days89 {
    //  Membuat method non-void dengan tipe data int
    static int tambah(int angka1, int angka2){
       
        // Menjumlahkan kedua angka dan mengembalikan hasilnya
        return angka1 + angka2;

    }
public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    // Meminta pengguna memasukkan angka pertama
    System.out.print("Masukkan angka pertama : ");
    int a = input.nextInt();

    // Meminta pengguna memasukkan angka kedua
    System.out.print("Masukkan angka kedua : ");
    int b = input.nextInt();

    // Memanggil method tambah dan menyimpan hasilnya
    int hasil = tambah(a, b);

    // Menampilkan hasil penjumlahan
    System.out.println("Hasil penjumlahan : " + hasil);

    // Method non-void

    }
}
