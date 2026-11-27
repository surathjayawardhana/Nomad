package Q01;

public class MovieTest {
    
    public static void main(String[] args) {
        Movie m1 = new Movie();
        m1.displayDetails();

        Movie m2 = new Movie("Shape of Water", "Fantasy/Romance", 2.05);
        m2.displayDetails();

        Movie m3 = new Movie("Girl, Interrupted", "Thriller/Drama", 2.1);
        m3.displayDetails();
    }
}
