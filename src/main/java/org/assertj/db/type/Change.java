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

import java.util.List;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.type.lettercase.WithColumnLetterCase;
import org.assertj.db.type.lettercase.WithPrimaryKeyLetterCase;
import org.assertj.db.type.lettercase.WithTableLetterCase;

/**
 * Change in the database.
 * <p>
 * Note : you never instantiate directly this class. You will get an object of this class from a {@link Changes}
 * with the list by using {@link org.assertj.db.type.Changes#getChangesList()},
 * {@link org.assertj.db.type.Changes#getChangesOfTable(String)}
 * or {@link org.assertj.db.type.Changes#getChangesOfType(ChangeType)}.
 * </p>
 *
 * @author Régis Pouiller.
 */
public class Change implements DbElement, WithTableLetterCase, WithColumnLetterCase, WithPrimaryKeyLetterCase {

    /**
     * The type of the date on which is the change.
     */
    private final DataType dataType;

    /**
     * The name of the data on which is the change.
     */
    private final String dataName;

    /**
     * List of the primary key names.
     */
    private final List<String> pksNameList;

    /**
     * The list of the column names.
     */
    private final List<String> columnsNameList;

    /**
     * The type of the change.
     */
    private final ChangeType changeType;

    /**
     * The row at start point.
     */
    private final Row rowAtStartPoint;

    /**
     * The row at end point.
     */
    private final Row rowAtEndPoint;

    /**
     * Letter case of the tables.
     *
     * @since 1.1.0
     */
    private final LetterCase tableLetterCase;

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
     * Constructor.
     *
     * @param dataType             The type of the data on which is the change.
     * @param dataName             The name of the data on which is the change.
     * @param changeType           The type of the change.
     * @param rowAtStartPoint      The row at start point.
     * @param rowAtEndPoint        The row at end point.
     * @param tableLetterCase      Letter case of the tables.
     * @param columnLetterCase     Letter case of the columns.
     * @param primaryKeyLetterCase Letter case of the primary keys.
     * @throws NullPointerException If the type of the data is {@code null} or if the name of the data is {@code null}.
     */
    private Change(DataType dataType, String dataName, ChangeType changeType, Row rowAtStartPoint, Row rowAtEndPoint, LetterCase tableLetterCase, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
        if (dataType == null) {
            throw new NullPointerException("The type of the data must be not null");
        }
        if (dataName == null) {
            throw new NullPointerException("The name of the data must be not null");
        }
        this.dataType = dataType;
        this.dataName = dataName;
        if (rowAtStartPoint != null) {
            this.pksNameList = rowAtStartPoint.getPksNameList();
            this.columnsNameList = rowAtStartPoint.getColumnsNameList();
        } else {
            this.pksNameList = rowAtEndPoint.getPksNameList();
            this.columnsNameList = rowAtEndPoint.getColumnsNameList();
        }
        this.changeType = changeType;
        this.rowAtStartPoint = rowAtStartPoint;
        this.rowAtEndPoint = rowAtEndPoint;
        this.tableLetterCase = tableLetterCase;
        this.columnLetterCase = columnLetterCase;
        this.primaryKeyLetterCase = primaryKeyLetterCase;
    }

    static Change createCreationChange(DataType dataType, String dataName, Row rowAtEndPoint, LetterCase tableLetterCase, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Change createModificationChange(DataType dataType, String dataName, Row rowAtStartPoint, Row rowAtEndPoint, LetterCase tableLetterCase, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Change createDeletionChange(DataType dataType, String dataName, Row rowAtStartPoint, LetterCase tableLetterCase, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LetterCase getColumnLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LetterCase getPrimaryKeyLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LetterCase getTableLetterCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDataName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPksNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Value> getPksValueList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnsNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangeType getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Row getRowAtStartPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Row getRowAtEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
