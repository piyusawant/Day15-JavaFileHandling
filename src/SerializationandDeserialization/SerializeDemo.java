package SerializationandDeserialization;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class SerializeDemo
{
    public static void main(String[] args)
    {
        Student s1 = new Student(100, "Priyanka", "Pass@123");

        try(FileOutputStream fos = new FileOutputStream("student.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos))
        {
            oos.writeObject(s1);
            System.out.println("Object Serialized SuccessFully.");

        }catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
