import java.util.Objects;

public class QuantityMeasurementApp {

    // Step 1: LengthUnit Enum to store conversion factors relative to a base unit (Inches)
    public enum LengthUnit {
        FEET(12.0), INCH(1.0);

        public final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }
    }

    // Step 2: Generic QuantityLength Class
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true; // Reflexive
            if (obj == null || getClass() != obj.getClass()) return false; // Type/Null Safety

            QuantityLength that = (QuantityLength) obj;

            // Convert both values to base unit (Inches) for comparison
            double value1 = this.value * this.unit.conversionFactor;
            double value2 = that.value * that.unit.conversionFactor;

            return Double.compare(value1, value2) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value * unit.conversionFactor);
        }
    }

    // Main Method to demonstrate functionality
    public static void main(String[] args) {
        System.out.println("--- UC3: Generic Quantity Class (DRY) ---");

        QuantityLength oneFeet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength oneInch = new QuantityLength(1.0, LengthUnit.INCH);

        System.out.println("Input: 1.0 ft and 12.0 inches");
        System.out.println("Output: Equal (" + oneFeet.equals(twelveInches) + ")");

        System.out.println("Input: 1.0 inch and 1.0 inch");
        System.out.println("Output: Equal (" + oneInch.equals(new QuantityLength(1.0, LengthUnit.INCH)) + ")");

        runUC3Tests();
    }

    // Manual Test Suite
    public static void runUC3Tests() {
        System.out.println("\n--- Running UC3 Test Cases ---");

        // Same Unit Equality
        assertTest("FeetToFeet_SameValue", new QuantityLength(1.0, LengthUnit.FEET).equals(new QuantityLength(1.0, LengthUnit.FEET)), true);
        assertTest("InchToInch_SameValue", new QuantityLength(1.0, LengthUnit.INCH).equals(new QuantityLength(1.0, LengthUnit.INCH)), true);

        // Cross-Unit Equality
        assertTest("FeetToInch_Equivalent", new QuantityLength(1.0, LengthUnit.FEET).equals(new QuantityLength(12.0, LengthUnit.INCH)), true);
        assertTest("InchToFeet_Equivalent", new QuantityLength(12.0, LengthUnit.INCH).equals(new QuantityLength(1.0, LengthUnit.FEET)), true);

        // Different Values
        assertTest("FeetToFeet_DifferentValue", new QuantityLength(1.0, LengthUnit.FEET).equals(new QuantityLength(2.0, LengthUnit.FEET)), false);

        // Safety Checks
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assertTest("NullComparison", q.equals(null), false);
        assertTest("SameReference", q.equals(q), true);
    }

    private static void assertTest(String name, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "[PASS] " : "[FAIL] ") + name);
    }
}
