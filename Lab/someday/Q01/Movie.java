package Q01;

public class Movie {
    private String title;
    private String genre;
    private double duration;


    Movie(){
        this.title = "Not Defined";
        this.genre = "Not Defined";
        this.duration = 0.00;
    }    

    Movie(String title,String genre, double duration){
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    public void displayDetails(){
        System.out.println("Title = " + title);
        System.out.println("Genre = " + genre);
        System.out.println("Duration = " + duration + "H");
        System.out.println();
    }
}
