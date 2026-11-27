package cal;

public class Calculator{
    int add(int a, int b){
        int sum = a+b;
        System.out.println("Int Sum: "+ sum);
        return sum;
    }

    double add(double a,double b){
        double sum1 = a+b;
        System.out.println("Double Sum: "+ sum1);
        return sum1;
    }

    int add(int a, int b, int c){
        int sum2 = a+b+c;
        System.out.println("Int Sum: "+ sum2);
        return sum2;
    }

    String add(String a, String b){
        System.out.println("String Join: "+ "a "+"b");
        return "a"+"b";
      
    }
}