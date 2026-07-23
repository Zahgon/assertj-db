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
package org.assertj.db.type;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Array;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.UUID;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.type.lettercase.WithColumnLetterCase;

/**
 * Value in a {@link Row} or a {@link Column}.
 * <p>
 * Note : you never instantiate directly this class. You will get an object of this class from a {@link Row} or a
 * {@link Column}.
 * </p>
 *
 * @author Régis Pouiller
 */
public class Value implements DbElement, WithColumnLetterCase {

    /**
     * The name of the column.
     */
    private final String columnName;

    /**
     * The value.
     */
    private final Object value;

    /**
     * The type of value.
     */
    private final ValueType valueType;

    /**
     * Letter case of the columns.
     *
     * @since 1.1.0
     */
    private final LetterCase columnLetterCase;

    /**
     * Constructor.
     *
     * @param columnName       The name of the column.
     * @param value            The value.
     * @param columnLetterCase The letter case of the columns.
     */
    Value(String columnName, Object value, LetterCase columnLetterCase) {
        this.columnName = columnName;
        this.value = value;
        this.columnLetterCase = columnLetterCase;
        valueType = getType(value);
    }

    public static Value getNullValue(String columnName, LetterCase columnLetterCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ValueType getType(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LetterCase getColumnLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ValueType getValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValueTypeRepresentation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isComparisonPossible(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
