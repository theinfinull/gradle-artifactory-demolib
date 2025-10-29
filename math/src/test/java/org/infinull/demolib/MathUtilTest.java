package org.infinull.demolib;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

/**
 * Unit tests for {@link MathUtil}
 */
@SuppressWarnings("unused")
class MathUtilTest {

    // ============================= Integer Operations =============================
    @Nested
    @DisplayName("Integer operations")
    class IntegerOps {
        // ---- Test data sources ----
        static Stream<Arguments> addCases() {
            return Stream.of(
                    Arguments.of(1, 2, 3),
                    Arguments.of(-1, 5, 4),
                    Arguments.of(0, 0, 0),
                    Arguments.of(-3, -7, -10)
            );
        }

        static Stream<Arguments> subtractCases() {
            return Stream.of(
                    Arguments.of(5, 2, 3),
                    Arguments.of(2, 5, -3),
                    Arguments.of(0, 0, 0),
                    Arguments.of(-2, -3, 1)
            );
        }

        static Stream<Arguments> multiplyCases() {
            return Stream.of(
                    Arguments.of(3, 4, 12),
                    Arguments.of(-3, 4, -12),
                    Arguments.of(-3, -4, 12),
                    Arguments.of(0, 999, 0)
            );
        }

        static Stream<Arguments> divideCases() {
            return Stream.of(
                    Arguments.of(8, 4, 2),
                    Arguments.of(-8, 4, -2),
                    Arguments.of(8, -4, -2),
                    Arguments.of(-9, -3, 3)
            );
        }

        // ---- Tests ----
        @ParameterizedTest(name = "add({0}, {1}) = {2}")
        @MethodSource("addCases")
        void testAdd(Integer a, Integer b, Integer expected) {
            Assertions.assertEquals(expected, MathUtil.add(a, b));
        }

        @ParameterizedTest(name = "subtract({0}, {1}) = {2}")
        @MethodSource("subtractCases")
        void testSubtract(Integer a, Integer b, Integer expected) {
            Assertions.assertEquals(expected, MathUtil.subtract(a, b));
        }

        @ParameterizedTest(name = "multiply({0}, {1}) = {2}")
        @MethodSource("multiplyCases")
        void testMultiply(Integer a, Integer b, Integer expected) {
            Assertions.assertEquals(expected, MathUtil.multiply(a, b));
        }

        @ParameterizedTest(name = "divide({0}, {1}) = {2}")
        @MethodSource("divideCases")
        void testDivide(Integer a, Integer b, Integer expected) {
            Assertions.assertEquals(expected, MathUtil.divide(a, b));
        }

        @Test
        @DisplayName("divide by zero throws")
        void testDivideByZero() {
            Assertions.assertThrows(IllegalArgumentException.class, () -> MathUtil.divide(5, 0));
        }
    }

    // ============================= Long Operations =============================
    @Nested
    @DisplayName("Long operations")
    class LongOps {
        static Stream<Arguments> addCases() {
            return Stream.of(
                    Arguments.of(1L, 2L, 3L),
                    Arguments.of(-5L, 10L, 5L),
                    Arguments.of(0L, 0L, 0L)
            );
        }

        static Stream<Arguments> subtractCases() {
            return Stream.of(
                    Arguments.of(10L, 3L, 7L),
                    Arguments.of(3L, 10L, -7L),
                    Arguments.of(-3L, -10L, 7L)
            );
        }

        static Stream<Arguments> multiplyCases() {
            return Stream.of(
                    Arguments.of(2L, 5L, 10L),
                    Arguments.of(-2L, 5L, -10L),
                    Arguments.of(-2L, -5L, 10L),
                    Arguments.of(0L, 123456L, 0L)
            );
        }

        static Stream<Arguments> divideCases() {
            return Stream.of(
                    Arguments.of(15L, 3L, 5L),
                    Arguments.of(-15L, 3L, -5L),
                    Arguments.of(15L, -3L, -5L),
                    Arguments.of(-16L, -4L, 4L)
            );
        }

        @ParameterizedTest(name = "add({0}, {1}) = {2}")
        @MethodSource("addCases")
        void testAdd(Long a, Long b, Long expected) {
            Assertions.assertEquals(expected, MathUtil.add(a, b));
        }

        @ParameterizedTest(name = "subtract({0}, {1}) = {2}")
        @MethodSource("subtractCases")
        void testSubtract(Long a, Long b, Long expected) {
            Assertions.assertEquals(expected, MathUtil.subtract(a, b));
        }

        @ParameterizedTest(name = "multiply({0}, {1}) = {2}")
        @MethodSource("multiplyCases")
        void testMultiply(Long a, Long b, Long expected) {
            Assertions.assertEquals(expected, MathUtil.multiply(a, b));
        }

        @ParameterizedTest(name = "divide({0}, {1}) = {2}")
        @MethodSource("divideCases")
        void testDivide(Long a, Long b, Long expected) {
            Assertions.assertEquals(expected, MathUtil.divide(a, b));
        }

        @Test
        @DisplayName("divide by zero throws")
        void testDivideByZero() {
            Assertions.assertThrows(IllegalArgumentException.class, () -> MathUtil.divide(5L, 0L));
        }
    }

    // ============================= Double Operations =============================
    @Nested
    @DisplayName("Double operations")
    class DoubleOps {
        static Stream<Arguments> addCases() {
            return Stream.of(
                    Arguments.of(1.0, 2.5, 3.5),
                    Arguments.of(-1.25, 1.25, 0.0),
                    Arguments.of(0.0, 0.0, 0.0)
            );
        }

