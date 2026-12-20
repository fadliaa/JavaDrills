package block1.ex4;

public class Rational {
    private int numerator;
    private int denominator;

    public Rational(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public static Rational ofInt(int value) {
        return new Rational(value, 1);
    }

    public Rational add(Rational other) {
        return new Rational(this.numerator * other.denominator + this.denominator * other.numerator, this.denominator * other.denominator);
    }

    public Rational multiply(Rational other) {
        return new Rational(this.numerator * other.numerator, this.denominator * other.denominator);
    }

    public Rational reciprocal() {
        return new Rational(this.denominator, this.numerator);
    }

    public double toDouble() {
        return (double) numerator / denominator;
    }

    public boolean sameValueAs(Rational other) {
        return (long) this.numerator * other.denominator == (long) this.denominator * other.numerator;
    }

    public String format() {
        return String.format("%d/%d", numerator, denominator);
    }
}
