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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
import org.assertj.core.api.Condition;
import org.assertj.db.api.assertions.AssertOnValueChronology;
import org.assertj.db.api.assertions.AssertOnValueClass;
import org.assertj.db.api.assertions.AssertOnValueCloseness;
import org.assertj.db.api.assertions.AssertOnValueComparison;
import org.assertj.db.api.assertions.AssertOnValueCondition;
import org.assertj.db.api.assertions.AssertOnValueEquality;
import org.assertj.db.api.assertions.AssertOnValueInequality;
import org.assertj.db.api.assertions.AssertOnValueNullity;
import org.assertj.db.api.assertions.AssertOnValueType;
import org.assertj.db.api.assertions.impl.AssertionsOnValueChronology;
import org.assertj.db.api.assertions.impl.AssertionsOnValueClass;
import org.assertj.db.api.assertions.impl.AssertionsOnValueCloseness;
import org.assertj.db.api.assertions.impl.AssertionsOnValueComparison;
import org.assertj.db.api.assertions.impl.AssertionsOnValueCondition;
import org.assertj.db.api.assertions.impl.AssertionsOnValueEquality;
import org.assertj.db.api.assertions.impl.AssertionsOnValueInequality;
import org.assertj.db.api.assertions.impl.AssertionsOnValueNullity;
import org.assertj.db.api.assertions.impl.AssertionsOnValueType;
import org.assertj.db.navigation.ToValue;
import org.assertj.db.navigation.element.ValueElement;
import org.assertj.db.type.AbstractDbData;
import org.assertj.db.type.Column;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.Row;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Base class for all values assertions.
 *
 * @param <D>  The class of the actual value (an sub-class of {@link AbstractDbData}).
 * @param <A>  The class of the original assertion (an sub-class of {@link AbstractDbAssert}).
 * @param <S>  The class of which contains assertion methods about {@link Column} or {@link Row} (an sub-class of
 *             {@link AbstractSubAssert}).
 * @param <V>  The class of this assertion (an sub-class of {@link AbstractValueAssert}).
 * @param <C>  The class of this assertion (an sub-class of {@link AbstractColumnAssert}).
 * @param <CV> The class of this assertion on the value (an sub-class of {@link AbstractColumnValueAssert}).
 * @param <R>  The class of the equivalent row assertion (an sub-class of {@link AbstractRowAssert}).
 * @param <RV> The class of the equivalent row assertion on the value (an sub-class of {@link AbstractRowValueAssert}).
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 * @author Julien Roy
 */
public abstract class AbstractValueAssert<D extends AbstractDbData<D>, A extends AbstractDbAssert<D, A, C, CV, R, RV>, S extends AbstractSubAssert<D, A, S, V, C, CV, R, RV>, V extends AbstractValueAssert<D, A, S, V, C, CV, R, RV>, C extends AbstractColumnAssert<D, A, C, CV, R, RV>, CV extends AbstractColumnValueAssert<D, A, C, CV, R, RV>, R extends AbstractRowAssert<D, A, C, CV, R, RV>, RV extends AbstractRowValueAssert<D, A, C, CV, R, RV>> extends AbstractAssertWithOriginWithColumnsAndRows<V, S, D, A, C, CV, R, RV> implements ValueElement, ToValue<V>, AssertOnValueClass<V>, AssertOnValueType<V>, AssertOnValueNullity<V>, AssertOnValueEquality<V>, AssertOnValueInequality<V>, AssertOnValueChronology<V>, AssertOnValueComparison<V>, AssertOnValueCloseness<V>, AssertOnValueCondition<V> {

    /**
     * The actual value on which this assertion is.
     */
    protected final Value value;

    /**
     * Constructor.
     *
     * @param selfType Type of this assertion class : a sub-class of {@code AbstractValueAssert}.
     * @param origin   The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param value    The value on which are the assertion methods.
     */
    AbstractValueAssert(Class<V> selfType, S origin, Value value) {
        super(selfType, origin);
        this.value = value;
    }

    @Override
    public V value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V value(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isOfClass(Class<?> expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isOfType(ValueType expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isOfAnyTypeIn(ValueType... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isTrue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isFalse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(LocalDate expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(LocalTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isEqualTo(LocalDateTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(LocalDate expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(LocalTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotEqualTo(LocalDateTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBefore(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isBeforeOrEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfter(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isAfterOrEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNotZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isGreaterThan(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isLessThan(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isGreaterThanOrEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isLessThanOrEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(Number expected, Number tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(TimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateTimeValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateTimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isCloseTo(DateTimeValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V is(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V isNot(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V has(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V doesNotHave(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V satisfies(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
