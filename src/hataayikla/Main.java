package hataayikla;
import java.util.HashMap;
import java.util.Map;
public class Main {
    public static void main(String[] args) {
        DepoServisi depo = new DepoServisi();

        // Senaryo 1: Başarılı Sipariş
        System.out.println("--- 1. Deneme ---");
        islemYap(depo, "LAPTOP-01", 3);

        // Senaryo 2: Unchecked Exception (Yetersiz Stok)
        System.out.println("\n--- 2. Deneme ---");
        islemYap(depo, "TELEFON-02", 5);

        // Senaryo 3: Checked Exception (Olmayan Ürün)
        System.out.println("\n--- 3. Deneme ---");
        islemYap(depo, "TABLET-03", 1);
    }

    private static void islemYap(DepoServisi depo, String urunKodu, int adet) {
        try {
            // UrunBulunamadiException (Checked) yüzünden bu çağrı try-catch içine alınmak ZORUNDADIR.
            depo.siparisVer(urunKodu, adet);

        } catch (UrunBulunamadiException e) {
            // Checked exception yakalandı
            System.err.println("[HATA - ÜRÜN YOK]: " + e.getMessage());
            System.err.println("Aranan Ürün Kodu: " + e.getUrunKodu());

        } catch (YetersizStokException e) {
            // Unchecked exception yakalandı
            System.err.println("[HATA - STOK YETERSİZ]: " + e.getMessage());
            System.err.println("Mevcut Stok: " + e.getMevcutStok() + ", İstenen: " + e.getIstenenMiktar());
        }
    }
}
