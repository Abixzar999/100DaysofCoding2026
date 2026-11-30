import java.util.Scanner;
public class days90 {
    
    // Method dengan parameter nama
    static void sapa(String nama){
        System.out.println("Halo, " + nama);
        System.out.println("Selamat Malam");

    }
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    // Meminta nama pengguna
    System.out.print("Masukkan nama : ");
    String nama = input.nextLine();


    // Mengirim nama ke method sapa
    sapa(nama);

    // Parameter method
    
    }
}


