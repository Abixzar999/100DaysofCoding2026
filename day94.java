import java.util.Scanner;
public class days94 {

    // Method void untuk mencetak nama
    static void hai(String nama){
        System.out.println("Halo, " + nama);
        System.out.println("Saya sedang belajar java");
    }
public static void main(String[] args){
    Scanner input = new Scanner(System.in);


    // Meminta nama pengguna
    System.out.print("Masukkan nama : ");
    String nama = input.nextLine();

    // Mengirim nama ke parameter method
    hai(nama);

    // Latihan: Mencetak Berdasarkan Parameter Method Void


}
}
