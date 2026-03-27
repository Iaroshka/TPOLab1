package Task1;

public class ArcsinFunction {
    public static double arcsinFunction(double x) {
        return arcsinFunction(x, 1_000_000);
    }

    public static double arcsinFunction(double x, int n) {
        if (Double.isNaN(x)) {
            return Double.NaN;
        }

        if(x < -1.0 || x > 1.0){
            throw new IllegalArgumentException("x должен быть в диапазоне [-1, 1]");
        }

        if (n <= 0) {
            throw new IllegalArgumentException("n должно быть положительным");
        }

        final double epsEdge = 0.9;
        final double epsStop = 1e-16;


        final double absX = Math.abs(x);
        final boolean nearEdge = absX > epsEdge;
        final double u = nearEdge ? Math.sqrt((1.0 - absX) / 2.0) : x;

        double sum = u;
        double term = u;

        for (int i = 1; i < n; i++) {
            double curTerm =
                    ((2.0 * i - 1.0) * (2.0 * i - 1.0)) / (2.0 * i * (2.0 * i + 1.0));
            term *=  curTerm * u * u;
            sum += term;
            if (Math.abs(term) < epsStop) break;
        }

        if (!nearEdge) return sum;

        double value = Math.PI / 2.0 - 2.0 * sum;
        return Math.copySign(value, x);
    }
}