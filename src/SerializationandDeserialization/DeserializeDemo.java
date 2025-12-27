package SerializationandDeserialization;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

public class DeserializeDemo
{
    public static void main(String[] args)
    {

        try (FileInputStream fis = new FileInputStream("student.ser");
             ObjectInputStream ois = new ObjectInputStream(fis))
        {
            Student s = (Student) ois.readObject();

            System.out.println("Student ID: " + s.id);
            System.out.println("Student Name: " + s.name);
            System.out.println("Student Password: " + s.password);

        }catch(IOException | ClassNotFoundException e)
        {
            e.printStackTrace();
        }
    }
}
