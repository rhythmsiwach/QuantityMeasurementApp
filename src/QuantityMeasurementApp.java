public class QuantityMeasurementApp {

    // ---------------- UNIT ENUM ----------------
    public enum LengthUnit {

        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.0328084); // 1 cm = feet

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double getFactor() {
            return toFeetFactor;
        }
    }

    // ---------------- QUANTITY CLASS ----------------
    public static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid numeric value");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        // Convert instance → FEET (base unit)
        private double toFeet() {
            return value * unit.getFactor();
        }

        // ---------------- UC5: CONVERT METHOD ----------------
        public static double convert(double value, LengthUnit from, LengthUnit to) {

            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (from == null || to == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            // Step 1: convert to base (feet)
            double valueInFeet = value * from.getFactor();

            // Step 2: convert from feet to target
            return valueInFeet / to.getFactor();
        }

        // ---------------- EQUALITY (UC3/UC4 preserved) ----------------
        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;

            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(toFeet());
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // ---------------- DEMO METHODS (API STYLE) ----------------

    public static double demonstrateLengthConversion(
            double value, LengthUnit from, LengthUnit to) {

        return QuantityLength.convert(value, from, to);
    }

    public static boolean demonstrateEquality(
            QuantityLength q1, QuantityLength q2) {

        return q1.equals(q2);
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        System.out.println("1 FEET → INCH: " +
                QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCH));

        System.out.println("3 YARDS → FEET: " +
                QuantityLength.convert(3.0, LengthUnit.YARD, LengthUnit.FEET));

        System.out.println("36 INCH → YARD: " +
                QuantityLength.convert(36.0, LengthUnit.INCH, LengthUnit.YARD));

        System.out.println("1 CM → INCH: " +
                QuantityLength.convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH));

        System.out.println("0 FEET → INCH: " +
                QuantityLength.convert(0.0, LengthUnit.FEET, LengthUnit.INCH));
    }
}