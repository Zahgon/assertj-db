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

import static org.assertj.db.error.ShouldBeEqualWithEndPoint.shouldBeEqualWithEndPoint;
import static org.assertj.db.error.ShouldBeEqualWithStartPoint.shouldBeEqualWithStartPoint;
import static org.assertj.db.util.Values.areEqual;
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
 * Implements the assertion methods on the equality of a column of a change.
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 * @see org.assertj.db.api.assertions.AssertOnColumnOfChangeEquality
 */
public class AssertionsOnColumnOfChangeEquality {

    /**
     * To notice failures in the assertion.
     */
    private static final Failures failures = Failures.instance();

    /**
     * Private constructor.
     */
    private AssertionsOnColumnOfChangeEquality() {
        // Empty
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Object expectedAtStartPoint, Object expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Boolean expectedAtStartPoint, Boolean expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Number expectedAtStartPoint, Number expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, byte[] expectedAtStartPoint, byte[] expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, String expectedAtStartPoint, String expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, Character expectedAtStartPoint, Character expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, DateValue expectedAtStartPoint, DateValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, TimeValue expectedAtStartPoint, TimeValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, DateTimeValue expectedAtStartPoint, DateTimeValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasValues(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, UUID expectedAtStartPoint, UUID expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
