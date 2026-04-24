public class QuantityMeasurementApp {

    // ---------------- UNIT ENUM ----------------
    public enum LengthUnit {

        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.0328084); // 1 cm = 0.0328084 feet

        private final double conversionFactorToFeet;

        LengthUnit(double conversionFactorToFeet) {
            this.conversionFactorToFeet = conversionFactorToFeet;
        }

        public double getConversionFactor() {
            return conversionFactorToFeet;
        }
    }

    // ---------------- GENERIC QUANTITY CLASS ----------------
    public static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Convert everything to FEET
        private double toFeet() {
            return value * unit.getConversionFactor();
        }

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
    }

    // ---------------- MAIN METHOD (TEST CASES) ----------------
    public static void main(String[] args) {

        System.out.println("1 Yard == 3 Feet: " +
                new QuantityLength(1.0, LengthUnit.YARD)
                        .equals(new QuantityLength(3.0, LengthUnit.FEET))); // true

        System.out.println("1 Yard == 36 Inches: " +
                new QuantityLength(1.0, LengthUnit.YARD)
                        .equals(new QuantityLength(36.0, LengthUnit.INCH))); // true

        System.out.println("2 Yards == 2 Yards: " +
                new QuantityLength(2.0, LengthUnit.YARD)
                        .equals(new QuantityLength(2.0, LengthUnit.YARD))); // true

        System.out.println("2 CM == 0.393701 Inch: " +
                new QuantityLength(2.0, LengthUnit.CENTIMETER)
                        .equals(new QuantityLength(0.393701, LengthUnit.INCH))); // true

        System.out.println("1 CM == 1 CM: " +
                new QuantityLength(1.0, LengthUnit.CENTIMETER)
                        .equals(new QuantityLength(1.0, LengthUnit.CENTIMETER))); // true
    }
}