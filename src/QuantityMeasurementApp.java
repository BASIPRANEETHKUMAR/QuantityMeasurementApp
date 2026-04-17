import java.util.Objects;

public class QuantityMeasurementApp {

    // Step 1: Updated Enum with Yards and Centimeters
    // Base unit for conversion: INCH
    public enum LengthUnit {
        YARDS(36.0),      // 1 yard = 3 feet = 36 inches
        FEET(12.0),       // 1 foot = 12 inches
        INCH(1.0),        // Base unit
        CENTIMETER(0.393701); // 1 cm = 0.393701 inches

        public final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }
    }

    // Step 2: Generic QuantityLength Class (No changes needed from UC3)
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null) throw new IllegalArgumentException("Unit cannot be null");
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength that = (QuantityLength) obj;

            // Convert to base unit (Inches) using the factor
            double value1 = this.value * this.unit.conversionFactor;
            double value2 = that.value * that.unit.conversionFactor;

            // Using a small epsilon for floating point comparison due to CM precision
            return Math.abs(value1 - value2) < 0.00001;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value * unit.conversionFactor);
        }
    }

    public static void main(String[] args) {
        System.out.println("--- UC4: Extended Unit Support (Yards & CM) ---");

        // Demonstration of new units
        QuantityLength oneYard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength threeFeet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength oneCm = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength cmInInches = new QuantityLength(0.393701, LengthUnit.INCH);

        System.out.println("1.0 Yard == 3.0 Feet: " + oneYard.equals(threeFeet));
        System.out.println("1.0 Yard == 36.0 Inches: " + oneYard.equals(new QuantityLength(36.0, LengthUnit.INCH)));
        System.out.println("1.0 CM == 0.393701 Inches: " + oneCm.equals(cmInInches));

        runUC4Tests();
    }

    public static void runUC4Tests() {
        System.out.println("\n--- Running UC4 Test Cases ---");

        // Yard Tests
        assertTest("YardToYard_SameValue", new QuantityLength(1.0, LengthUnit.YARDS).equals(new QuantityLength(1.0, LengthUnit.YARDS)), true);
        assertTest("YardToFeet_Equivalent", new QuantityLength(1.0, LengthUnit.YARDS).equals(new QuantityLength(3.0, LengthUnit.FEET)), true);
        assertTest("YardToInches_Equivalent", new QuantityLength(1.0, LengthUnit.YARDS).equals(new QuantityLength(36.0, LengthUnit.INCH)), true);

        // Centimeter Tests
        assertTest("CmToCm_SameValue", new QuantityLength(2.0, LengthUnit.CENTIMETER).equals(new QuantityLength(2.0, LengthUnit.CENTIMETER)), true);
        assertTest("CmToInches_Equivalent", new QuantityLength(1.0, LengthUnit.CENTIMETER).equals(new QuantityLength(0.393701, LengthUnit.INCH)), true);

        // Negative Tests
        assertTest("YardToFeet_NonEquivalent", new QuantityLength(1.0, LengthUnit.YARDS).equals(new QuantityLength(2.0, LengthUnit.FEET)), false);
    }

    private static void assertTest(String name, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "[PASS] " : "[FAIL] ") + name);
    }
}
