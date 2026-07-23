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

import static org.assertj.db.util.Descriptions.getColumnValueDescription;
import java.util.List;
import java.util.UUID;
import org.assertj.db.api.assertions.AssertOnColumnClass;
import org.assertj.db.api.assertions.AssertOnColumnContent;
import org.assertj.db.api.assertions.AssertOnColumnEquality;
import org.assertj.db.api.assertions.AssertOnColumnName;
import org.assertj.db.api.assertions.AssertOnColumnNullity;
import org.assertj.db.api.assertions.AssertOnColumnType;
import org.assertj.db.api.assertions.AssertOnNumberOfRows;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnClass;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnContent;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnEquality;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnName;
import org.assertj.db.api.assertions.impl.AssertionsOnColumnType;
import org.assertj.db.api.assertions.impl.AssertionsOnNumberOfRows;
import org.assertj.db.api.assertions.impl.AssertionsOnValuesNullity;
import org.assertj.db.navigation.Position;
import org.assertj.db.navigation.element.ColumnElement;
import org.assertj.db.type.AbstractDbData;
import org.assertj.db.type.Column;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Base class for all {@link Column}s assertions.
 *
 * @param <D>  The class of the actual value (an sub-class of {@link AbstractDbData}).
 * @param <A>  The class of the original assertion (an sub-class of {@link AbstractDbAssert}).
 * @param <C>  The class of this assertion (an sub-class of {@link AbstractColumnAssert}).
 * @param <CV> The class of this assertion on the value (an sub-class of {@link AbstractColumnValueAssert}).
 * @param <R>  The class of the equivalent row assertion (an sub-class of {@link AbstractRowAssert}).
 * @param <RV> The class of the equivalent row assertion on the value (an sub-class of {@link AbstractRowValueAssert}).
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 */
public abstract class AbstractColumnAssert<D extends AbstractDbData<D>, A extends AbstractDbAssert<D, A, C, CV, R, RV>, C extends AbstractColumnAssert<D, A, C, CV, R, RV>, CV extends AbstractColumnValueAssert<D, A, C, CV, R, RV>, R extends AbstractRowAssert<D, A, C, CV, R, RV>, RV extends AbstractRowValueAssert<D, A, C, CV, R, RV>> extends AbstractSubAssert<D, A, C, CV, C, CV, R, RV> implements ColumnElement, AssertOnColumnClass<C>, AssertOnColumnEquality<C>, AssertOnColumnContent<C>, AssertOnNumberOfRows<C>, AssertOnColumnName<C>, AssertOnColumnType<C>, AssertOnColumnNullity<C> {

    /**
     * Position of navigation to value.
     */
    protected final Position<C, CV, Value> valuePosition;

    /**
     * Column on which do the assertion.
     */
    protected final Column column;

    /**
     * Constructor.
     *
     * @param originalDbAssert The original assert. That could be a {@link RequestAssert} or a {@link TableAssert}.
     * @param selfType         Type of this assertion class : a sub-class of {@code AbstractColumnAssert}.
     * @param valueType        Class of the assert on the value : a sub-class of {@code AbstractColumnValueAssert}.
     * @param column           The column.
     */
    AbstractColumnAssert(A originalDbAssert, Class<C> selfType, Class<CV> valueType, Column column) {
        super(originalDbAssert, selfType);
        this.column = column;
        valuePosition = new Position<C, CV, Value>(selfType.cast(this), valueType) {

            @Override
            protected String getDescription(int index) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @Override
    protected String getValueDescription(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Position<C, CV, Value> getValuePosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<Value> getValuesList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasNumberOfRows(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasNumberOfRowsGreaterThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasNumberOfRowsLessThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasNumberOfRowsGreaterThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasNumberOfRowsLessThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isOfClass(Class<?> expected, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isOfType(ValueType expected, boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isOfAnyTypeIn(ValueType... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isNumber(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isBoolean(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isDate(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isTime(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isDateTime(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isBytes(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isText(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C isUUID(boolean lenient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasOnlyNullValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasOnlyNotNullValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(Object... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(Boolean... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(Number... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(byte[]... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(String... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(Character... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(UUID... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(DateValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(TimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasValues(DateTimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(Object... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(Boolean... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(Number... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(byte[]... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(String... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(Character... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(UUID... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(DateValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(TimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C containsValues(DateTimeValue... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C hasColumnName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
