package q1;

public class Student {
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
   
    private String name;
    private int age;

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    
    void displayinfo(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    
    public void setName(String name){
            this.name = name;
        

    }

    public String getName(){
        return name;
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    
    public void setAge(int age){
        if (age <=0 ||age>= 100){
            System.out.println("Invalid age");
        }else{
            this.age = age;
        }
    }

    public int getage(){
        return age;
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

}