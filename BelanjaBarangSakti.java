import java.util.Scanner;

public class BelanjaBarangSakti {
   public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    System.out.println("Nama Barang 1");
    String nama1 = input.nextLine();
    System.out.println("Harga Barang 1");
    double harga1 = input.nextDouble();


    System.out.println("Nama Barang 2");
    String nama2 = input.next();
    System.out.println("Harga Barang 2");
    double harga2 = input.nextDouble();

    System.out.println("Belanjaan: " + nama1 + " Dan " + nama2 + " Harga: " + harga1 + " Dan " + harga2
    + " Total: " + (harga1 + harga2));
   } 
}