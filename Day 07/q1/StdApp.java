package q1;

public class StdApp {

    public static void main(String[] args) {
        Student s01 = new Student();
        s01.setName("Harry");
        s01.setAge(11);
        s01.displayinfo();

        Student s02 = new Student();
        s02.setName("Robb");
        s02.setAge(16);
        s02.displayinfo();

        Student s03 = new Student();
        s03.setName("wanda");
        s03.setAge(150);
        s03.displayinfo();
    }
}