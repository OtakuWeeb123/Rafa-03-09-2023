public class PrisonTest {
    public static void main(String[] args) {
        
        Prisoner p1 = new Prisoner();
        p1.name = "Bubba";
        p1.height = 2.08;
        p1.sentence = 4;

        Prisoner p2 = new Prisoner();
        p2.name = "Twitch";
        p2.height = 1.73;
        p2.sentence = 3;
        System.out.println(p1.equals(p2));
        System.out.println(p1);
        System.out.println("Prisoner 1");
        System.out.println("Name: " + p1.name);
        System.out.println("Height: " + p1.height);
        System.out.println("Sentence: " + p1.sentence + " years");
        p1.think();
        System.out.println();

        System.out.println(p2);
        System.out.println("Prisoner 2");
        System.out.println("Name: " + p2.name);
        System.out.println("Height: " + p2.height);
        System.out.println("Sentence: " + p2.sentence + " years");
        p2.think();

    }
}