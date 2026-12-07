public class Q_4 {
    public static void main(String[] arg){
        int number = 100;
        double value = number;
        double price = 99.99;
        int amount = (int) price;

        System.out.println("Original Intger: " + number);
        System.out.println("After Implicit Casting: " + value);

        System.out.println("Original Double: " + price);
        System.out.println("After Explicit Casting: " + amount);
    }
}
