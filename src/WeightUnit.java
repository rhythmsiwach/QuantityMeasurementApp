public enum WeightUnit {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double toKilogramFactor;

    WeightUnit(double toKilogramFactor) {
        this.toKilogramFactor = toKilogramFactor;
    }

    // Convert given value of THIS unit → kilograms (base unit)
    public double convertToBaseUnit(double value) {
        return value * toKilogramFactor;
    }

    // Convert from kilograms (base unit) → THIS unit
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / toKilogramFactor;
    }
}
