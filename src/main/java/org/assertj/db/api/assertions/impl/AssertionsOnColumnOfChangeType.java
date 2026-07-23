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

import static org.assertj.db.error.ShouldBeValueTypeOfAnyWithEndPoint.shouldBeValueTypeOfAnyWithEndPoint;
import static org.assertj.db.error.ShouldBeValueTypeOfAnyWithStartPoint.shouldBeValueTypeOfAnyWithStartPoint;
import static org.assertj.db.error.ShouldBeValueTypeWithEndPoint.shouldBeValueTypeWithEndPoint;
import static org.assertj.db.error.ShouldBeValueTypeWithStartPoint.shouldBeValueTypeWithStartPoint;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.core.internal.Failures;
import org.assertj.db.api.AbstractAssert;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Implements the assertion methods on the type of a column of a change.
 * <p>The different type of values are enumerated in {@link org.assertj.db.type.ValueType}.</p>
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 * @see org.assertj.db.api.assertions.AssertOnColumnType
 */
public class AssertionsOnColumnOfChangeType {

    /**
     * To notice failures in the assertion.
     */
    private static final Failures failures = Failures.instance();

    /**
     * Private constructor.
     */
    private AssertionsOnColumnOfChangeType() {
        // Empty
    }

    public static <A extends AbstractAssert<?>> A isOfType(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, ValueType expected, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isOfAnyTypeIn(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, ValueType... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isNumber(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isBoolean(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isDate(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isTime(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isDateTime(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isBytes(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isText(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A isUUID(A assertion, WritableAssertionInfo info, Value valueAtStartPoint, Value valueAtEndPoint, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