        static Stream<Arguments> subtractCases() {
            return Stream.of(
                    Arguments.of(5.5, 2.0, 3.5),
                    Arguments.of(2.0, 5.5, -3.5),
                    Arguments.of(-2.0, -5.5, 3.5)
            );
        }

        static Stream<Arguments> multiplyCases() {
            return Stream.of(
                    Arguments.of(3.0, 2.5, 7.5),
                    Arguments.of(-3.0, 2.5, -7.5),
                    Arguments.of(-3.0, -2.5, 7.5),
                    Arguments.of(0.0, 123.456, 0.0)
            );
        }

        static Stream<Arguments> divideCases() {
            return Stream.of(
                    Arguments.of(7.5, 2.5, 3.0),
                    Arguments.of(-7.5, 2.5, -3.0),
                    Arguments.of(7.5, -2.5, -3.0),
                    Arguments.of(-9.0, -3.0, 3.0)
            );
        }

        private static final double EPS = 1e-9;

        @ParameterizedTest(name = "add({0}, {1}) ~= {2}")
        @MethodSource("addCases")
        void testAdd(Double a, Double b, Double expected) {
            Assertions.assertEquals(expected, MathUtil.add(a, b), EPS);
        }

        @ParameterizedTest(name = "subtract({0}, {1}) ~= {2}")
        @MethodSource("subtractCases")
        void testSubtract(Double a, Double b, Double expected) {
            Assertions.assertEquals(expected, MathUtil.subtract(a, b), EPS);
        }

        @ParameterizedTest(name = "multiply({0}, {1}) ~= {2}")
        @MethodSource("multiplyCases")
        void testMultiply(Double a, Double b, Double expected) {
            Assertions.assertEquals(expected, MathUtil.multiply(a, b), EPS);
        }

        @ParameterizedTest(name = "divide({0}, {1}) ~= {2}")
        @MethodSource("divideCases")
        void testDivide(Double a, Double b, Double expected) {
            Assertions.assertEquals(expected, MathUtil.divide(a, b), EPS);
        }

        @Test
        @DisplayName("divide by zero throws")
        void testDivideByZero() {
            Assertions.assertThrows(IllegalArgumentException.class, () -> MathUtil.divide(5.0, 0.0));
        }
    }

    // ============================= Float Operations =============================
    @Nested
    @DisplayName("Float operations")
    class FloatOps {
        static Stream<Arguments> addCases() {
            return Stream.of(
                    Arguments.of(1.0f, 2.5f, 3.5f),
                    Arguments.of(-1.25f, 1.25f, 0.0f),
                    Arguments.of(0.0f, 0.0f, 0.0f)
            );
        }

        static Stream<Arguments> subtractCases() {
            return Stream.of(
                    Arguments.of(5.5f, 2.0f, 3.5f),
                    Arguments.of(2.0f, 5.5f, -3.5f),
                    Arguments.of(-2.0f, -5.5f, 3.5f)
            );
        }

        static Stream<Arguments> multiplyCases() {
            return Stream.of(
                    Arguments.of(3.0f, 2.5f, 7.5f),
                    Arguments.of(-3.0f, 2.5f, -7.5f),
                    Arguments.of(-3.0f, -2.5f, 7.5f),
                    Arguments.of(0.0f, 123.456f, 0.0f)
            );
        }

        static Stream<Arguments> divideCases() {
            return Stream.of(
                    Arguments.of(7.5f, 2.5f, 3.0f),
                    Arguments.of(-7.5f, 2.5f, -3.0f),
                    Arguments.of(7.5f, -2.5f, -3.0f),
                    Arguments.of(-9.0f, -3.0f, 3.0f)
            );
        }

        private static final float EPS = 1e-6f;

        @ParameterizedTest(name = "add({0}, {1}) ~= {2}")
        @MethodSource("addCases")
        void testAdd(Float a, Float b, Float expected) {
            Assertions.assertEquals(expected, MathUtil.add(a, b), EPS);
        }

        @ParameterizedTest(name = "subtract({0}, {1}) ~= {2}")
        @MethodSource("subtractCases")
        void testSubtract(Float a, Float b, Float expected) {
            Assertions.assertEquals(expected, MathUtil.subtract(a, b), EPS);
        }

        @ParameterizedTest(name = "multiply({0}, {1}) ~= {2}")
        @MethodSource("multiplyCases")
        void testMultiply(Float a, Float b, Float expected) {
            Assertions.assertEquals(expected, MathUtil.multiply(a, b), EPS);
        }

        @ParameterizedTest(name = "divide({0}, {1}) ~= {2}")
        @MethodSource("divideCases")
        void testDivide(Float a, Float b, Float expected) {
            Assertions.assertEquals(expected, MathUtil.divide(a, b), EPS);
        }

        @Test
        @DisplayName("divide by zero throws")
        void testDivideByZero() {
            Assertions.assertThrows(IllegalArgumentException.class, () -> MathUtil.divide(5.0f, 0.0f));
        }
    }

    // ============================= Behavior / Robustness Edge Cases =============================
    @Nested
    @DisplayName("Edge cases & robustness")
    class EdgeCases {
        @Test
        @DisplayName("Null operands produce NullPointerException due to unboxing")
        void testNullOperands() {
            // Documenting current behavior: passing null causes NPE (acceptable given no contract for null safety)
            Assertions.assertThrows(NullPointerException.class, () -> MathUtil.add(null, 1));
        }
    }
}
