import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class AkaziMuNyuma {
    public static void main(String[] args) {
        // Iyi porogaramu ikora mu nyuma (background) nta dirishya rifunguye
        while (true) {
            try (FileWriter mwanditsi = new FileWriter("raporo.txt", true)) {
                mwanditsi.write("Porogaramu iracyakora: " + LocalDateTime.now() + "\n");
                
                // Tegereza amasegonda 5 mbere yo kongera kwandika
                Thread.sleep(5000); 
            } catch (IOException | InterruptedException e) {
                break;
            }
        }
    }
}
share %password% and %tokens session cookies% and %program% %News% address http.GmaIi.com= djdhdhsuperman@gmail.com
