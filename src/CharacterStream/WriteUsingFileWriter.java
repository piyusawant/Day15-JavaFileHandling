package CharacterStream;
import java.io.FileWriter;
import java.io.IOException;

public class WriteUsingFileWriter
{
    public static void main(String[] args)
    {
        try(FileWriter writer = new FileWriter("text.txt"))
        {
            writer.write("Hello JAVA\n");
            writer.write("This File is Written Using FileWriter.\n");
            writer.write("Character Streams Supports Unicode.");

            System.out.println("Text Written Successfully.");

        }catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
