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
package org.assertj.db.api;

import org.assertj.db.api.assertions.AssertOnColumnName;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnName;
import org.assertj.db.navigation.ToValue;
import org.assertj.db.navigation.ToValueFromRow;
import org.assertj.db.type.Value;

/**
 * Assertion methods for a value of a {@code Row} of a {@code Change}.
 *
 * @author Régis Pouiller
 */
public class ChangeRowValueAssert extends AbstractAssertWithValues<ChangeRowValueAssert, ChangeRowAssert> implements ToValue<ChangeRowValueAssert>, ToValueFromRow<ChangeRowValueAssert>, AssertOnColumnName<ChangeRowValueAssert> {

    /**
     * Constructor.
     *
     * @param origin The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param value  The value on which are the assertions.
     */
    public ChangeRowValueAssert(ChangeRowAssert origin, Value value) {
        super(ChangeRowValueAssert.class, origin, value);
    }

    @Override
    public ChangeRowValueAssert value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowValueAssert value(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowValueAssert value(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowValueAssert hasColumnName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangeRowAssert returnToRow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
