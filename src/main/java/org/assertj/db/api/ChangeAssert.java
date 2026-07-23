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

import static org.assertj.db.util.Descriptions.getColumnDescription;
import static org.assertj.db.util.Descriptions.getRowAtEndPointDescription;
import static org.assertj.db.util.Descriptions.getRowAtStartPointDescription;
import org.assertj.db.api.assertions.AssertOnChangeType;
import org.assertj.db.api.assertions.AssertOnDataType;
import org.assertj.db.api.assertions.AssertOnModifiedColumns;
import org.assertj.db.api.assertions.AssertOnNumberOfColumns;
import org.assertj.db.api.assertions.AssertOnPrimaryKey;
import org.assertj.db.api.assertions.impl.AssertionsOnChangeType;
import org.assertj.db.api.assertions.impl.AssertionsOnDataType;
import org.assertj.db.api.assertions.impl.AssertionsOnModifiedColumns;
import org.assertj.db.api.assertions.impl.AssertionsOnNumberOfColumns;
import org.assertj.db.api.assertions.impl.AssertionsOnPrimaryKey;
import org.assertj.db.navigation.PositionWithColumnsChange;
import org.assertj.db.navigation.PositionWithPoints;
import org.assertj.db.navigation.element.ChangeElement;
import org.assertj.db.navigation.origin.OriginWithColumnsAndRowsFromChange;
import org.assertj.db.type.Change;
import org.assertj.db.type.ChangeType;
import org.assertj.db.type.DataType;
import org.assertj.db.type.Row;
import org.assertj.db.util.Changes;

/**
 * Assertion methods for a {@link Change}.
 *
 * @author Régis Pouiller
 */
public class ChangeAssert extends AbstractAssertWithOriginWithChanges<ChangeAssert, ChangesAssert> implements ChangeElement, OriginWithColumnsAndRowsFromChange<ChangesAssert, ChangeAssert, ChangeColumnAssert, ChangeRowAssert>, AssertOnDataType<ChangeAssert>, AssertOnPrimaryKey<ChangeAssert>, AssertOnChangeType<ChangeAssert>, AssertOnModifiedColumns<ChangeAssert>, AssertOnNumberOfColumns<ChangeAssert> {

    /**
     * The actual change on which the assertion is.
     */
    protected final Change change;

    /**
     * Position of navigation to row.
     */
    private final PositionWithPoints<ChangeAssert, ChangeRowAssert, Row> rowPosition;

    /**
     * Position of navigation to column.
     */
    private final PositionWithColumnsChange<ChangeAssert, ChangeColumnAssert> columnPosition;

    /**
     * Constructor.
     *
     * @param origin The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param change The {@link Change} on which are the assertions.
     */
    public ChangeAssert(ChangesAssert origin, Change change) {
        super(ChangeAssert.class, origin);
        this.change = change;
        rowPosition = new PositionWithPoints<ChangeAssert, ChangeRowAssert, Row>(this, ChangeRowAssert.class, Row.class, change.getRowAtStartPoint(), change.getRowAtEndPoint()) {

            @Override
            protected String getDescriptionAtStartPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected String getDescriptionAtEndPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        columnPosition = new PositionWithColumnsChange<ChangeAssert, ChangeColumnAssert>(this, ChangeColumnAssert.class) {

            @Override
            protected String getDescription(int index, String columnName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @Override
    public ChangeRowAssert rowAtStartPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowAssert rowAtEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert column() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert column(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert column(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert columnAmongTheModifiedOnes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert columnAmongTheModifiedOnes(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert columnAmongTheModifiedOnes(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isOnDataType(DataType expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isOnTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isOnRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isOnTable(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasPksNames(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasPksValues(Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isOfType(ChangeType expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isModification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert isDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfModifiedColumns(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfModifiedColumnsGreaterThan(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfModifiedColumnsLessThan(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfModifiedColumnsGreaterThanOrEqualTo(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfModifiedColumnsLessThanOrEqualTo(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasModifiedColumns(Integer... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasModifiedColumns(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfColumns(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfColumnsGreaterThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfColumnsLessThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfColumnsGreaterThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert hasNumberOfColumnsLessThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangesAssert returnToChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
