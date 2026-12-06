import java.util.Scanner;
public class days96 {

    // Method non-void untuk menghitung luas persegi
    static int luaspersegi(int sisi){
        return sisi * sisi;
    }


public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    System.out.print("Masukkan panjang sisi : ");
    int sisi = input.nextInt();

    // Memanggil method dan menyimpan hasilnya
    int hasil = luaspersegi(sisi);

    System.out.println("Luas persegi : " + hasil);

    // Latihan: Menghitung Luas Persegi dengan Method Non-void berdasarkan parameternya

}

}
