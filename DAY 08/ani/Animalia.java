package ani;

public class Animalia {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name = "\nRax";
        d1.makesound();

        Cat c1 = new Cat();
        c1.name = "Luna";
        c1.makesound();

        Bird b1 = new Bird();
        b1.name = "Tweety";
        b1.makesound();



        Animal a1 = new Dog();
        a1.name = "\nBruno";
        a1.makesound();

        Animal a2 = new Cat();
        a2.name = "Kitty";
        a2.makesound();

        Animal a3 = new Bird();
        a3.name = "Sky";
        a3.makesound();

        System.out.print("\n");
    }
}
