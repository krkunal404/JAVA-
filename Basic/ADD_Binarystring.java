
public class ADD_Binarystring {
    static String addBinary(String x, String y) {
        int num1 = Integer.parseInt(x, 2);
        int num2 = Integer.parseInt(y, 2);
        int sum = num1 + num2;
        return Integer.toBinaryString(sum);
    }

    public static void main(String[] args) {
        String x = "1010";
        String y = "1011";
        System.out.println(addBinary(x, y));
    }
}
