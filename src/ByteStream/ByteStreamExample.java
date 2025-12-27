package ByteStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class ByteStreamExample
{
    public static void main(String[] args)
    {
        String data = "Hello Java World, this data written Using Byte Stream";
        File file = new File("byteStream.txt");
        try(FileOutputStream fos = new FileOutputStream("byteStream.txt"))
        {
            fos.write(data.getBytes());

            System.out.println("Data Written Using Byte Stream.");
            System.out.println("File Size (Bytes): " + file.length());
        }catch(IOException e)
        {
            e.printStackTrace();
        }
    }

}
