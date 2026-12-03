package src.main.java.com.example.mylibrary;

public class Student extends Member{
    public Student(long id, String name) {
        super(id, name);
    }

    @Override
    public int getMaxBook(){
        return 3;
    }


}
