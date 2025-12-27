package CharacterStream;
import java.io.FileInputStream;

public class ByteStreamUnicodeRead
{

    public static void main(String[] args) throws Exception
    {
        FileInputStream fis = new FileInputStream("text.txt");
        int data;
        while((data = fis.read()) != -1)
        {
            System.out.print(data + " ");
        }
        fis.close();
    }
}
