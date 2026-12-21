package jamato.number;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

import jamato.algebra.GCD;
import jamato.algebra.Ring;

/**
 * An immutable rational number with a long numerator and denominator. The numerator and denominator are reduced, the
 * denominator is never negative. In case of an overflow of the numerator or denominator in the result of an operation,
 * the result is approximated.
 * <p>
 * Operations on the special values {@link #POSITIVE_INFINITY}, {@link #NEGATIVE_INFINITY} and {@link #NAN} behave like
 * their equivalents in the {@link Double} class.
 * 
 * @author JSiebel
 *
 */
public class LongRational extends Number implements Ring<LongRational>, Comparable<LongRational> {
	
	private static final long serialVersionUID = -1358115182615374506L;
	
	/** The LongRational constant 0 */
	public static final LongRational ZERO = new LongRational(0, 1);
	
	/** The LongRational constant 1 */
	public static final LongRational ONE = new LongRational(1, 1);
	
	/** The LongRational constant NAN */
	public static final LongRational NAN = new LongRational(0, 0);
	
	/** The LongRational constant positive infinity */
	public static final LongRational POSITIVE_INFINITY = new LongRational(1, 0);
	
	/** The LongRational constant negative infinity */
	public static final LongRational NEGATIVE_INFINITY = new LongRational(-1, 0);
	
	/** The numerator of this LongRational. */
	public final long numerator;
	
	/** The denominator of this LongRational. */
	public final long denominator;
	
	/**
	 * Creates an LongRational from a long numerator and denominator.
	 * 
	 * @param numerator the numerator
	 * @param denominator the denominator
	 */
	public LongRational(long numerator, long denominator){
		this(numerator, denominator, GCD.of(numerator, denominator));
	}
	
	/**
	 * Creates an LongRational with the value equal to {@code numerator/1}.
	 * 
	 * @param numerator the numerator
	 */
	public LongRational(long numerator){
		this.numerator = numerator;
		this.denominator = 1;
	}
	
	protected LongRational(long numerator, long denominator, long gcd){
		if (gcd == 0){
			this.numerator = 0;
			this.denominator = 0;
		}else if (denominator < 0){
			this.numerator = -numerator / gcd;
			this.denominator = -denominator / gcd;
		}else{
			this.numerator = numerator / gcd;
			this.denominator = denominator / gcd;
		}
	}
	
	@Override
	public LongRational negate(){
		if (!isFinite()) {
			return getNonFiniteValueBySign(-signum());
		}else if (numerator == Long.MIN_VALUE){
			return POSITIVE_INFINITY;
		} else {
			return new LongRational(-numerator, denominator, 1);
		}
	}
	
	@Override
	public boolean isZero() {
		return numerator == 0 && denominator != 0;
	}
	
	@Override
	public LongRational add(LongRational summand){
		if (isFinite() && summand.isFinite()){
			long resultNumerator = numerator * summand.denominator + summand.numerator * denominator;
			long resultDenominator = denominator * summand.denominator;
			long gcd = GCD.of(resultNumerator, resultDenominator);
			return new LongRational(resultNumerator / gcd, resultDenominator / gcd);
		} else if (isFinite()) {
			return summand;
		} else if (summand.isFinite()) {
			return this;
		} else if (numerator == summand.numerator) {
			return this;
		} else {
			return NAN;
		}
	}
	
	/**
	 * Returns an LongRational with the value {@code (this + summand)}.
	 * 
	 * @param summand value to be added to this LongRational
	 * @return {@code (this + summand)}
	 */
	public LongRational add(long summand){
		if (isFinite()) {
			return new LongRational(numerator + denominator * summand, denominator);
		} else {
			return this;
		}
	}
	
	@Override
	public LongRational subtract(LongRational subtrahend){
		if (isFinite() && subtrahend.isFinite()) {
			long resultNumerator = numerator * subtrahend.denominator
					- subtrahend.numerator * denominator;
			long resultDenominator = denominator * subtrahend.denominator;
			long gcd = GCD.of(resultNumerator, resultDenominator);
			return new LongRational(resultNumerator / gcd, resultDenominator / gcd);
		} else if (isFinite()) {
			return subtrahend.negate();
		} else if (subtrahend.isFinite()) {
			return this;
		} else if (numerator == -subtrahend.numerator) {
			return this;
		} else {
			return NAN;
		}
	}
	
	/**
	 * Returns an LongRational with the value {@code (this - subtrahend)}.
	 * 
	 * @param subtrahend value to be subtracted from this LongRational
	 * @return {@code (this - subtrahend)}
	 */
	public LongRational subtract(long subtrahend){
		if (isFinite()) {
			return new LongRational(numerator - denominator * subtrahend, denominator);
		} else {
			return this;
		}
	}
	
	@Override
	public LongRational invert(){
		return new LongRational(denominator, numerator, 1);
	}
	
	@Override
	public boolean isOne() {
		return equals(ONE);
	}
	
