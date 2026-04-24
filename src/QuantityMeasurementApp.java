public class QuantityMeasurementApp {

    // ---------------- FEET CLASS ----------------
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ---------------- INCHES CLASS ----------------
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Inches other = (Inches) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ---------------- FEET EQUALITY METHOD ----------------
    public static boolean compareFeet(double v1, double v2) {
        Feet f1 = new Feet(v1);
        Feet f2 = new Feet(v2);
        return f1.equals(f2);
    }

    // ---------------- INCHES EQUALITY METHOD ----------------
    public static boolean compareInches(double v1, double v2) {
        Inches i1 = new Inches(v1);
        Inches i2 = new Inches(v2);
        return i1.equals(i2);
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        // Feet tests
        System.out.println("Feet 1.0 == 1.0 : " + compareFeet(1.0, 1.0));   // true
        System.out.println("Feet 1.0 == 2.0 : " + compareFeet(1.0, 2.0));   // false

        // Inches tests
        System.out.println("Inch 1.0 == 1.0 : " + compareInches(1.0, 1.0)); // true
        System.out.println("Inch 1.0 == 2.0 : " + compareInches(1.0, 2.0)); // false
    }
}