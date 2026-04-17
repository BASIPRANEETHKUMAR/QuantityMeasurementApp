/**
 * QuantityMeasurementApp: UC2 - Feet and Inches Measurement Equality
 * This implementation introduces the Inches class while maintaining separation
 * from the Feet class, following the specific static method flow requested.
 */
public class QuantityMeasurementApp {

    // --- INNER CLASSES ---

    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, value) == 0;
        }
    }

    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Inches inches = (Inches) obj;
            return Double.compare(inches.value, value) == 0;
        }
    }

    // --- STATIC METHODS (Reducing Main Method Dependency) ---

    public static boolean compareFeet(double val1, double val2) {
        Feet f1 = new Feet(val1);
        Feet f2 = new Feet(val2);
        return f1.equals(f2);
    }

    public static boolean compareInches(double val1, double val2) {
        Inches i1 = new Inches(val1);
        Inches i2 = new Inches(val2);
        return i1.equals(i2);
    }

    // --- MAIN METHOD ---

    public static void main(String[] args) {
        System.out.println("--- UC2: Feet and Inches Equality ---");

        // Feet Comparison
        boolean feetResult = compareFeet(1.0, 1.0);
        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + feetResult + ")");

        // Inches Comparison
        boolean inchResult = compareInches(1.0, 1.0);
        System.out.println("Input: 1.0 inch and 1.0 inch");
        System.out.println("Output: Equal (" + inchResult + ")");

        // Run expanded tests
        runUC2Tests();
    }

    // --- TEST SUITE ---

    public static void runUC2Tests() {
        System.out.println("\n--- Running UC2 Test Cases ---");

        // Inch Tests
        assertTest("Inches_SameValue", compareInches(1.0, 1.0), true);
        assertTest("Inches_DifferentValue", compareInches(1.0, 2.0), false);

        // Null/Type tests using objects directly
        Inches inchObj = new Inches(1.0);
        assertTest("Inches_NullComparison", inchObj.equals(null), false);
        assertTest("Inches_Reflexive", inchObj.equals(inchObj), true);

        // Feet Tests
        assertTest("Feet_SameValue", compareFeet(1.0, 1.0), true);
        assertTest("Feet_DifferentValue", compareFeet(1.0, 2.0), false);
    }

    private static void assertTest(String name, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "[PASS] " : "[FAIL] ") + name);
    }
}
