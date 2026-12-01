import java.util.Scanner;
public class days91 {
    // Method untuk mengalikan dua angka
    static int kali(int a, int b){
        return a * b;
    }
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    // Memasukkan angka
    System.out.print("Masukkan angka : ");
    int angka1 = input.nextInt();

    // Memasukkan angka
    System.out.print("Masukkan angka lagi : ");
    int angka2 = input.nextInt();

    // Mengirim angka ke method kali
    int hasil = kali(angka1, angka2);


    // Menampilkan hasil
    System.out.println("Hasil : " + hasil);
   
    // Keyword return

    }
}
