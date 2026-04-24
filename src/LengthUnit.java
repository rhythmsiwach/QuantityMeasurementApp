public enum LengthUnit {

    FEET(1.0),
    INCHES(1.0 / 12),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factorToFeet;

    LengthUnit(double factorToFeet) {
        this.factorToFeet = factorToFeet;
    }

    public double toBaseUnit(double value) {
        return value * factorToFeet;
    }

    public double fromBaseUnit(double baseValue) {
        return baseValue / factorToFeet;
    }
}