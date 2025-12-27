package SerializationandDeserialization;
import java.io.Serializable;

public class Student implements Serializable //this class only create Serializable Class
{
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    transient String password; // will not be serialized

    public Student(int id, String name, String password)
    {
        this.id = id;
        this.name = name;
        this.password = password;
    }
}


