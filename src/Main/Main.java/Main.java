 public class Main {

    public static void main(String[] args) {

        car car1 = new car("Toyota", "Corolla", 2020);
        car car2 = new car("Toyota", "Corolla", 2020);

        System.out.println("Equals: " + car1.equals(car2));

        System.out.println("HashCode car1: " + car1.hashCode());
        System.out.println("HashCode car2: " + car2.hashCode());
    }
}