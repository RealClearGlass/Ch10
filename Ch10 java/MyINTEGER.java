public class MyINTEGER {

    private int tvalue;

    public MyINTEGER(int value) {
        tvalue = value;
    }
    public int GetValue() {
        return tvalue;
    }

    public boolean isEven() {
        return (tvalue % 2) == 0;
    }

    public boolean isOdd() {
        return (tvalue % 2) == 0;
    }

    public boolean isPrime() {
        if (tvalue == 1 || tvalue == 2) {
            return true;
        }
        else {
            for(int i = 2; i < tvalue; i++) {
                if (i % tvalue == 0) return false;
            }
        }
        return true;
    }

    public static boolean isEven(int myInt) {
        return (myInt % 2) == 0;
    }

    public static boolean isOdd(int myInt) {
        return (myInt % 2) == 1;
    }

    public static boolean isPrime(int myInt) {
        if (myInt == 1 || myInt == 2) {
            return true;
        }
        else {
            for (int i = 2;  i < myInt; i++) {
                if (i % myInt == 0) return false;
            }
        }
        return true;
    }

    public static boolean isEven(MyINTEGER myInt) {
        return myInt.isEven();
    }

    public static boolean isOdd(MyINTEGER myInt) {
        return myInt.isOdd();
    }

    public static boolean isPrime(MyINTEGER myInt) {
        return myInt.isPrime();
    }

    public boolean Equals(int testInt) {
        if (testInt == tvalue)
            return true;
        return false;
    }

    public boolean Equals(MyINTEGER myInt) {
        if (myInt.tvalue == this.tvalue)
            return true;
        return false;
    
    }

    public static int parseInt(char[] values) {
        int sum = 0;
        for (char i : values) {
            sum += Character.getNumericValue(i);
        }
        return sum;
    }

    public static int parseInt(String value) {
        return Integer.parseInt(value);
    }

}
