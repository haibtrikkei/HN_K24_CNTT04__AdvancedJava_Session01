package demo_checked_exception;

public class Demo_ClassNotFoundException {
    public static void main(String[] args) {
        try {
            Class.forName("demo_checked_exception.Student");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
