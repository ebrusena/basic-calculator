import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("======basit hesap makinesi=======");


        System.out.println("birinci sayıyı giriniz:");
        double sayi1= scanner.nextDouble();

        System.out.println("bir işlem seçiniz:(+,-,*,/,!):");
        char islem =scanner.next().charAt(0);

        System.out.println("ikinci sayiyi giriniz;");
        double sayi2 = scanner.nextDouble();



        double sonuc =0;
        boolean gecerliIslem =true;

        switch (islem){
            case'+':
                sonuc= sayi1+sayi2;
                break;
            case'-':
                sonuc=sayi1-sayi2;
                break;

            case('*'):
                sonuc=sayi1*sayi2;
                break;

            case('/'):
                if(sayi2!=0){
                    sonuc=sayi1/sayi2;
                }else{
                    System.out.println("hata! bir sayı sıfıra bölünemez.");
                    gecerliIslem=false;

                }
                break;
            case '!':
                sonuc =faktoriyel((int) sayi1);//type casting
                break;
            default:
                System.out.println("hata geçersiz işlem girdiniz");
                gecerliIslem= false;





        }
        if(gecerliIslem){
            System.out.println("sonuç:"+sonuc);
        }
        scanner.close();
    }

    public static long faktoriyel(int n) {
        if (n < 0) {
            System.out.println("hata negatif sayıların faktoriyeli hesaplanamaz.");
            return -1;
        }
        long sonuc = 1;
        for (int i = 1; i<=n; i++){
            sonuc *=i;

        }
        return sonuc;

    }

}
