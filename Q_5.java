public class Q_5 {
    public  static void main(String[] args){
        String name = "Jotaro Kujo";
        int m1 = 90;
        int m2 = 83;
        int m3 = 94;
        int m4 = 87;
        int m5 = 98;
        int total = m1 + m2 + m3 + m4 + m5;

        final int TOTAL_MARKS = 500;
        double percentage = (double) total / TOTAL_MARKS * 100;
        System.out.println("Name of Student: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);
}
}
