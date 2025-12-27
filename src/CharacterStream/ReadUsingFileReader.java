package CharacterStream;
import java.io.FileReader;
import java.io.IOException;

public class ReadUsingFileReader
{
    public static void main(String[] args)
    {
        try(FileReader reader = new FileReader("charStream.txt"))
        {
            int ch;
            while ((ch = reader.read()) != -1)
            {
                System.out.print((char) ch);
            }
        }catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
