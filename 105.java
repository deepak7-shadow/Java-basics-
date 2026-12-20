import java.util.*;

class Main {
    public static void main(String[] args) {

        BitSet bits = new BitSet();

        bits.set(1);
        bits.set(3);
        bits.set(5);
        bits.set(7);

        System.out.println("BitSet: " + bits);

        System.out.println("Bit at index 3: " + bits.get(3));

        bits.clear(3);

        System.out.println("After Clearing Index 3: " + bits);

        System.out.println("Next Set Bit: " + bits.nextSetBit(0));
    }
}
