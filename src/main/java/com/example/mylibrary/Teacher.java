package src.main.java.com.example.mylibrary;

public class Teacher extends Member {
    public Teacher(long id, String name) {
        super(id, name);
    }
    @Override
    public int getMaxBook(){
        return 5;
    }
}
