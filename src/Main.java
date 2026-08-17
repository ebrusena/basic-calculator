import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("======basit hesap makinesi=======");


        System.out.println("birinci sayıyı giriniz:");
        double sayi1= scanner.nextDouble();

        System.out.println("ikinci sayiyi giriniz;");
        double sayi2 = scanner.nextDouble();

        System.out.println("bir işlem seçiniz:(+,-,*,/):");
        char islem =scanner.next().charAt(0);
    }

}
