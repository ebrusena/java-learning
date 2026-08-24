package hataayikla;

// 1. CHECKED EXCEPTION (Exception sınıfından türetilir)
public class UrunBulunamadiException extends Exception {
    private String urunKodu;

    public UrunBulunamadiException(String mesaj, String urunKodu) {
        super(mesaj);
        this.urunKodu = urunKodu;
    }

    public String getUrunKodu() {
        return urunKodu;
    }
}
