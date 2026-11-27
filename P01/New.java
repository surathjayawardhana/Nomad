public class New {
    public static void main(String [] args){
            greet();
            New.greet();
            Car.hi();
            Numbers.main(new String[]{});
            System.out.println(args[0]);
            System.out.println(args[1]);
            System.out.println(args[2]);


    }   
    
    public static void greet (){
        System.out.println("Hello");

    }
}

