import java.util.Scanner;
public class days98 {

    // Method rekursif Fibonacci
    static int fibonacci(int angka){
        
        // Kondisi dasar pertama
        if (angka == 1){
            return 1;
        }
    
        // Kondisi dasar kedua
        if (angka == 2){
            return 1;
        }
    
        // Menjumlahkan dua angka Fibonacci sebelumnya
        return fibonacci(angka - 1) + fibonacci(angka - 2);
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        // Meminta jumlah deretan Fibonacci
        System.out.print("Masukkan jumlah deretan : ");
        int n = input.nextInt();

        System.out.println("\nDeretan Fibonacci : ");

        // Mengulang dari angka pertama sampai N
        for (int i = 1; i <= n; i++){

            // Memanggil method Fibonacci
            System.out.print(fibonacci(i) + " ");
        }

        // Latihan: Deretan Fibonacci dari 1-N dengan Method Rekursif

    }
}
