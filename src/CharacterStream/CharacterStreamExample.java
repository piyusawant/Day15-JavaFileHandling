package CharacterStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class CharacterStreamExample
{
    public static void main(String[] args)
    {
        String data = "Java Character Stream Example";
        File file = new File("charStream.txt");
        try(FileWriter writer = new FileWriter("charStream.txt"))
        {
            writer.write(data);
            System.out.println("Data Written Using Characyter Stream");
            System.out.println("File Size (Bytes): " + file.length());
        }catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
