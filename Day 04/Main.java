import java.util.Scanner;

public class Main{

    public static void main(String [] args) {
        System.out.println(System.lineSeparator() 
        + "Which operation do you need to execute:" + System.lineSeparator()  + System.lineSeparator()  + System.lineSeparator()
        + "Addition : 1" + System.lineSeparator() 
        + "Subtraction : 2" +System.lineSeparator() 
        + "Multification : 3" + System.lineSeparator() 
        + "Divesion : 4" + System.lineSeparator());
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Your Choice index : ");
        int qa = scanner.nextInt();


        if (qa == 1) {
            addition();
            
        } else if (qa == 2) {
                subtraction();
               
            }else if (qa==3) {
                    multification();

                }else if (qa==4) {
                        devision();
                    }else{
                        System.out.println(System.lineSeparator() + "Invalid Index pleace enter : ");
                        }
    
    }

    public static void addition (){
        Scanner scanner1 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your First Number : ");
        int num1 = scanner1.nextInt();

        Scanner scanner2 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your Second Number : " );
        int num2 = scanner2.nextInt();

        int total = num1 + num2;
        System.out.println( System.lineSeparator() + "Answer = " + total + System.lineSeparator());
    }

    public static void subtraction (){
        Scanner scanner1 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your First Number : ");
        int num1 = scanner1.nextInt();

        Scanner scanner2 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your Second Number : " );
        int num2 = scanner2.nextInt();
        int total = num1 - num2;
        System.out.println( System.lineSeparator() +  "Answer = " + total + System.lineSeparator());
    }

    public static void multification (){
        Scanner scanner1 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your First Number : ");
        int num1 = scanner1.nextInt();

        Scanner scanner2 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your Second Number : " );
        int num2 = scanner2.nextInt();
        int total = num1 * num2;
        System.out.println( System.lineSeparator() +  "Answer = " + total + System.lineSeparator());
    }

    public static void devision (){
        Scanner scanner1 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your First Number : ");
        int num1 = scanner1.nextInt();

        Scanner scanner2 = new Scanner(System.in);

        System.out.print(System.lineSeparator() + "Enter Your Second Number : ");
        int num2 = scanner2.nextInt();
        int total = num1 / num2;
        System.out.println( System.lineSeparator() +  "Answer = " + total + System.lineSeparator());
    }
}