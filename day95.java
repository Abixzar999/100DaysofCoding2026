import java.util.Scanner;
public class days95 {
    
    // Method untuk penjumlahan
    static double tambah(double a, double b){
        return a + b;
    }

    // Method untuk pengurangan
    static double kurang(double a, double b){
        return a - b;
    }

    // method untuk perkalian
    static double kali(double a, double b){
        return a * b;
    }

    // method untuk pembagian
    static double bagi(double a, double b){
        return a / b;
    }

public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    // Memasukkan angka pertama
    System.out.print("Masukkan angka pertama : ");
    double angka1 = input.nextDouble();

    // Memasukkan angka kedua
    System.out.print("Masukkan angka kedua : ");
    double angka2 = input.nextDouble();

    
    // Memanggil method dan menerima hasilnya
    double hasiltambah = tambah(angka1, angka2);
    double hasilkurang = kurang(angka1, angka2);
    double hasilkali = kali(angka1, angka2);

    // Menampilkan hasil
    System.out.println("\n===== HASIL PERHITUNGAN =====");
    System.out.println("Penjumlahan : " + hasiltambah);
    System.out.println("pengurangan : " + hasilkurang);
    System.out.println("Perkalian   : " + hasilkali);

    // Memeriksa pembagian dengan nol
    if (angka2 != 0){
        double hasilbagi = bagi(angka1, angka2);
        System.out.println("pembagian   : " + hasilbagi);
    } else {
        System.out.println("pembagian   : tidak bisa dibagi 0 ");
    }


}


    // Latihan: Menghitung Penjumlahan, Pengurangan, Perkalian dan Pembagian dengan Method Non-void
}
