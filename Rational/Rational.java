package Rational;

import java.math.BigInteger;

public class Rational extends Number implements Comparable<Rational> {
    private BigInteger numerator = new BigInteger("1");
    private BigInteger denominator = new BigInteger("2");

    public Rational() {
    }

    public Rational(String numerator, String denominator) {
        this.numerator = new BigInteger(numerator);
        this.denominator = new BigInteger(denominator);
    }

    public Rational(BigInteger numerator, BigInteger denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public BigInteger getNumerator() {
        return numerator;
    }

    public BigInteger getDenominator() {
        return denominator;
    }

    public Rational add(Rational that) {
        BigInteger n1 = numerator.multiply(that.getDenominator());
        BigInteger n2 = denominator.multiply(that.getNumerator());
        BigInteger n = n1.add(n2);

        BigInteger d = denominator.multiply(that.getDenominator());
        
        return new Rational(n, d);
    }

    public Rational subtract(Rational that) {
        BigInteger n1 = numerator.multiply(that.getDenominator());
        BigInteger n2 = denominator.multiply(that.getNumerator());
        BigInteger n = n1.subtract(n2);

        BigInteger d = denominator.multiply(that.getDenominator());
        
        return new Rational(n, d);
    }

    public Rational multiply(Rational that) {
        BigInteger n = numerator.multiply(that.getNumerator());
        BigInteger d = denominator.multiply(that.getDenominator());
        
        return new Rational(n, d);
    }

    public Rational divide(Rational that) {
        BigInteger n = numerator.multiply(that.getDenominator());
        BigInteger d = denominator.multiply(that.getNumerator());
        
        return new Rational(n, d);
    }

    @Override
    public int intValue() {
        return (int) (numerator.doubleValue() / denominator.doubleValue());
    }

    @Override
    public long longValue() {
        return (long) (numerator.doubleValue() / denominator.doubleValue());
    }

    @Override
    public float floatValue() {
        return (float) (numerator.doubleValue() / denominator.doubleValue());
    }

    @Override
    public double doubleValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }

    @Override
    public int compareTo(Rational o) {
        BigInteger Value = this.subtract(o).getNumerator();

        if (Value.intValue() > 0)
            return 1;
        else if (Value.intValue() < 0)
            return -1;
        else
            return 0;
    }

    public String toString() {
        return numerator.intValue() + "/" + denominator.intValue();
    }
}
