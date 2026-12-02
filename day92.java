import java.util.Scanner;
public class days92 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
    
        // Meminta angka desimal
        System.out.print("Masukkan angka desimal : ");
        double angka = input.nextDouble();
    
        // Membulatkan angka menggunakan ceil
        System.out.println("Ceil : " + Math.ceil(angka));
        
        // Membulatkan angka menggunakan floor
        System.out.println("Floor : " + Math.floor(angka));
        
        // Membulatkan angka menggunakan round
        System.out.println("Round : " + Math.round(angka));
    
    
        // Method ceil(), floor() dan round()
    
    }
}
