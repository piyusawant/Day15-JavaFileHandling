package ByteStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileByteStream
{
    public static void main(String[] args)
    {
        try (FileInputStream fis = new FileInputStream("source.jpg");
             FileOutputStream fos = new FileOutputStream("destination.jpg"))
        {
            byte[] buffer = new byte[1024];
            int length;
            while((length = fis.read(buffer)) != -1)
            {
                fos.write(buffer,0,length);
            }
            System.out.println("File Copied Using Buffer");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
