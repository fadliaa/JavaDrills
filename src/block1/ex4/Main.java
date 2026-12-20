package block1.ex4;

public class Main {
    public static void main(String[] args) {
        Rational half = new Rational(1, 2);
        Rational third = new Rational(1, 3);
        Rational twoFour = new Rational(2, 4);

        System.out.println(half.add(third).format());      // Expected: 5/6
        System.out.println(half.multiply(third).format()); // Expected: 1/6
        System.out.println(third.reciprocal().format());   // Expected: 3/1
        System.out.println(half.toDouble());               // Expected: 0.5
        System.out.println(half == twoFour);               // Expected: false (identity)
        System.out.println(half.sameValueAs(twoFour));     // Expected: true  (value!)

        // Overflow trap test: 100000 * 100000 overflows 32-bit int!
        Rational big1 = new Rational(100_000, 1);
        Rational big2 = new Rational(200_000, 2);
        System.out.println(big1.sameValueAs(big2));        // Expected: true
        System.out.println(Rational.ofInt(7).format());    // Expected: 7/1

    }
}
