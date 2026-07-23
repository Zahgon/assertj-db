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
package org.assertj.db.api.assertions.impl;

import static org.assertj.db.error.ShouldBeEqual.shouldBeEqual;
import static org.assertj.db.util.Values.areEqual;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.UUID;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.core.internal.Failures;
import org.assertj.db.api.AbstractAssert;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;
import org.assertj.db.util.Values;

/**
 * Implements the assertion methods on the equality of a value.
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 * @see org.assertj.db.api.assertions.AssertOnValueEquality
 */
public class AssertionsOnValueEquality {

    /**
     * To notice failures in the assertion.
     */
    private static final Failures failures = Failures.instance();

    /**
     * Private constructor.
     */
    private AssertionsOnValueEquality() {
        // Empty
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isTrue(A assertion, WritableAssertionInfo info, Value value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isFalse(A assertion, WritableAssertionInfo info, Value value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isEqualTo(A assertion, WritableAssertionInfo info, Value value, DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isZero(A assertion, WritableAssertionInfo info, Value value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
