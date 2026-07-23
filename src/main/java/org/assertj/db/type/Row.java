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

import java.util.ArrayList;
import java.util.List;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.type.lettercase.WithColumnLetterCase;
import org.assertj.db.type.lettercase.WithPrimaryKeyLetterCase;
import org.assertj.db.util.NameComparator;
import org.assertj.db.util.Values;

/**
 * Row in a {@link AbstractDbData}.
 * <p>
 * A row can have many columns with a value in front of this column.
 * </p>
 * <p>
 * Note : you never instantiate directly this class. You will get an object of this class from a {@link Table} or a
 * {@link Request} by using {@link AbstractDbData#getRow(int)} or with the list by using
 * {@link AbstractDbData#getRowsList()}.
 * </p>
 *
 * @author Régis Pouiller
 */
public class Row implements DbElement, WithColumnLetterCase, WithPrimaryKeyLetterCase {

    /**
     * The list of columns name.
     */
    private final List<String> columnsNameList;

    /**
     * The list of value.
     */
    private final List<Value> valuesList;

    /**
     * Letter case of the columns.
     *
     * @since 1.1.0
     */
    private final LetterCase columnLetterCase;

    /**
     * Letter case of the primary keys.
     *
     * @since 1.1.0
     */
    private final LetterCase primaryKeyLetterCase;

    /**
     * List of the primary key names.
     */
    private List<String> pksNameList;

    /**
     * Constructor of the row with visibility in the package.
     *
     * @param pksNameList          The list of the primary keys name.
     * @param columnsNameList      The list of the columns name.
     * @param valuesList           The values in the row.
     * @param columnLetterCase     The letter case of the columns.
     * @param primaryKeyLetterCase The letter case of the primary keys.
     */
    Row(List<String> pksNameList, List<String> columnsNameList, List<Value> valuesList, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
        this.pksNameList = pksNameList;
        this.columnsNameList = columnsNameList;
        this.valuesList = valuesList;
        this.columnLetterCase = columnLetterCase;
        this.primaryKeyLetterCase = primaryKeyLetterCase;
    }

    @Override
    public LetterCase getColumnLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LetterCase getPrimaryKeyLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPksNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setPksNameList(List<String> pksNameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Value> getPksValueList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnsNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Value> getValuesList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Value[] getPksValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPksValuesEqualTo(Value[] pksValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValues(Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Value getColumnValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Value getColumnValue(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
