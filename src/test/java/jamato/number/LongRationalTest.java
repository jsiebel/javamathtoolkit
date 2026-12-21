package jamato.number;

import static jamato.number.LongRational.NAN;
import static jamato.number.LongRational.NEGATIVE_INFINITY;
import static jamato.number.LongRational.ONE;
import static jamato.number.LongRational.POSITIVE_INFINITY;
import static jamato.number.LongRational.ZERO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.math.RoundingMode;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LongRationalTest{
	
	@ParameterizedTest
	@MethodSource
	void testNegate(LongRational value, LongRational result){
		assertEquals(result, value.negate());
	}
	
	static Stream<Arguments> testNegate(){
		return Stream.of(
				Arguments.of(new LongRational(-34, 93), new LongRational(34, 93)),
				Arguments.of(ZERO, ZERO),
				Arguments.of(NAN, NAN),
				Arguments.of(new LongRational(Long.MIN_VALUE), POSITIVE_INFINITY),
				Arguments.of(new LongRational(Long.MIN_VALUE, 3), new LongRational(Long.MIN_VALUE / 3 * 2 + 1, 2)),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testIsZero(LongRational value, boolean result){
		assertEquals(result, value.isZero());
	}
	
	static Stream<Arguments> testIsZero(){
		return Stream.of(
				Arguments.of(new LongRational(9922, 112), false),
				Arguments.of(ZERO, true),
				Arguments.of(ONE, false),
				Arguments.of(NAN, false),
				Arguments.of(POSITIVE_INFINITY, false),
				Arguments.of(NEGATIVE_INFINITY, false));
	}
	
	@ParameterizedTest
	@MethodSource
	void testAdd(LongRational summand1, LongRational summand2, LongRational result){
		assertEquals(result, summand1.add(summand2));
	}
	
	static Stream<Arguments> testAdd(){
		return Stream.of(
				Arguments.of(new LongRational(2, 4), new LongRational(2, 8), new LongRational(3, 4)),
				Arguments.of(new LongRational(0, 1), new LongRational(0, 3400), new LongRational(0, 4)),
				Arguments.of(new LongRational(13, 30), new LongRational(2, 30), new LongRational(1, 2)),
				Arguments.of(new LongRational(1, Long.MAX_VALUE), new LongRational(-1, Long.MAX_VALUE), ZERO),
				Arguments.of(new LongRational(Long.MAX_VALUE), new LongRational(-Long.MAX_VALUE), ZERO),
				Arguments.of(
						new LongRational(1, 1_000_000_000_000_000_000L - 1),
						new LongRational(1, 1_000_000_000_000_000_000L + 1),
						new LongRational(2, 1_000_000_000_000_000_000L)),
				
				Arguments.of(NAN, NAN, NAN),
				Arguments.of(NAN, NEGATIVE_INFINITY, NAN),
				Arguments.of(NAN, new LongRational(756), NAN),
				Arguments.of(NAN, POSITIVE_INFINITY, NAN),
				
				Arguments.of(NEGATIVE_INFINITY, NAN, NAN),
				Arguments.of(NEGATIVE_INFINITY, NEGATIVE_INFINITY, NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, new LongRational(-757), NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY, NAN),
				
				Arguments.of(new LongRational(758), NAN, NAN),
				Arguments.of(new LongRational(-759), NEGATIVE_INFINITY, NEGATIVE_INFINITY),
				Arguments.of(new LongRational(760), POSITIVE_INFINITY, POSITIVE_INFINITY),
				
				Arguments.of(POSITIVE_INFINITY, NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, NEGATIVE_INFINITY, NAN),
				Arguments.of(POSITIVE_INFINITY, new LongRational(-761), POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, POSITIVE_INFINITY, POSITIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testAddLong(LongRational summand1, long summand2, LongRational result){
		assertEquals(result, summand1.add(summand2));
	}
	
	static Stream<Arguments> testAddLong(){
		return Stream.of(
				Arguments.of(NAN, 17, NAN),
				Arguments.of(POSITIVE_INFINITY, 217, POSITIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, 9973, NEGATIVE_INFINITY),
				Arguments.of(new LongRational(17, 18), -19, new LongRational(-325, 18)));
	}
	
	@ParameterizedTest
	@MethodSource
	void testSubtract(LongRational minuend, LongRational subtrahend, LongRational result){
		assertEquals(result, minuend.subtract(subtrahend));
	}
	
	static Stream<Arguments> testSubtract(){
		return Stream.of(
				Arguments.of(new LongRational(2, 4), new LongRational(2, 8), new LongRational(1, 4)),
				Arguments.of(new LongRational(0, 1), new LongRational(0, 3400), new LongRational(0, 4)),
				Arguments.of(new LongRational(27, 50), new LongRational(2, 50), new LongRational(1, 2)),
				Arguments.of(new LongRational(1, Long.MAX_VALUE), new LongRational(1, Long.MAX_VALUE), ZERO),
				Arguments.of(new LongRational(Long.MAX_VALUE), new LongRational(Long.MAX_VALUE), ZERO),
				Arguments.of(
						new LongRational(-1, 2_000_000_000_000_000_000L - 1),
						new LongRational(1, 2_000_000_000_000_000_000L + 1),
						new LongRational(-2, 2_000_000_000_000_000_000L)),
				Arguments.of(
						new LongRational(-4_000_000_000_000_000_000L),
						new LongRational(8_000_000_000_000_000_000L),
						NEGATIVE_INFINITY),
				
				Arguments.of(NAN, NAN, NAN),
				Arguments.of(NAN, NEGATIVE_INFINITY, NAN),
				Arguments.of(NAN, new LongRational(-220), NAN),
				Arguments.of(NAN, POSITIVE_INFINITY, NAN),
				
				Arguments.of(NEGATIVE_INFINITY, NAN, NAN),
				Arguments.of(NEGATIVE_INFINITY, NEGATIVE_INFINITY, NAN),
				Arguments.of(NEGATIVE_INFINITY, new LongRational(221), NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY, NEGATIVE_INFINITY),
				
				Arguments.of(new LongRational(-222), NAN, NAN),
				Arguments.of(new LongRational(223), NEGATIVE_INFINITY, POSITIVE_INFINITY),
				Arguments.of(new LongRational(-224), POSITIVE_INFINITY, NEGATIVE_INFINITY),
				
				Arguments.of(POSITIVE_INFINITY, NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, NEGATIVE_INFINITY, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, new LongRational(225), POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, POSITIVE_INFINITY, NAN));
	}
	
	@ParameterizedTest
	@MethodSource
	void testSubtractLong(LongRational minuend, long subtrahend, LongRational result){
		assertEquals(result, minuend.subtract(subtrahend));
	}
	
	static Stream<Arguments> testSubtractLong(){
		return Stream.of(
				Arguments.of(new LongRational(23, 3), 10, new LongRational(-7, 3)),
				Arguments.of(NAN, 17, NAN),
				Arguments.of(POSITIVE_INFINITY, 217, POSITIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, 9973, NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testInvert(LongRational value, LongRational result){
		assertEquals(result, value.invert());
	}
	
	static Stream<Arguments> testInvert(){
		return Stream.of(
				Arguments.of(new LongRational(557, 26), new LongRational(26, 557)),
				Arguments.of(ZERO, POSITIVE_INFINITY),
				Arguments.of(NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, ZERO),
				Arguments.of(NEGATIVE_INFINITY, ZERO));
	}
	
	@ParameterizedTest
	@MethodSource
	void testIsOne(LongRational value, boolean result){
		assertEquals(result, value.isOne());
	}
	
	static Stream<Arguments> testIsOne(){
		return Stream.of(
				Arguments.of(new LongRational(992, 1012), false),
				Arguments.of(ZERO, false),
				Arguments.of(ONE, true),
				Arguments.of(NAN, false),
				Arguments.of(POSITIVE_INFINITY, false),
				Arguments.of(NEGATIVE_INFINITY, false));
	}
	
	@ParameterizedTest
	@MethodSource
	void testMultiply(LongRational factor1, LongRational factor2, LongRational result){
		assertEquals(result, factor1.multiply(factor2));
	}
	
	static Stream<Arguments> testMultiply(){
		return Stream.of(
				Arguments.of(new LongRational(3, 8), new LongRational(4, 6), new LongRational(1, 4)),
				
				Arguments.of(NAN, NAN, NAN),
				Arguments.of(NAN, NEGATIVE_INFINITY, NAN),
				Arguments.of(NAN, ZERO, NAN),
				Arguments.of(NAN, new LongRational(-320), NAN),
				Arguments.of(NAN, POSITIVE_INFINITY, NAN),
				
				Arguments.of(NEGATIVE_INFINITY, NAN, NAN),
				Arguments.of(NEGATIVE_INFINITY, NEGATIVE_INFINITY, POSITIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, ZERO, NAN),
				Arguments.of(NEGATIVE_INFINITY, new LongRational(321), NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY, NEGATIVE_INFINITY),
				
				Arguments.of(new LongRational(-322), NAN, NAN),
				Arguments.of(new LongRational(323), NEGATIVE_INFINITY, NEGATIVE_INFINITY),
				Arguments.of(new LongRational(324), ZERO, ZERO),
				Arguments.of(new LongRational(-325), POSITIVE_INFINITY, NEGATIVE_INFINITY),
				
				Arguments.of(POSITIVE_INFINITY, NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, NEGATIVE_INFINITY, NEGATIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, ZERO, NAN),
				Arguments.of(POSITIVE_INFINITY, new LongRational(326), POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, POSITIVE_INFINITY, POSITIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testMultiplyByLong(LongRational factor1, long factor2, LongRational result){
		assertEquals(result, factor1.multiply(factor2));
	}
	
	static Stream<Arguments> testMultiplyByLong(){
		return Stream.of(
				Arguments.of(new LongRational(4, 8), 0, ZERO),
				Arguments.of(new LongRational(25, 15), 10, new LongRational(50, 3)),
				Arguments.of(new LongRational(253, -7), 0, ZERO),
				Arguments.of(NAN, 5, NAN),
				Arguments.of(NEGATIVE_INFINITY, -35, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, -31, NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testDivide(LongRational dividend, LongRational divisor, LongRational result){
		assertEquals(result, dividend.divide(divisor));
	}
	
	static Stream<Arguments> testDivide(){
		return Stream.of(
				Arguments.of(new LongRational(3, 8), new LongRational(24, 5), new LongRational(5, 64)),
				
				Arguments.of(NAN, NAN, NAN),
				Arguments.of(NAN, NEGATIVE_INFINITY, NAN),
				Arguments.of(NAN, ZERO, NAN),
				Arguments.of(NAN, new LongRational(-420), NAN),
				Arguments.of(NAN, POSITIVE_INFINITY, NAN),
				
				Arguments.of(NEGATIVE_INFINITY, NAN, NAN),
				Arguments.of(NEGATIVE_INFINITY, NEGATIVE_INFINITY, NAN),
				Arguments.of(NEGATIVE_INFINITY, ZERO, NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, new LongRational(421), NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY, NAN),
				
				Arguments.of(new LongRational(-422), NAN, NAN),
				Arguments.of(new LongRational(423), NEGATIVE_INFINITY, ZERO),
				Arguments.of(new LongRational(424), ZERO, POSITIVE_INFINITY),
				Arguments.of(new LongRational(-425), POSITIVE_INFINITY, ZERO),
				
				Arguments.of(POSITIVE_INFINITY, NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, NEGATIVE_INFINITY, NAN),
				Arguments.of(POSITIVE_INFINITY, ZERO, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, new LongRational(425), POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, POSITIVE_INFINITY, NAN));
	}
	
	@ParameterizedTest
	@MethodSource
	void testDivideByLong(LongRational dividend, long divisor, LongRational result){
		assertEquals(result, dividend.divide(divisor));
	}
	
	static Stream<Arguments> testDivideByLong(){
		return Stream.of(
				Arguments.of(new LongRational(4, 8), 3, new LongRational(1, 6)),
				
				Arguments.of(NAN, 4, NAN),
				Arguments.of(NAN, -5, NAN),
				Arguments.of(NEGATIVE_INFINITY, 6, NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, -7, POSITIVE_INFINITY),
				
				Arguments.of(POSITIVE_INFINITY, 8, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, -9, NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testPow(LongRational base, int exponent, LongRational result){
		assertEquals(result, base.pow(exponent));
	}
	
	static Stream<Arguments> testPow(){
		return Stream.of(
				Arguments.of(new LongRational(-5, 9), 2, new LongRational(25, 81)),
				Arguments.of(new LongRational(8, 3), -3, new LongRational(27, 512)),
				Arguments.of(new LongRational(831), 0, ONE),
				Arguments.of(NAN, 72, NAN),
				Arguments.of(NEGATIVE_INFINITY, 93, NEGATIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, 94, POSITIVE_INFINITY),
				Arguments.of(POSITIVE_INFINITY, 95, POSITIVE_INFINITY),
				Arguments.of(ZERO, -96, POSITIVE_INFINITY),
				Arguments.of(ZERO, 97, ZERO));
	}
	
	@ParameterizedTest
	@MethodSource
	void testSignum(LongRational value, int result){
		assertEquals(result, value.signum());
	}
	
	static Stream<Arguments> testSignum(){
		return Stream.of(
				Arguments.of(new LongRational(-417, -211), 1),
				Arguments.of(new LongRational(7190, -44582), -1),
				Arguments.of(NEGATIVE_INFINITY, -1),
				Arguments.of(ZERO, 0),
				Arguments.of(NAN, 0),
				Arguments.of(POSITIVE_INFINITY, 1));
	}
	
	@ParameterizedTest
	@MethodSource
	void testAbsolute(LongRational value, LongRational result){
		assertEquals(result, value.absolute());
	}
	
	static Stream<Arguments> testAbsolute(){
		return Stream.of(
				Arguments.of(new LongRational(319, -12), new LongRational(319, 12)),
				Arguments.of(new LongRational(320, 13), new LongRational(320, 13)),
				Arguments.of(NEGATIVE_INFINITY, POSITIVE_INFINITY),
				Arguments.of(ZERO, ZERO),
				Arguments.of(NAN, NAN),
				Arguments.of(POSITIVE_INFINITY, POSITIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testRound(LongRational value, RoundingMode roundingMode, long result){
		assertEquals(result, value.round(roundingMode));
	}
	
	static Stream<Arguments> testRound(){
		return Stream.of(
				Arguments.of(new LongRational(0), RoundingMode.HALF_UP, 0),
				Arguments.of(new LongRational(1000), RoundingMode.HALF_UP, 1000),
				Arguments.of(new LongRational(-1000), RoundingMode.HALF_UP, -1000),
				
				Arguments.of(new LongRational(-27, 4), RoundingMode.DOWN, -6),
				Arguments.of(new LongRational(-27, 4), RoundingMode.HALF_DOWN, -7),
				Arguments.of(new LongRational(-27, 4), RoundingMode.HALF_EVEN, -7),
				Arguments.of(new LongRational(-27, 4), RoundingMode.HALF_UP, -7),
				Arguments.of(new LongRational(-27, 4), RoundingMode.UP, -7),
				
				Arguments.of(new LongRational(-5, 2), RoundingMode.DOWN, -2),
				Arguments.of(new LongRational(-5, 2), RoundingMode.HALF_DOWN, -2),
				Arguments.of(new LongRational(-5, 2), RoundingMode.HALF_EVEN, -2),
				Arguments.of(new LongRational(-5, 2), RoundingMode.HALF_UP, -3),
				Arguments.of(new LongRational(-5, 2), RoundingMode.UP, -3),
				
				Arguments.of(new LongRational(5, 2), RoundingMode.DOWN, 2),
				Arguments.of(new LongRational(5, 2), RoundingMode.HALF_DOWN, 2),
				Arguments.of(new LongRational(5, 2), RoundingMode.HALF_EVEN, 2),
				Arguments.of(new LongRational(5, 2), RoundingMode.HALF_UP, 3),
				Arguments.of(new LongRational(5, 2), RoundingMode.UP, 3),
				
				Arguments.of(new LongRational(-7, 2), RoundingMode.HALF_EVEN, -4),
				Arguments.of(NEGATIVE_INFINITY, RoundingMode.HALF_EVEN, Long.MIN_VALUE),
				Arguments.of(NAN, RoundingMode.HALF_EVEN, 0),
				Arguments.of(POSITIVE_INFINITY, RoundingMode.HALF_EVEN, Long.MAX_VALUE));
	}
	
	@ParameterizedTest
	@MethodSource
	void testCeil(LongRational value, long result){
		assertEquals(result, value.ceil());
	}
	
	static Stream<Arguments> testCeil(){
		return Stream.of(
				Arguments.of(new LongRational(-27, 4), -6),
				Arguments.of(new LongRational(-5, 2), -2),
				Arguments.of(new LongRational(5, 2), 3));
	}
	
	@ParameterizedTest
	@MethodSource
	void testFloor(LongRational value, long result){
		assertEquals(result, value.floor());
	}
	
	static Stream<Arguments> testFloor(){
		return Stream.of(
				Arguments.of(new LongRational(-27, 4), -7),
				Arguments.of(new LongRational(-5, 2), -3),
				Arguments.of(new LongRational(5, 2), 2));
	}
	
	@ParameterizedTest
	@MethodSource
	void testDoubleValue(LongRational value, double result){
		assertEquals(result, value.doubleValue(), 1e-9);
	}
	
	static Stream<Arguments> testDoubleValue(){
		return Stream.of(
				Arguments.of(new LongRational(430, 37000), 430.0 / 37000),
				Arguments.of(NAN, Double.NaN),
				Arguments.of(POSITIVE_INFINITY, Double.POSITIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testFloatValue(LongRational value, float result){
		assertEquals(result, value.floatValue(), 1e-3);
	}
	
	static Stream<Arguments> testFloatValue(){
		return Stream.of(
				Arguments.of(new LongRational(45000, 37), 45000.0f / 37),
				Arguments.of(NAN, Float.NaN),
				Arguments.of(POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
				Arguments.of(NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testIntValue(LongRational value, int result){
		assertEquals(result, value.intValue());
	}
	
	static Stream<Arguments> testIntValue(){
		return Stream.of(
				Arguments.of(new LongRational(103, 9), 103 / 9),
				Arguments.of(new LongRational(-7, 101), 0));
	}
	
	@ParameterizedTest
	@MethodSource
	void testLongValue(LongRational value, long result){
		assertEquals(result, value.longValue());
	}
	
	static Stream<Arguments> testLongValue(){
		return Stream.of(
				Arguments.of(new LongRational(101, 7), 101L / 7),
				Arguments.of(new LongRational(-7, 101), 0L));
	}
	
	@ParameterizedTest
	@MethodSource
	void testToBigRational(LongRational longRational, BigRational expected){
		assertEquals(expected, longRational.toBigRational());
	}
	
	static Stream<Arguments> testToBigRational(){
		return Stream.of(
				Arguments.of(new LongRational(-5, 73), new BigRational(-5, 73)),
				Arguments.of(LongRational.ZERO, BigRational.ZERO),
				Arguments.of(LongRational.NAN, BigRational.NAN),
				Arguments.of(LongRational.POSITIVE_INFINITY, BigRational.POSITIVE_INFINITY),
				Arguments.of(LongRational.NEGATIVE_INFINITY, BigRational.NEGATIVE_INFINITY));
	}
	
	@ParameterizedTest
	@MethodSource
	void testCompareTo(LongRational value1, LongRational value2, int result){
		assertEquals(result, value1.compareTo(value2));
	}
	
	static Stream<Arguments> testCompareTo(){
		return Stream.of(
				Arguments.of(new LongRational(-3, 99), new LongRational(-4, 100), 1),
				Arguments.of(
						new LongRational(Long.MAX_VALUE, Long.MAX_VALUE - 1),
						new LongRational(Long.MAX_VALUE - 1, Long.MAX_VALUE - 2),
						-1),
				Arguments.of(ZERO, ZERO, 0),
				Arguments.of(ZERO, ONE, -1),
				Arguments.of(ONE, ZERO, 1),
				Arguments.of(ONE, POSITIVE_INFINITY, -1),
				Arguments.of(ONE, NEGATIVE_INFINITY, 1),
				Arguments.of(ONE, NAN, -1),
				Arguments.of(NAN, NEGATIVE_INFINITY, 1),
				Arguments.of(POSITIVE_INFINITY, NAN, -1),
				Arguments.of(POSITIVE_INFINITY, ONE, 1));
	}
	
	@ParameterizedTest
	@MethodSource
	void testValueOf(String string, LongRational expected){
		assertEquals(expected, LongRational.valueOf(string));
	}
	
	static Stream<Arguments> testValueOf(){
		return Stream.of(
				arguments("-5", new LongRational(-5)),
				arguments("93/7", new LongRational(93, 7)),
				arguments("2/0", LongRational.POSITIVE_INFINITY),
				arguments("-1/0", LongRational.NEGATIVE_INFINITY),
				arguments("0/0", LongRational.NAN));
	}
}
