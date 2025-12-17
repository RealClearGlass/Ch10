public class TestIntegerProgram {
    public static void main(String[] args) {
        MyINTEGER int1 = new MyINTEGER(23);
        MyINTEGER int2 = new MyINTEGER(76);
        MyINTEGER int3 = new MyINTEGER(20);
        MyINTEGER int4 = new MyINTEGER(28);

            System.out.printf("%d is prime? %s%n", int1.GetValue(), int1.isPrime());
            System.out.printf("%d is prime? %s%n", int2.GetValue(), int2.isPrime());
            System.out.printf("%d is prime? %s%n", int3.GetValue(), int3.isPrime());

            System.out.printf("%d is even? %s%n", int1.GetValue(), int1.isEven());
            System.out.printf("%d is even? %s%n", int2.GetValue(), int2.isEven());
            System.out.printf("%d is even? %s%n", int3.GetValue(), int3.isEven());

            System.out.printf("93 is odd? %s%n", MyINTEGER.isOdd(93));

            System.out.printf("%d equals %d? %s%n", int1.GetValue(), int4.GetValue(), int1.Equals(int4));

            System.out.printf("%d%n", MyINTEGER.parseInt(new char[] {'1','5','6'}));
            System.out.printf("%d%n", MyINTEGER.parseInt("454"));
    }
}
