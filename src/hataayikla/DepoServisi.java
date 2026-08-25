package hataayikla;
import java.util.HashMap;
import java.util.Map;

public class DepoServisi {
    // Ürün Kodu -> Stok Miktarı
    private Map<String, Integer> stok = new HashMap<>();

    public DepoServisi() {
        stok.put("LAPTOP-01", 5);
        stok.put("TELEFON-02", 2);
    }

    // Checked exception fırlattığı için metoda 'throws UrunBulunamadiException' eklenir.
    public void siparisVer(String urunKodu, int adet) throws UrunBulunamadiException {
        // 1. Kontrol: Ürün depoda var mı?
        if (!stok.containsKey(urunKodu)) {
            throw new UrunBulunamadiException(
                    "Sistemde bu koda ait ürün bulunamadı!", urunKodu
            );
        }

        int mevcutStok = stok.get(urunKodu);

        // 2. Kontrol: Stok yeterli mi? (Unchecked olduğu için throws yazmaya gerek yok)
        if (adet > mevcutStok) {
            throw new YetersizStokException(
                    "Yetersiz stok nedeniyle sipariş oluşturulamadı.",
                    mevcutStok,
                    adet
            );
        }

        // Sipariş başarılı
        stok.put(urunKodu, mevcutStok - adet);
        System.out.println("Sipariş başarılı! Kalan stok: " + (mevcutStok - adet));
    }


}
