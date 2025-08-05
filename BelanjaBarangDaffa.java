import java.util.Scanner;

public class BelanjaBarangDaffa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nama barang pertama = ");
        String barang1 = input.nextLine();
        System.out.println("Harga barang pertama = ");
        int harga1 = input.nextInt();
        input.nextLine();
        System.out.println("Nama barang kedua = ");
        String barang2 = input.nextLine();
        System.out.println("Harga barang kedua = ");
        int harga2 = input.nextInt();

        System.out.println("========================");
        System.out.println("Barang yang dibeli = "+barang1+" dan "+barang2);
        System.out.println("Harga = Rp."+harga1+"dan"+harga2);

    }
}
