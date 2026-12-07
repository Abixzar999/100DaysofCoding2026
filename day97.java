import java.util.Scanner;
public class DAYS97 {
     static void hitungmundur(int angka){
            
        
    // Mengecek apakah angka sudah mencapai 0
    if ( angka == 0){

        // Menghentikan method jika angka sudah 0
        return;
    }
     
    // Menampilkan angka saat ini
    System.out.println(angka);
    
        // Memanggil method hitungmundur kembali
        // Angka dikurangi 1 setiap kali method dipanggil
        // Setelah dipanggil, program kembali memeriksa kondisi if
        hitungmundur(angka - 1);
     
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
    
        // memasukkan angka awal
        System.out.print("Masukkan angka : ");
        int angka = input.nextInt();
    
        System.out.println("\nHasil hitung mundur");
    
        
        // Memanggil method hitungmundur dengan angka dari inputan
        hitungmundur(angka);
    
    // Method Rekursif

    }
    
}

