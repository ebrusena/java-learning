package hataayikla;

import java.io.File;
import java.io.IOException;

public class DosyaOkuma {
    static void main(String[] args) {
        File dosya = new File("notlar.txt");
        try {
            if (dosya.createNewFile()){
                System.out.println("dosya oluşturuldu :"+ dosya.getName());
            }else{
                System.out.println("dosya zaten mevcut");
            }
        }catch (IOException e){
            System.err.println("dosya oluşturulurken hata : "+ e.getMessage());
        }
    }
}
