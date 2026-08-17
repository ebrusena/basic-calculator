import java.util.Scanner;

public class Main {
    // 1. DÜZELTME: 'public' eklendi
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("======basit hesap makinesi=======");

        System.out.println("birinci sayıyı giriniz:");
        double sayi1 = scanner.nextDouble();

        System.out.println("bir işlem seçiniz:(+,-,*,/,!,f):");
        char islem = scanner.next().charAt(0);

        // 2. DÜZELTME: 'if' bloğu tam buraya yazılıyor
        double sayi2 = 0;
        if (islem != '!' && islem != 'f') {
            System.out.println("ikinci sayiyi giriniz;");
            sayi2 = scanner.nextDouble();
        }

        double sonuc = 0;
        boolean gecerliIslem = true;

        switch (islem) {
            case '+':
                sonuc = sayi1 + sayi2;
                break;
            case '-':
                sonuc = sayi1 - sayi2;
                break;
            case '*':
                sonuc = sayi1 * sayi2;
                break;
            case '/':
                if (sayi2 != 0) {
                    sonuc = sayi1 / sayi2;
                } else {
                    System.out.println("hata! bir sayı sıfıra bölünemez.");
                    gecerliIslem = false;
                }
                break;
            case '!':
                sonuc = faktoriyel((int) sayi1); // type casting
                break;
            // 3. DÜZELTME: 'case 'f'' tam buraya eklendi
            case 'f':
                sonuc = fibonnaci((int) sayi1);
                break;
            default:
                System.out.println("hata geçersiz işlem girdiniz");
                gecerliIslem = false;
        }

        if (gecerliIslem) {
            System.out.println("sonuç: " + sonuc);
        }
        scanner.close();
    }

    public static long faktoriyel(int n) {
        if (n < 0) {
            System.out.println("hata negatif sayıların faktoriyeli hesaplanamaz.");
            return -1;
        }
        long sonuc = 1;
        for (int i = 1; i <= n; i++) {
            sonuc *= i;
        }
        return sonuc;
    }

    public static long fibonnaci(int n) {
        if (n <= 0) {
            System.out.println("hata! lütfen 0 dan büyük bi sayı giriniz");
            return -1;
        }
        if (n == 1) return 0;
        if (n == 2) return 1;

        long a = 0;
        long b = 1;
        long c = 0;
        System.out.print("fibonnacci serisi: " + a + " " + b);

        // 4. DÜZELTME: i <= n yapıldı ve kaydırma mantığı eklendi
        for (int i = 3; i <= n; i++) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
        System.out.println();
        return c;
    }
}