import java.io.*;
import java.math.BigInteger;
import java.util.*;
import java.util.regex.*;

public class PolynomialSolver {

    public static BigInteger[] polynomialFromRoots(List<BigInteger> roots) {
        BigInteger[] coeffs = { BigInteger.ONE };
        for (BigInteger r : roots) {
            BigInteger[] newCoeffs = new BigInteger[coeffs.length + 1];
            Arrays.fill(newCoeffs, BigInteger.ZERO);
            for (int i = 0; i < coeffs.length; i++) {
                newCoeffs[i] = newCoeffs[i].add(coeffs[i]);
                newCoeffs[i + 1] = newCoeffs[i + 1].subtract(coeffs[i].multiply(r));
            }
            coeffs = newCoeffs;
        }
        return coeffs;
    }

    public static void main(String[] args) throws Exception {
        String content = new String(System.in.readAllBytes());

        // Extract k value
        Matcher km = Pattern.compile("\"k\"\\s*:\\s*(\\d+)").matcher(content);
        int k = 0;
        if (km.find()) {
            k = Integer.parseInt(km.group(1));
        }

        // Extract all roots
        Matcher m = Pattern.compile("\"base\"\\s*:\\s*\"(\\d+)\"\\s*,\\s*\"value\"\\s*:\\s*\"([^\"]+)\"").matcher(content);
        List<BigInteger> roots = new ArrayList<>();
        while (m.find()) {
            int base = Integer.parseInt(m.group(1));
            String value = m.group(2);
            roots.add(new BigInteger(value, base));
        }

        // Use only first k roots
        roots = roots.subList(0, k);

        BigInteger[] coeffs = polynomialFromRoots(roots);

        // Print only constant term (c)
        System.out.println(coeffs[coeffs.length - 1]);
    }
}
