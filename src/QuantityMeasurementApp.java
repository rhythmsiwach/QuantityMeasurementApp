public class QuantityMeasurementApp {

    // ---------------- UNIT ENUM ----------------
    public enum LengthUnit {

        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.0328084);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double getFactor() {
            return toFeetFactor;
        }
    }

    // ---------------- VALUE OBJECT ----------------
    public static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        // ---------------- BASE CONVERSION ----------------
        private double toFeet() {
            return value * unit.getFactor();
        }

        // ---------------- UC5: CONVERT ----------------
        public static double convert(double value, LengthUnit from, LengthUnit to) {

            if (!Double.isFinite(value) || from == null || to == null) {
                throw new IllegalArgumentException("Invalid input");
            }

            double inFeet = value * from.getFactor();
            return inFeet / to.getFactor();
        }

        // ---------------- UC6: ADD (DEFAULT UNIT = FIRST OPERAND) ----------------
        public static QuantityLength add(QuantityLength q1, QuantityLength q2) {
            return add(q1, q2, q1.unit);
        }

        // ---------------- UC7: ADD WITH EXPLICIT TARGET UNIT ----------------
        public static QuantityLength add(
                QuantityLength q1,
                QuantityLength q2,
                LengthUnit targetUnit) {

            if (q1 == null || q2 == null || targetUnit == null) {
                throw new IllegalArgumentException("Null input not allowed");
            }

            double sumInFeet = q1.toFeet() + q2.toFeet();

            double resultValue = sumInFeet / targetUnit.getFactor();

            return new QuantityLength(resultValue, targetUnit);
        }

        // ---------------- EQUALITY ----------------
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

    // ---------------- DEMO METHODS ----------------
    public static QuantityLength add(
            QuantityLength q1,
            QuantityLength q2,
            LengthUnit targetUnit) {

        return QuantityLength.add(q1, q2, targetUnit);
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        System.out.println("1 FEET + 12 INCH (FEET) = " +
                add(new QuantityLength(1.0, LengthUnit.FEET),
                        new QuantityLength(12.0, LengthUnit.INCH),
                        LengthUnit.FEET));

        System.out.println("1 FEET + 12 INCH (INCH) = " +
                add(new QuantityLength(1.0, LengthUnit.FEET),
                        new QuantityLength(12.0, LengthUnit.INCH),
                        LengthUnit.INCH));

        System.out.println("1 FEET + 12 INCH (YARD) = " +
                add(new QuantityLength(1.0, LengthUnit.FEET),
                        new QuantityLength(12.0, LengthUnit.INCH),
                        LengthUnit.YARD));

        System.out.println("1 YARD + 3 FEET (YARD) = " +
                add(new QuantityLength(1.0, LengthUnit.YARD),
                        new QuantityLength(3.0, LengthUnit.FEET),
                        LengthUnit.YARD));

        System.out.println("36 INCH + 1 YARD (FEET) = " +
                add(new QuantityLength(36.0, LengthUnit.INCH),
                        new QuantityLength(1.0, LengthUnit.YARD),
                        LengthUnit.FEET));

        System.out.println("5 FEET + (-2 FEET) (INCH) = " +
                add(new QuantityLength(5.0, LengthUnit.FEET),
                        new QuantityLength(-2.0, LengthUnit.FEET),
                        LengthUnit.INCH));
    }
}