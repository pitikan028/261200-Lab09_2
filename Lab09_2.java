package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Lab09_2 {
    public static void main(String[] args) {
        Moveable penguin = new Penguin();
        Moveable ostrich = new Ostrich();
        Flyable sparrow = new Sparrow();
        Flyable eagle = new Eagle();

        List<Moveable> movers = new ArrayList<>();
        movers.add(penguin);
        movers.add(ostrich);
        movers.add(sparrow);
        movers.add(eagle);

        System.out.println("---- moveAll (Moveable) ----");
        moveAll(movers);

        List<Flyable> flyers = new ArrayList<>();
        flyers.add(sparrow);
        flyers.add(eagle);

        System.out.println("---- flyAll (Flyable) ----");
        flyAll(flyers);

        System.out.println("---- substitution: Flyable used where Moveable expected ----");
        letItMove(sparrow);
        letItMove(eagle);
        letItMove(penguin);
    }

    private static void letItMove(Moveable m) {
        m.move();
    }

    private static void letItFly(Flyable f) {
        f.fly();
    }

    private static void moveAll(List<? extends Moveable> list) {
        for (Moveable m : list) {
            m.move();
        }
    }

    private static void flyAll(List<? extends Flyable> list) {
        for (Flyable f : list) {
            f.fly();
            f.move();
        }
    }
}
