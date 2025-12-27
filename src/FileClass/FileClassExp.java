package FileClass;
import java.io.File;
import java.io.IOException;

public class FileClassExp
{
    public static void main(String[] args)
    {
        try
        {
            //Create file Object
            File file = new File("Sample.txt");

            //Create File
            if(file.createNewFile())
            {
                System.out.println("File created Successfully.");
            }else
            {
                System.out.println("File Already Exist.");
            }
            //Check if file exists
            if(file.exists())
            {
                System.out.println("\nFile Exists: YES");

                //Display file Details
                System.out.println("File Name: " + file.getName());
                System.out.println("File Path: " + file.getPath());
                System.out.println("Absolute Path: " + file.getAbsolutePath());
                System.out.println("File Size (Bytes): " + file.length());
                System.out.println("Readable: " + file.canRead());
                System.out.println("Writable: " + file.canWrite());
                System.out.println("Executable: " + file.canExecute());
            }
            //create directory
            File dir = new File("MyDirectory");
            if(dir.mkdir())
            {
                System.out.println("\nDirectory Created SuccessFully.");
            }else
            {
                System.out.println("\nDirectory already Exists.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
