package hataayikla;

public class TryCatchFinallyOrnek {
    static void main(String[] args) {
        System.out.println("program başladı.");

        try {
            int sayi1 = 10;
            int sayi2 = 0;//0a bölme hatası olşturcaz.

            int sonuc = sayi1/ sayi2;
            System.out.println("sonuç:"+sonuc);

        }catch (ArithmeticException e){
            System.out.println("Yakalanan hata : bir sayı 0 a bölünemez!  ("+e.getMessage()+")");

        }finally {
            System.out.println("Finally bloğu çalıştı : hatalar ayıklandı");
        }
        System.out.println("program sorunsuz bir şekilde sonlandı.");
    }
}
