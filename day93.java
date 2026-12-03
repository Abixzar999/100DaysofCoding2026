import java.util.Scanner;
public class hari93 {

    // Method void dengan parameter nama
    static void panggil (String nama) {
        System.out.println("Halo kak, " + nama);
        System.out.println("Apa kabar?");
    }

public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    // Meminta nama pengguna
    System.out.print("Masukkan nama anda : ");
    String nama = input.nextLine();

    // Memanggil method panggil
    panggil(nama);    


    // Latihan: Mencetak dengan Method Void


    }
}   

