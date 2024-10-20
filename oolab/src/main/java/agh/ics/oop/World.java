package agh.ics.oop;

public class World {
    public static void main(String[] args) {
        System.out.println("system wystartował");
        World.run(args);
        System.out.println("system zakończył działanie");
    }

    private static void run(String[] args) {
        System.out.println("Zwierzak idzie do przodu");
        for (String arg : args) {
            System.out.println(arg + ", ");
        }
    }
}
