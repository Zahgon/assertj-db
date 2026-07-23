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

import static org.assertj.db.error.ShouldHaveChangesSize.shouldHaveChangesSize;
import static org.assertj.db.error.ShouldHaveChangesSizeGreater.shouldHaveChangesSizeGreater;
import static org.assertj.db.error.ShouldHaveChangesSizeGreaterOrEqual.shouldHaveChangesSizeGreaterOrEqual;
import static org.assertj.db.error.ShouldHaveChangesSizeLess.shouldHaveChangesSizeLess;
import static org.assertj.db.error.ShouldHaveChangesSizeLessOrEqual.shouldHaveChangesSizeLessOrEqual;
import java.util.List;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.core.internal.Failures;
import org.assertj.db.api.AbstractAssert;
import org.assertj.db.type.Change;
import org.assertj.db.type.Changes;

/**
 * Implements the assertion method on the number of changes.
 *
 * @author Régis Pouiller
 * @see org.assertj.db.api.assertions.AssertOnNumberOfChanges
 */
public class AssertionsOnNumberOfChanges {

    /**
     * To notice failures in the assertion.
     */
    private static final Failures failures = Failures.instance();

    /**
     * Private constructor.
     */
    private AssertionsOnNumberOfChanges() {
        // Empty
    }

    public static <A extends AbstractAssert<?>> A hasNumberOfChanges(A assertion, WritableAssertionInfo info, Changes changes, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasNumberOfChangesGreaterThan(A assertion, WritableAssertionInfo info, Changes changes, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasNumberOfChangesLessThan(A assertion, WritableAssertionInfo info, Changes changes, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasNumberOfChangesGreaterThanOrEqualTo(A assertion, WritableAssertionInfo info, Changes changes, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends AbstractAssert<?>> A hasNumberOfChangesLessThanOrEqualTo(A assertion, WritableAssertionInfo info, Changes changes, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