	@Override
	public LongRational multiply(LongRational factor){
		if (!isFinite() || !factor.isFinite()) {
			return getNonFiniteValueBySign((long) signum() * factor.signum());
		} else if (isZero() || factor.isZero()) {
			return ZERO;
		} else {
			long gcd1 = GCD.of(numerator, factor.denominator);
			long gcd2 = GCD.of(factor.numerator, denominator);
			return new LongRational(
					numerator / gcd1 * factor.numerator / gcd2,
					denominator / gcd2 * factor.denominator / gcd1);
		}
	}
	
	/**
	 * Returns a multiple of this.
	 * 
	 * @param factor a long factor
	 * @return {@code (this * factor)}
	 */
	@Override
	public LongRational multiply(long factor){
		if (!isFinite()) {
			return getNonFiniteValueBySign((long) signum() * Long.signum(factor));
		} else if (isZero() || factor == 0) {
			return ZERO;
		} else {
			long gcd = GCD.of(denominator, factor);
			return new LongRational(numerator * (factor / gcd), denominator / gcd);
		}
	}
	
	/**
	 * Returns the value {@code (this / divisor)}.
	 * 
	 * @param divisor value by which this is to be divided.
	 * @return {@code (this / divisor)}
	 */
	@Override
	public LongRational divide(LongRational divisor){
		if (divisor.isZero()) {
			return getNonFiniteValueBySign(numerator);
		} else if (!isFinite() || divisor.isNaN()) {
			long invertedDivisorSignum = divisor.isFinite() ? divisor.signum() : 0;
			return getNonFiniteValueBySign(Long.signum(numerator) * invertedDivisorSignum);
		} else if (isZero() || !divisor.isFinite()) {
			return ZERO;
		} else {
			long gcd1 = GCD.of(numerator, divisor.numerator);
			long gcd2 = GCD.of(divisor.denominator, denominator);
			return new LongRational(
					numerator / gcd1 * divisor.denominator / gcd2,
					denominator / gcd2 * divisor.numerator / gcd1);
		}
	}
	
	/**
	 * Returns the value {@code (this / divisor)}.
	 * 
	 * @param divisor value by which this is to be divided.
	 * @return {@code (this / divisor)}
	 */
	@Override
	public LongRational divide(long divisor){
		if (isFinite()) {
			long gcd = GCD.of(numerator, divisor);
			return new LongRational(numerator / gcd, denominator * (divisor / gcd));
		} else {
			return getNonFiniteValueBySign((long) Long.signum(numerator) * Long.signum(divisor));
		}
	}
	
	/**
	 * Returns the signum function of this.
	 *
	 * @return -1, 0 or 1 as the value of this is negative, zero/NaN or positive.
	 */
	public int signum(){
		return Long.signum(numerator);
	}
	
	/**
	 * Returns the absolute value of this.
	 * 
	 * @return {@code (|this|)}
	 */
	public LongRational absolute(){
		if (numerator < 0) {
			return negate();
		} else {
			return this;
		}
	}
	
	/**
	 * Rounds this number towards negative infinity.
	 * <p>
	 * Special cases:
	 * <ul>
	 * <li>If this is NaN, the result is 0.
	 * <li>If this negative infinity, the result is {@code Long.MIN_VALUE}.
	 * <li>If this positive infinity, the result is {@code Long.MAX_VALUE}.
	 * </ul>
	 * 
	 * @return the rounded number as a {@link BigInteger}
	 */
	public long floor() {
		return round(RoundingMode.FLOOR);
	}
	
	/**
	 * Rounds this number towards positive infinity.
	 * <p>
	 * Special cases:
	 * <ul>
	 * <li>If this is NaN, the result is 0.
	 * <li>If this negative infinity, the result is {@code Long.MIN_VALUE}.
	 * <li>If this positive infinity, the result is {@code Long.MAX_VALUE}.
	 * </ul>
	 * 
	 * @return the rounded number as a {@link BigInteger}
	 */
	public long ceil() {
		return round(RoundingMode.CEILING);
	}
	
	/**
	 * Rounds this number to the next integer, or away from zero if the two neighbor integers have the same distance.
	 * <p>
	 * Special cases:
	 * <ul>
	 * <li>If this is NaN, the result is 0.
	 * <li>If this negative infinity, the result is {@code Long.MIN_VALUE}.
	 * <li>If this positive infinity, the result is {@code Long.MAX_VALUE}.
	 * </ul>
	 * 
	 * @return the rounded number as a long
	 */
	public long round() {
		return round(RoundingMode.HALF_UP);
	}
	
