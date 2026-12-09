public class Sum_Of_Num_Fun {
    public static int Sum(int a, int b) {
        return a + b;
    }

    public static int Sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(Sum(100, 8));
        System.out.println(Sum(99, 55));
        System.out.println(Sum(11, 10, 12));
        System.out.println(Sum(100, 999));
    }
}