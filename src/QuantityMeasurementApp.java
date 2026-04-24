public class QuantityMeasurementApp {

    // Inner class representing Feet measurement
    public static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Getter (optional)
        public double getValue() {
            return value;
        }

        // Override equals method
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) return false;

            Feet other = (Feet) obj;

            return Double.compare(this.value, other.value) == 0;
        }

        // Override hashCode (good practice when equals is overridden)
        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    // Main method to test UC1
    public static void main(String[] args) {
        Feet length1 = new Feet(5.0);
        Feet length2 = new Feet(5.0);
        Feet length3 = new Feet(6.0);

        System.out.println("5ft == 5ft: " + length1.equals(length2)); // true
        System.out.println("5ft == 6ft: " + length1.equals(length3)); // false
    }
}