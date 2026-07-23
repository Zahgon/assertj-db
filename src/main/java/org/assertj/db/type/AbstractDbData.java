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

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.util.NameComparator;
import org.assertj.db.util.RowComparator;

/**
 * This class represents data from the database (either a {@link Table} or a {@link Request}).
 * <p>
 * That could be data from a {@link Table} or from a {@link Request}.<br>
 * So this class contains the list of columns name ({@link #getColumnsNameList()}),
 * the list of primary keys name ({@link #getPksNameList()})
 * and the list of the rows ({@link #getRowsList()}).
 * The first call to one of these methods triggers a loading from the database.
 * </p>
 *
 * @param <D> Class of the subclass (an implementation of {@link AbstractDbData}) : useful for the fluent methods
 *            (setters).
 * @author Régis Pouiller
 * @author Julien Roy
 */
public abstract class AbstractDbData<D extends AbstractDbData<D>> extends AbstractDbElement<D> {

    /**
     * The type of the date on which is the change.
     */
    private final DataType dataType;

    /**
     * List of the column names.
     */
    private List<String> columnsNameList;

    /**
     * List of the primary key names.
     */
    private List<String> pksNameList;

    /**
     * List of the rows.
     */
    private List<Row> rowsList;

    /**
     * List of the columns.
     */
    private List<Column> columnsList;

    /**
     * Constructor with a {@link JdbcUrlConnectionProvider}.
     *
     * @param dataType           The type of the data on which is the change.
     * @param selfType           Class of this element : a subclass of {@code AbstractDbData}.
     * @param connectionProvider The {@link JdbcUrlConnectionProvider} to connect to the database (must be not {@code null}).
     * @throws NullPointerException If {@code connectionProvider} is {@code null}.
     */
    protected AbstractDbData(Class<D> selfType, DataType dataType, ConnectionProvider connectionProvider) {
        super(selfType, connectionProvider);
        this.dataType = dataType;
    }

    /**
     * Only used for tests.
     *
     * @param selfType Class of DbElement.
     * @param dataType Type of DbData.
     */
    protected AbstractDbData(Class<D> selfType, DataType dataType) {
        super(selfType);
        this.dataType = dataType;
    }

    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the SQL request.
     *
     * @return The SQL request.
     * @see Table#getRequest()
     * @see Request#getRequest()
     */
    public abstract String getRequest();

    /**
     * Loads the information of the data from the database.
     * <p>
     * This method gets a {@link Connection} and calls {@link AbstractDbData#loadImpl(Connection)} for specific loading
     * depending of being a {@link Table} or a {@link Request}.
     * </p>
     *
     * @throws NullPointerException If the {@code connectionProvider} fields are {@code null}.
     * @throws AssertJDBException   If triggered, this exception wrap a possible {@link SQLException} during the loading.
     */
    private void load() {
        try (Connection connection = getConnection()) {
            // Call the specific loading depending on Table or Request.
            loadImpl(connection);
            if (pksNameList == null) {
                pksNameList = new ArrayList<>();
            }
        } catch (SQLException e) {
            throw new AssertJDBException(e);
        }
    }

    protected void sortRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of the loading that depends of the kind of data.
     * <p>
     * In fact it is like in the Skeleton Design Pattern : this method is called by the {@link AbstractDbData#load()}
     * method but {@code loadImpl()} is abstract here and it is implemented in the sub-classes depending of the need of
     * the sub-class.
     * </p>
     *
     * @param connection {@link Connection} to the database provided by {@link #load()} method.
     * @throws SQLException SQL Exception.
     * @see Table#loadImpl(Connection)
     * @see Request#loadImpl(Connection)
     */
    protected abstract void loadImpl(Connection connection) throws SQLException;

    protected void collectRowsFromResultSet(ResultSet resultSet) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnsNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setColumnsNameList(List<String> columnsNameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPksNameList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setPksNameList(List<String> pksNameList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void controlIfAllThePksNameExistInTheColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Row> getRowsList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Column> getColumnsList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Column getColumn(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Row getRow(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the values of the column corresponding to the column name.
     * <p>
     * This method calls {@link #getColumnsNameList()} and {@link #getRowsList()}.<br>
     * If it is the first call to {@link #getColumnsNameList()} or {@link #getRowsList()}, the data are loaded from
     * database by calling the {@link #load()} private method.
     * </p>
     *
     * @param index The column index
     * @return The values
     * @throws NullPointerException If the {@code connectionProvider} fields are {@code null}.
     * @throws AssertJDBException   If triggered, this exception wrap a possible {@link SQLException} during the loading.
     */
    private List<Value> getValuesList(int index) {
        List<Value> valuesList = new ArrayList<>();
        for (Row row : getRowsList()) {
            valuesList.add(row.getColumnValue(index));
        }
        return valuesList;
    }

    public Row getRowFromPksValues(Value... pksValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
