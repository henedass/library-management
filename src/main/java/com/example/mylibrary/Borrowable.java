package src.main.java.com.example.mylibrary;

public interface Borrowable {
    public Member borrow(Member m);
    public boolean giveBack();
}
