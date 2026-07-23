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

import static org.assertj.db.util.Descriptions.getRowValueDescription;
import java.util.List;
import org.assertj.db.api.assertions.AssertOnNumberOfColumns;
import org.assertj.db.api.assertions.AssertOnRowCondition;
import org.assertj.db.api.assertions.AssertOnRowEquality;
import org.assertj.db.api.assertions.AssertOnRowOfChangeExistence;
import org.assertj.db.api.assertions.impl.AssertionsOnNumberOfColumns;
import org.assertj.db.api.assertions.impl.AssertionsOnRowCondition;
import org.assertj.db.api.assertions.impl.AssertionsOnRowEquality;
import org.assertj.db.api.assertions.impl.AssertionsOnRowOfChangeExistence;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.navigation.PositionWithColumns;
import org.assertj.db.navigation.element.RowElement;
import org.assertj.db.navigation.origin.OriginWithValuesFromRow;
import org.assertj.db.type.Row;
import org.assertj.db.type.Value;

/**
 * Assertion methods for a {@code Row} of a {@code Change}.
 *
 * @author Régis Pouiller
 * @author Julien Roy
 */
public class ChangeRowAssert extends AbstractAssertWithOriginWithColumnsAndRowsFromChange<ChangeRowAssert, ChangeAssert> implements RowElement, OriginWithValuesFromRow<ChangesAssert, ChangeAssert, ChangeColumnAssert, ChangeRowAssert, ChangeRowValueAssert>, AssertOnRowEquality<ChangeRowAssert>, AssertOnNumberOfColumns<ChangeRowAssert>, AssertOnRowOfChangeExistence<ChangeRowAssert>, AssertOnRowCondition<ChangeRowAssert> {

    /**
     * Position of navigation to value.
     */
    private final PositionWithColumns<ChangeRowAssert, ChangeRowValueAssert, Value> valuePosition;

    /**
     * The actual row on which the assertion is.
     */
    private final Row row;

    /**
     * Constructor.
     *
     * @param origin The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param row    The {@link Row} on which are the assertions.
     */
    public ChangeRowAssert(ChangeAssert origin, Row row) {
        super(ChangeRowAssert.class, origin);
        this.row = row;
        valuePosition = new PositionWithColumns<ChangeRowAssert, ChangeRowValueAssert, Value>(this, ChangeRowValueAssert.class) {

            @Override
            protected String getDescription(int index) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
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
    public ChangeRowAssert hasNumberOfColumns(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasNumberOfColumnsGreaterThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasNumberOfColumnsLessThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasNumberOfColumnsGreaterThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasNumberOfColumnsLessThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasValues(Object... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert exists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert doesNotExist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert hasValuesSatisfying(Object... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangeAssert returnToChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
