package Ext;

public class FatherApp {
    
    public static void main(String[] args) {
        System.out.println("\n--------Father---------");
        Father f1 = new Father();
        f1.car="nissan";
        f1.phone = "iphone15";
        f1.travel();
        f1.call();
        f1.Recode_player="DDl";
        f1.Recode_player();
        System.out.println("-----------------------\n");

        System.out.println("----------Son----------");
        Son s1 = new Son();
        s1.car="BMW";
        s1.phone = "iphone18";
        s1.Bike = "BMX";
        s1.Ride();
        s1.travel();
        s1.call();
        System.out.println("-----------------------\n");

        System.out.println("--------Daughter-------");
        Daughter d1 = new Daughter();
        d1.car="GNX";
        d1.phone = "iphone17";
        d1.laptop = "hp";
        d1.code();
        d1.travel();
        d1.call();
        d1.Recode_player="DDl";
        d1.Recode_player();
        System.out.println("-----------------------\n");

        System.out.println("----------POP----------");
        pop p1 = new pop();
        p1.Recode_player="DDl";
        p1.Recode_player();
        System.out.println("-----------------------\n");
    }

    
}
