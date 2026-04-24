public class QuantityMeasurementApp {

    // Conversion demo
    public static QuantityWeight convert(double value, WeightUnit from, WeightUnit to) {
        return new QuantityWeight(value, from).convertTo(to);
    }

    // Addition demo (UC6 style)
    public static QuantityWeight add(double v1, WeightUnit u1, double v2, WeightUnit u2) {
        return new QuantityWeight(v1, u1)
                .add(new QuantityWeight(v2, u2));
    }

    // Addition with explicit target unit (UC7 style extended to weight)
    public static QuantityWeight add(double v1, WeightUnit u1,
                                     double v2, WeightUnit u2,
                                     WeightUnit target) {
        QuantityWeight q1 = new QuantityWeight(v1, u1);
        QuantityWeight q2 = new QuantityWeight(v2, u2);
        return q1.add(q1, q2, target);
    }

    public static void main(String[] args) {

        System.out.println(convert(1.0, WeightUnit.KILOGRAM, WeightUnit.GRAM));
        System.out.println(convert(2.0, WeightUnit.POUND, WeightUnit.KILOGRAM));

        System.out.println(add(1.0, WeightUnit.KILOGRAM, 1000.0, WeightUnit.GRAM));
        System.out.println(add(1.0, WeightUnit.POUND, 1.0, WeightUnit.KILOGRAM, WeightUnit.KILOGRAM));

        System.out.println(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .equals(new QuantityWeight(1000.0, WeightUnit.GRAM))
        );
    }
}