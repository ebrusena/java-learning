package hataayikla;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class BufferedOkuma {
    static void main(String[] args) {
        try(BufferedReader reader = new BufferedReader(new FileReader("notlar.txt"))) {

            String satir;
            while ((satir = reader.readLine()) != null) {
                System.out.println(satir);
            }


        }catch (IOException e){
            System.err.println("dosya okuma hatası : "+ e.getMessage());
        }

    }
}
