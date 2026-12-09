import java.util.Scanner;
public class days99{

    // Method untuk mengecek bilangan prima
    static boolean prima(int angka){
        
        
        // Angka kurang dari 2 bukan bilangan prima
        if (angka < 2) {
            return false;
        }

        // Mengecek apakah angka bisa dibagi angka lain
        for (int i = 2; i < angka; i++){
            if(angka % i == 0 ) {
                return false;
            }
        }
    
        // Jika tidak bisa dibagi angka lain, berarti prima
        return true;
    }


    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
    
        System.out.print("Masukkan angka prima : ");
        int n = input.nextInt();
    
        System.out.println("Deretan bilagan prima");

        // Mengulang angka dari 1 sampai N
        for (int i = 1; i <= n;i++){
            
            // Memanggil method prima
            if (prima(i)){
                System.out.print(i + " ");
            }
        }
    
    
        // Latihan: Deretan Bilangan Prima dari 1-N
    
    
    
    }




}
