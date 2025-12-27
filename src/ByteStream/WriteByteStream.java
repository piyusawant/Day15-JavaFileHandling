package ByteStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteByteStream
{
    public static void main(String[] args)
    {
        String data = "Hello Java World, this data written Using Byte Stream";
        try(FileOutputStream fos = new FileOutputStream("output.txt"))
        {
            byte[] bytes = data.getBytes();
            fos.write(bytes);

            System.out.println("Data Written Successfully.");
        }catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
