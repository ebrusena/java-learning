package hataayikla;
import java.io.IOException;
import java.nio.file.Path; // adres sınıfı
import java.nio.file.Files; // işlemleri yapan kurye

public class TestPath {
    static void main(String[] args) throws IOException {

        Path adres = Path.of("test.txt");

        Files.writeString(adres,"java");

        String okunanMetin = Files.readString(adres);
        System.out.println(okunanMetin);



    }
}
