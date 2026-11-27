package q2;


public class Book {
    private String title;
    private String author;
    private Double price;

    void displayinfo(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(price);
    }

    void sattitle(String title){
        this.title =title;
    }

    String gettitle (){
        return(title);
    }

    void satauthor(String author){
        this.author = author;
    }

    String getauthor (){
        return(author);
    }
    void satprice(Double price){
        this.price = price;
    }

    double getprice (){
        return(price);
    }

    public static void main(String[] args) {
        Book b01 = new Book();
        b01.title = "ahihai";
        b01.author = "hkhk";
        b01.price = 1000.22;
    }
}
