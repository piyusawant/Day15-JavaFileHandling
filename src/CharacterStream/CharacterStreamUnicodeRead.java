package CharacterStream;
import java.io.FileInputStream;
import java.io.FileReader;
public class CharacterStreamUnicodeRead {
    public static void main(String[] args) throws Exception {
        FileReader reader = new FileReader("text.txt");
        int ch;
        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }
        reader.close();

    }
}