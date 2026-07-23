/*
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 *
 * Copyright 2015-2025 the original author or authors.
 */
package org.assertj.db.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Array;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.UUID;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Utility methods related to values.
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 */
public class Values {

    /**
     * Private constructor.
     */
    private Values() {
        // Empty
    }

    public static boolean areEqual(Value value, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns if the date is equal to the {@code String} representation in parameter.
     *
     * @param date     The date.
     * @param expected The {@code String} representation to compare.
     * @return {@code true} if the date is equal to the {@code String} representation parameter, {@code false} otherwise.
     * @throws AssertJDBException If it is not possible to compare {@code date} to {@code expected}.
     */
    private static boolean areEqual(Date date, String expected) {
        try {
            DateTimeValue dateTimeValue = DateTimeValue.of(DateValue.from(date));
            DateTimeValue expectedDateTimeValue = DateTimeValue.parse(expected);
            if (dateTimeValue.equals(expectedDateTimeValue)) {
                return true;
            }
        } catch (ParseException e) {
            throw new AssertJDBException("Expected <%s> is not correct to compare to <%s>", expected, date);
        }
        return false;
    }

    /**
     * Returns if the time is equal to the {@code String} representation in parameter.
     *
     * @param time     The time.
     * @param expected The {@code String} representation to compare.
     * @return {@code true} if the time is equal to the {@code String} representation parameter, {@code false} otherwise.
     * @throws AssertJDBException If it is not possible to compare {@code time} to {@code expected}.
     */
    private static boolean areEqual(Time time, String expected) {
        try {
            TimeValue timeValue = TimeValue.from(time);
            TimeValue expectedTimeValue = TimeValue.parse(expected);
            if (timeValue.equals(expectedTimeValue)) {
                return true;
            }
        } catch (ParseException e) {
            throw new AssertJDBException("Expected <%s> is not correct to compare to <%s>", expected, time);
        }
        return false;
    }

    /**
     * Returns if the timestamp is equal to the {@code String} representation in parameter.
     *
     * @param timestamp The timestamp.
     * @param expected  The {@code String} representation to compare.
     * @return {@code true} if the timestamp is equal to the {@code String} representation parameter, {@code false}
     * otherwise.
     * @throws AssertJDBException If it is not possible to compare {@code timestamp} to {@code expected}.
     */
    private static boolean areEqual(Timestamp timestamp, String expected) {
        try {
            DateTimeValue dateTimeValue = DateTimeValue.from(timestamp);
            DateTimeValue expectedDateTimeValue = DateTimeValue.parse(expected);
            if (dateTimeValue.equals(expectedDateTimeValue)) {
                return true;
            }
        } catch (ParseException e) {
            throw new AssertJDBException("Expected <%s> is not correct to compare to <%s>", expected, timestamp);
        }
        return false;
    }

    /**
     * Returns if the number is equal to the {@code String} representation in parameter.
     *
     * @param number   The number.
     * @param expected The {@code String} representation to compare.
     * @return {@code true} if the number is equal to the {@code String} representation parameter, {@code false}
     * otherwise.
     * @throws NullPointerException if {@code expected} is {@code null}.
     * @throws AssertJDBException   If it is not possible to compare {@code number} to {@code expected}.
     */
    private static boolean areEqual(Number number, String expected) {
        try {
            if (number instanceof Float) {
                if (number.floatValue() == Float.parseFloat(expected)) {
                    return true;
                }
            } else if (number instanceof Double) {
                if (number.doubleValue() == Double.parseDouble(expected)) {
                    return true;
                }
            } else if (number instanceof BigInteger) {
                BigInteger bi = new BigInteger("" + expected);
                if (((BigInteger) number).compareTo(bi) == 0) {
                    return true;
                }
            } else if (number instanceof BigDecimal) {
                BigDecimal bd = new BigDecimal("" + expected);
                if (((BigDecimal) number).compareTo(bd) == 0) {
                    return true;
                }
            } else {
                Long actual = null;
                if (number instanceof Byte || number instanceof Short || number instanceof Integer) {
                    actual = number.longValue();
                } else if (number instanceof Long) {
                    actual = (Long) number;
                }
                if (actual != null && actual == Long.parseLong(expected)) {
                    return true;
                }
            }
        } catch (NumberFormatException e) {
            throw new AssertJDBException("Expected <%s> is not correct to compare to <%s>", expected, number);
        }
        return false;
    }

    public static boolean areEqual(Value value, String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(UUID value, String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areEqual(Value value, DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(Value value, Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object[] getRepresentationsFromValuesInFrontOfExpected(Value[] values, Object[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getRepresentationFromValueInFrontOfExpected(Value value, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getRepresentationFromValueInFrontOfClass(Value value, Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns if object is close to the {@code BigInteger} in parameter with the tolerance in parameter.
     *
     * @param object    The object.
     * @param expected  The {@code BigInteger} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code BigInteger} parameter, {@code false} otherwise.
     */
    private static boolean isObjectCloseToBigInteger(Object object, BigInteger expected, Number tolerance) {
        BigInteger bi;
        if (object instanceof BigInteger) {
            bi = (BigInteger) object;
        } else {
            try {
                bi = new BigInteger("" + object);
            } catch (NumberFormatException e) {
                throw new AssertJDBException("Expected <%s> can not be compared to a BigInteger (<%s>)", expected, object);
            }
        }
        BigInteger bigTolerance = new BigInteger("" + tolerance);
        BigInteger bigMin = expected.subtract(bigTolerance);
        BigInteger bigMax = expected.add(bigTolerance);
        return bi.compareTo(bigMin) >= 0 && bi.compareTo(bigMax) <= 0;
    }

    /**
     * Returns if object is close to the {@code BigDecimal} in parameter with the tolerance in parameter.
     *
     * @param object    The object.
     * @param expected  The {@code BigDecimal} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code BigDecimal} parameter, {@code false} otherwise.
     */
    private static boolean isObjectCloseToBigDecimal(Object object, BigDecimal expected, Number tolerance) {
        BigDecimal bd;
        if (object instanceof BigDecimal) {
            bd = (BigDecimal) object;
        } else {
            try {
                bd = new BigDecimal("" + object);
            } catch (NumberFormatException e) {
                throw new AssertJDBException("Expected <%s> can not be compared to a BigDecimal (<%s>)", expected, object);
            }
        }
        BigDecimal bigTolerance = new BigDecimal("" + tolerance);
        BigDecimal bigMin = expected.subtract(bigTolerance);
        BigDecimal bigMax = expected.add(bigTolerance);
        return bd.compareTo(bigMin) >= 0 && bd.compareTo(bigMax) <= 0;
    }

    /**
     * Returns if nb is close to the {@code Number} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code Float}.
     * @param expected  The {@code Number} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Number} parameter, {@code false} otherwise.
     */
    private static boolean isFloatCloseToNumber(Float nb, Number expected, Number tolerance) {
        float fMin = expected.floatValue() - tolerance.floatValue();
        float fMax = expected.floatValue() + tolerance.floatValue();
        return nb >= fMin && nb <= fMax;
    }

    /**
     * Returns if nb is close to the {@code Number} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code Double}.
     * @param expected  The {@code Number} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Number} parameter, {@code false} otherwise.
     */
    private static boolean isDoubleCloseToNumber(Double nb, Number expected, Number tolerance) {
        double dMin = expected.doubleValue() - tolerance.doubleValue();
        double dMax = expected.doubleValue() + tolerance.doubleValue();
        return nb >= dMin && nb <= dMax;
    }

    /**
     * Returns if nb is close to the {@code Number} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code BigInteger}.
     * @param expected  The {@code Number} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Number} parameter, {@code false} otherwise.
     */
    private static boolean isBigIntegerCloseToNumber(BigInteger nb, Number expected, Number tolerance) {
        BigInteger bigExpected = new BigInteger("" + expected);
        BigInteger bigTolerance = new BigInteger("" + tolerance);
        BigInteger bigMin = bigExpected.subtract(bigTolerance);
        BigInteger bigMax = bigExpected.add(bigTolerance);
        return nb.compareTo(bigMin) >= 0 && nb.compareTo(bigMax) <= 0;
    }

    /**
     * Returns if nb is close to the {@code Number} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code BigDecimal}.
     * @param expected  The {@code Number} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Number} parameter, {@code false} otherwise.
     */
    private static boolean isBigDecimalCloseToNumber(BigDecimal nb, Number expected, Number tolerance) {
        BigDecimal bigExpected = new BigDecimal("" + expected);
        BigDecimal bigTolerance = new BigDecimal("" + tolerance);
        BigDecimal bigMin = bigExpected.subtract(bigTolerance);
        BigDecimal bigMax = bigExpected.add(bigTolerance);
        return nb.compareTo(bigMin) >= 0 && nb.compareTo(bigMax) <= 0;
    }

    /**
     * Returns the Long corresponding to object.
     *
     * @param object The object.
     * @return The Long
     */
    private static Long getLong(Object object) {
        if (object instanceof Byte) {
            return ((Byte) object).longValue();
        } else if (object instanceof Short) {
            return ((Short) object).longValue();
        } else if (object instanceof Integer) {
            return ((Integer) object).longValue();
        } else if (object instanceof Long) {
            return (Long) object;
        }
        return null;
    }

    /**
     * Returns if nb is close to the {@code Float} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code Long}.
     * @param expected  The {@code Float} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Float} parameter, {@code false} otherwise.
     */
    private static boolean isLongCloseToFloat(Long nb, Float expected, Number tolerance) {
        if (tolerance instanceof Float) {
            return nb >= expected - tolerance.floatValue() && nb <= expected + tolerance.floatValue();
        } else if (tolerance instanceof Double) {
            return nb >= expected - tolerance.doubleValue() && nb <= expected + tolerance.doubleValue();
        } else {
            return nb >= expected - tolerance.longValue() && nb <= expected + tolerance.longValue();
        }
    }

    /**
     * Returns if nb is close to the {@code Double} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code Long}.
     * @param expected  The {@code Double} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Double} parameter, {@code false} otherwise.
     */
    private static boolean isLongCloseToDouble(Long nb, Double expected, Number tolerance) {
        if (tolerance instanceof Float) {
            return nb >= expected - tolerance.floatValue() && nb <= expected + tolerance.floatValue();
        } else if (tolerance instanceof Double) {
            return nb >= expected - tolerance.doubleValue() && nb <= expected + tolerance.doubleValue();
        } else {
            return nb >= expected - tolerance.longValue() && nb <= expected + tolerance.longValue();
        }
    }

    /**
     * Returns if nb is close to the {@code Number} in parameter with the tolerance in parameter.
     *
     * @param nb        The {@code Long}.
     * @param expected  The {@code Number} to compare.
     * @param tolerance The tolerance of the closeness.
     * @return {@code true} if the value is close to the {@code Number} parameter, {@code false} otherwise.
     */
    private static boolean isLongCloseToNumber(Long nb, Number expected, Number tolerance) {
        if (tolerance instanceof Float) {
            return nb >= expected.longValue() - tolerance.floatValue() && nb <= expected.longValue() + tolerance.floatValue();
        } else if (tolerance instanceof Double) {
            return nb >= expected.longValue() - tolerance.doubleValue() && nb <= expected.longValue() + tolerance.doubleValue();
        } else {
            return nb >= expected.longValue() - tolerance.longValue() && nb <= expected.longValue() + tolerance.longValue();
        }
    }

    public static boolean areClose(Value value, Number expected, Number tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, TimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateTimeValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateTimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean areClose(Value value, DateTimeValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns if the value's underlying array equals the expected's underlying array
     * The equality check is done using {{@link Arrays#equals(Object[], Object[])}
     *
     * @param value    The value.
     * @param expected The {@code Array} to compare.
     * @return {@code true} if the value's underlying array equals the {@code Array}'s underlying array, {@code false} otherwise.
     */
    private static boolean areEqual(Value value, Array expected) {
        try {
            Array object = (Array) value.getValue();
            if (expected == null) {
                return object == null;
            }
            return Arrays.equals((Object[]) object.getArray(), (Object[]) expected.getArray());
        } catch (SQLException e) {
            throw new AssertJDBException(e);
        }
    }
}
