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

import static org.assertj.db.error.ShouldContainsValue.shouldContainsValue;
import java.util.ArrayList;
import java.util.List;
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
 * Implements the assertion methods on the content of a column.
 *
 * @author Régis Pouiller
 * @see org.assertj.db.api.assertions.AssertOnColumnContent
 * @since 1.1.0
 */
public class AssertionsOnColumnContent {

    /**
     * To notice failures in the assertion.
     */
    private static final Failures failures = Failures.instance();

    /**
     * Private constructor.
     */
    private AssertionsOnColumnContent() {
        // Empty
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, Object... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, Boolean... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, Number... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, byte[]... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, String... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, Character... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, UUID... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, DateValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, TimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A containsValues(A assertion, WritableAssertionInfo info, List<Value> valuesList, DateTimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
