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
import org.assertj.db.navigation.element.ValueElement;
import org.assertj.db.navigation.origin.OriginWithColumnsAndRowsFromChange;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Base class for all values from a {@link org.assertj.db.type.Change} assertions.
 *
 * @param <E> The "self" type of this assertion class. Please read &quot;<a href="http://bit.ly/1IZIRcY"
 *            target="_blank">Emulating 'self types' using Java Generics to simplify fluent API implementation</a>&quot;
 *            for more details.
 * @param <O> The type of the assertion class of {@link org.assertj.db.navigation.origin.Origin}.
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 * @author Julien Roy
 */
public abstract class AbstractAssertWithValues<E extends AbstractAssertWithValues<E, O>, O extends OriginWithColumnsAndRowsFromChange<ChangesAssert, ChangeAssert, ChangeColumnAssert, ChangeRowAssert>> extends AbstractAssertWithOriginWithColumnsAndRowsFromChange<E, O> implements ValueElement, AssertOnValueClass<E>, AssertOnValueType<E>, AssertOnValueNullity<E>, AssertOnValueEquality<E>, AssertOnValueInequality<E>, AssertOnValueComparison<E>, AssertOnValueChronology<E>, AssertOnValueCloseness<E>, AssertOnValueCondition<E> {

    /**
     * The actual value on which the assertion is.
     */
    protected final Value value;

    /**
     * Constructor.
     *
     * @param selfType Type of this assertion class : a sub-class of {@code AbstractAssertWithValues}.
     * @param origin   The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param value    The value on which are the assertion methods.
     */
    AbstractAssertWithValues(Class<E> selfType, O origin, Value value) {
        super(selfType, origin);
        this.value = value;
    }

    @Override
    public E isOfClass(Class<?> expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isOfType(ValueType expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isOfAnyTypeIn(ValueType... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isTrue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isFalse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(LocalDate expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(LocalTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isEqualTo(LocalDateTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(Boolean expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(byte[] expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(DateTimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(DateValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(Character expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(UUID expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(TimeValue expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(LocalDate expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(LocalTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotEqualTo(LocalDateTime expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBefore(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isBeforeOrEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfter(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isAfterOrEqualTo(String expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNotZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isGreaterThan(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isLessThan(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isGreaterThanOrEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isLessThanOrEqualTo(Number expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(Number expected, Number tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(TimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateTimeValue expected, DateValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateTimeValue expected, TimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isCloseTo(DateTimeValue expected, DateTimeValue tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E is(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E isNot(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E has(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E doesNotHave(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E satisfies(Condition<?> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
