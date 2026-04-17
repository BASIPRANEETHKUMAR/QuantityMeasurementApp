/**
 * QuantityMeasurementApp: UC1 - Feet Measurement Equality
 * This combined code includes the core application logic and the unit tests.
 */
import java.util.Objects;

// Main Class
public class QuantityMeasurementApp {

    // Inner Class representing the Feet unit
    public static class Feet {
        private final double value; // Encapsulation & Immutability

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Same Reference Check (Reflexive)
            if (this == obj) return true;

            // 2. Null and Type Check (Type Safety)
            if (obj == null || getClass() != obj.getClass()) return false;

            // 3. Cast and Value Comparison
            Feet feet = (Feet) obj;

            // 4. Use Double.compare for precise floating-point comparison
            return Double.compare(feet.value, value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }

    // --- MAIN METHOD FOR DEMONSTRATION ---
    public static void main(String[] args) {
        System.out.println("--- Quantity Measurement App: UC1 ---");

        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        Feet feet3 = new Feet(2.0);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + feet1.equals(feet2) + ")");

        System.out.println("\nInput: 1.0 ft and 2.0 ft");
        System.out.println("Output: Equal (" + feet1.equals(feet3) + ")");

        runTests();
    }

    // --- MANUAL TEST SUITE (Simulating JUnit) ---
    public static void runTests() {
        System.out.println("\n--- Running Test Cases ---");

        // Test 1: Same Value
        assertTest("testEquality_SameValue", new Feet(1.0).equals(new Feet(1.0)), true);

        // Test 2: Different Value
        assertTest("testEquality_DifferentValue", new Feet(1.0).equals(new Feet(2.0)), false);

        // Test 3: Null Comparison
        assertTest("testEquality_NullComparison", new Feet(1.0).equals(null), false);

        // Test 4: Same Reference
        Feet ref = new Feet(1.0);
        assertTest("testEquality_SameReference", ref.equals(ref), true);

        // Test 5: Different Type
        assertTest("testEquality_NonNumericInput", new Feet(1.0).equals("1.0"), false);
    }

    private static void assertTest(String testName, boolean actual, boolean expected) {
        if (actual == expected) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName + " (Expected " + expected + " but got " + actual + ")");
        }
    }
}
