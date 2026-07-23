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

import static org.assertj.db.util.Descriptions.getColumnValueAtEndPointDescription;
import static org.assertj.db.util.Descriptions.getColumnValueAtStartPointDescription;
import java.util.UUID;
import org.assertj.db.api.assertions.AssertOnColumnClass;
import org.assertj.db.api.assertions.AssertOnColumnName;
import org.assertj.db.api.assertions.AssertOnColumnOfChangeEquality;
import org.assertj.db.api.assertions.AssertOnColumnType;
import org.assertj.db.api.assertions.AssertOnModifiedColumn;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnName;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnOfChangeClass;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnOfChangeEquality;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnOfChangeType;
import org.assertj.db.api.assertions.impl.AssertionsOnModifiedColumn;
import org.assertj.db.navigation.PositionWithPoints;
import org.assertj.db.navigation.element.ColumnElement;
import org.assertj.db.navigation.origin.OriginWithValuesFromColumn;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Assertion methods for a {@code Column} of a {@code Change}.
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 */
public class ChangeColumnAssert extends AbstractAssertWithOriginWithColumnsAndRowsFromChange<ChangeColumnAssert, ChangeAssert> implements ColumnElement, OriginWithValuesFromColumn<ChangesAssert, ChangeAssert, ChangeColumnAssert, ChangeRowAssert, ChangeColumnValueAssert>, AssertOnColumnClass<ChangeColumnAssert>, AssertOnColumnOfChangeEquality<ChangeColumnAssert>, AssertOnModifiedColumn<ChangeColumnAssert>, AssertOnColumnName<ChangeColumnAssert>, AssertOnColumnType<ChangeColumnAssert> {

    /**
     * The name of the column.
     */
    protected final String columnName;

    /**
     * The actual value at start point.
     */
    protected final Value valueAtStartPoint;

    /**
     * The actual value at end point.
     */
    protected final Value valueAtEndPoint;

    /**
     * Position of navigation to row.
     */
    private final PositionWithPoints<ChangeColumnAssert, ChangeColumnValueAssert, Value> valuePosition;

    /**
     * Constructor.
     *
     * @param columnName        The column name.
     * @param origin            The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param valueAtStartPoint The value at start point.
     * @param valueAtEndPoint   The value at end point.
     */
    public ChangeColumnAssert(ChangeAssert origin, String columnName, Value valueAtStartPoint, Value valueAtEndPoint) {
        super(ChangeColumnAssert.class, origin);
        this.columnName = columnName;
        this.valueAtStartPoint = valueAtStartPoint;
        this.valueAtEndPoint = valueAtEndPoint;
        valuePosition = new PositionWithPoints<ChangeColumnAssert, ChangeColumnValueAssert, Value>(this, ChangeColumnValueAssert.class, Value.class, valueAtStartPoint, valueAtEndPoint) {

            @Override
            protected String getDescriptionAtStartPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected String getDescriptionAtEndPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @Override
    public ChangeColumnValueAssert valueAtStartPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnValueAssert valueAtEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isNotModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Object expectedAtStartPoint, Object expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Boolean expectedAtStartPoint, Boolean expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Number expectedAtStartPoint, Number expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(byte[] expectedAtStartPoint, byte[] expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(String expectedAtStartPoint, String expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(Character expectedAtStartPoint, Character expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(UUID expectedAtStartPoint, UUID expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(DateValue expectedAtStartPoint, DateValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(TimeValue expectedAtStartPoint, TimeValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasValues(DateTimeValue expectedAtStartPoint, DateTimeValue expectedAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert hasColumnName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isOfClass(Class<?> expected, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isOfType(ValueType expected, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isOfAnyTypeIn(ValueType... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isNumber(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isBoolean(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isDate(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isTime(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isDateTime(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isBytes(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isText(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnAssert isUUID(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangeAssert returnToChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
