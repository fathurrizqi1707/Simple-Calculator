import java.util.Scanner;

public class Laprak1Pemdas {
public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
  System.out.print("Masukkan Operator Pertama :");
    int operasi1 = scan.nextInt();
    System.out.print("Masukkan Operator Kedua :");
    int operasi2 = scan.nextInt();

    System.out.println("Hasil pejumlahan : " + (operasi1 + operasi2));
    System.out.println("Hasil pengurangan : " + (operasi1 - operasi2));
    System.out.println("Hasil perkalian   : " + (operasi1 * operasi2));
    System.out.println("Hasil pembagian   : " + (operasi1 / operasi2));

    }

}
