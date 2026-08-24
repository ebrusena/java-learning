package hataayikla;


// 2. UNCHECKED EXCEPTION (RuntimeException sınıfından türetilir)
public class YetersizStokException extends RuntimeException {
    private int mevcutStok;
    private int istenenMiktar;

    public YetersizStokException(String mesaj, int mevcutStok, int istenenMiktar) {
        super(mesaj);
        this.mevcutStok = mevcutStok;
        this.istenenMiktar = istenenMiktar;
    }

    public int getMevcutStok() {
        return mevcutStok;
    }

    public int getIstenenMiktar() {
        return istenenMiktar;
    }
}
