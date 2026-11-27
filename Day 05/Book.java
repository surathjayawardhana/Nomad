public class Book{

    String title = "Never let me go";
    String author = "Kazuo Ishiguro";
    int Pages = 222;

    public static void main(String[]args){
        Book miBook = new Book();
        miBook.displayDetails();

    }

    public void displayDetails() {
        System.out.println(title);
        System.out.println(author);
        System.out.println(Pages);
    }
}

class Rectangle {
    double length;
    double width;

    public static void main(String[] args) {
        
        Rectangle miRectangle = new Rectangle();
        miRectangle.length = 10;
        miRectangle.width = 10;
        System.out.println("Area : " + miRectangle.calculateArea());
        System.out.println("Perimeter : " + miRectangle.calculatePerimeter());
        System.out.println("Is Square : " + miRectangle.isSquare());

        Rectangle hiRectangle = new Rectangle();
        hiRectangle.length = 15;
        hiRectangle.width = 12.5;
        System.out.println("Area : " + hiRectangle.calculateArea());
        System.out.println("Perimeter : " + hiRectangle.calculatePerimeter());
        System.out.println("Is Square : " + hiRectangle.isSquare());

    }

    public double calculateArea() {
        double area = length * width;
        return area;
    }

    public double calculatePerimeter() {
        double perimeter = (length * 2) + (2 * width);
        return perimeter;
    }

    public boolean isSquare() {

        if (length == width){
            return true;
        } else{
            return false;
        }
    }
    
}

class Student{

    String studentName;
    int mathMarks;
    int scienceMarks;
    int englishMarks;

    public static void main(String[] args) {
        
    }

    public void setDetails(name,maths,science,english) {
        studentName = "Harry";
        mathMarks = "80";
        scienceMarks = "89";
        englishMarks = "98";
    }
    public int getTotal() {
        int total = (mathMarks + scienceMarks + englishMarks);
        return total;
    }
    public double getAverage() {
        double avg = getTotal()/3;
        return avg;
    }
    public String getGrade() {
        if (getAverage() => 75) {
            
        }
    }

}