	/**
	 * Rounds this number according to the given rounding mode.
	 * <p>
	 * Special cases:
	 * <ul>
	 * <li>If this is NaN, the result is 0.
	 * <li>If this negative infinity, the result is {@code Long.MIN_VALUE}.
	 * <li>If this positive infinity, the result is {@code Long.MAX_VALUE}.
	 * </ul>
	 * 
	 * @param roundingMode a {@link RoundingMode}
	 * @return the rounded number
	 * @throws ArithmeticException if {@code roundingMode} is {@link RoundingMode#UNNECESSARY} and this number is not an
	 * integer.
	 */
	public long round(RoundingMode roundingMode) {
		if (equals(POSITIVE_INFINITY)){
			return Long.MAX_VALUE;
		} else if (equals(NEGATIVE_INFINITY)) {
			return Long.MIN_VALUE;
		}else if (isNaN()){
			return 0;
		}else if (isInteger()){
			return numerator;
		}
		long remainder = numerator % denominator;
		long halfIndicator = Long.compare(2 * Math.abs(remainder), denominator);
		long quotient = numerator / denominator;
		
		boolean awayFromZero;
		switch (roundingMode) {
		case UP:
			awayFromZero = true;
			break;
		case DOWN:
			awayFromZero = false;
			break;
		case CEILING:
			awayFromZero = numerator > 0;
			break;
		case FLOOR:
			awayFromZero = numerator < 0;
			break;
		case HALF_UP:
			awayFromZero = halfIndicator >= 0;
			break;
		case HALF_DOWN:
			awayFromZero = halfIndicator > 0;
			break;
		case HALF_EVEN:
			awayFromZero = halfIndicator > 0 || halfIndicator == 0 && quotient % 2 != 0;
			break;
		case UNNECESSARY:
		default:
			throw new ArithmeticException();
		}
		if (awayFromZero) {
			quotient += Long.signum(numerator);
		}
		return quotient;
	}
	
	/**
	 * Returns {@code true} if this is LongRational finite; returns {@code false} otherwise (for NaN and infinity).
	 *
	 * @return {@code true} if the argument is a finite, {@code false} otherwise
	 */
	public boolean isFinite() {
		return denominator != 0;
	}
	
	/**
	 * Returns {@code true} if this is {@link #NAN}, {@code false} otherwise.
	 *
	 * @return {@code true} if this is NaN; {@code false} otherwise.
	 */
	
	public boolean isNaN() {
		return equals(NAN);
	}
	
	/**
	 * Returns {@code true} if this is an integer, {@code false} otherwise.
	 *
	 * @return {@code true} if this is an integer; {@code false} otherwise.
	 */
	public boolean isInteger() {
		return denominator == 1;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}else if (obj instanceof LongRational intRational){
			return numerator == intRational.numerator && denominator == intRational.denominator;
		} else {
			return false;
		}
	}
	
	@Override
	public int hashCode(){
		return Objects.hash(numerator, denominator);
	}
	
	@Override
	public String toString() {
		return denominator == 1 ? numerator + "" : numerator + "/" + denominator;
	}
	
	@Override
	public double doubleValue() {
		return (double) numerator / denominator;
	}
	
	@Override
	public float floatValue() {
		return (float) numerator / denominator;
	}
	
	@Override
	public int intValue(){
		return (int) (numerator / denominator);
	}
	
	@Override
	public long longValue() {
		return intValue();
	}
	
	/**
	 * Converts this {@code LongRational} to a {@link BigRational} with the same value.
	 *
	 * @return a {@link BigRational} with the same value as this {@code LongRational}
	 */
	public BigRational toBigRational(){
		return new BigRational(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator), BigInteger.ONE);
	}
	
	@Override
	public int compareTo(LongRational o){
		if (this.equals(o)) {
			return 0;
		} else if (isFinite() && o.isFinite()) {
			if (signum() != o.signum()){
				return Integer.compare(signum(), o.signum());
			}else{
				return Long.compare(numerator * o.denominator, denominator * o.numerator);
			}
		} else if (isNaN()) {
			return 1;
		} else if (o.isNaN()) {
			return -1;
		} else if (isFinite()) {
			return -o.signum();
		} else {
			return signum();
		}
	}
	
	/**
	 * Translates the decimal String representation of an LongRational into an LongRational. The String representation
	 * consists of either two decimal numbers separated by a slash ("/"), or a single decimal number. Whitespace is not
	 * allowed.
	 *
	 * @param string the decimal String representation of an LongRational
	 * @return an LongRational with the specified value
	 * @throws NumberFormatException if {@code string} is not a valid representation of an LongRational
	 */
	public static LongRational valueOf(String string){
		String[] parts = string.split("/");
		switch (parts.length) {
		case 1:
			return new LongRational(Long.valueOf(parts[0]));
		case 2:
			return new LongRational(Long.valueOf(parts[0]), Long.valueOf(parts[1]));
		default:
			throw new NumberFormatException();
		}
	}
	
	/**
	 * Returns an non-finite value with the same sign as the argument: {@link #NEGATIVE_INFINITY}, {@link #NAN} or
	 * {@link #POSITIVE_INFINITY} for a negative, zero or positive argument.
	 * 
	 * @param signum a number
	 * @return a non-finite value with the argument's sign
	 */
	private static LongRational getNonFiniteValueBySign(long signum){
		if (signum < 0) {
			return NEGATIVE_INFINITY;
		} else if (signum == 0) {
			return NAN;
		} else {
			return POSITIVE_INFINITY;
		}
	}
}
