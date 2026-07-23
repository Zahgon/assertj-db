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
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.assertj.core.api.AssertProvider;
import org.assertj.db.api.Assertions;
import org.assertj.db.api.TableAssert;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.util.NameComparator;

/**
 * A table in the database to read to get the values.
 * <p>
 * The different information of the table are  name of the table and optionally the columns to check and to exclude.
 * A table should be constructed by the fluent builder {@link Table.Builder} from a AssertDbConnection instance.
 * </p>
 * <p>
 * Examples of instantiation :
 * </p>
 * <ul>
 * <li>
 * <p>
 * This {@link Table} point to a table called {@code movie} in a H2 database in memory.
 * </p>
 *
 * <pre>
 * <code class='java'>
 * AssertDbConnection connection = AssertDbConnectionFactory.of(&quot;jdbc:h2:mem:test&quot;, &quot;sa&quot;, &quot;&quot;).create();
 * Table table = connection.table(&quot;movie&quot;).build();
 * </code>
 * </pre>
 *
 * </li>
 * <li>
 * <p>
 * Below the {@link Table} {@code table1} point to a table called {@code song} (but only on the columns called
 * {@code number} and {@code title}).<br>
 * And the {@link Table} {@code table2} point to a table called {@code musician} (but ignore on the column called
 * {@code birthday}).<br>
 * The {@link AssertDbConnection} use a {@code DataSource} instead of a JDBC url like above.
 * </p>
 *
 * <pre>
 * <code class='java'>
 * DataSource dataSource = ...;
 * AssertDbConnection connection = AssertDbConnectionFactory.of(dataSource).create();
 * Table table1 = connection.table(&quot;song&quot;).columnsToCheck(new String[] { &quot;number&quot;, &quot;title&quot; }).build();
 * Table table2 = connection..table(&quot;musician&quot;).columnsToExclude(new String[] { &quot;birthday&quot; }).build();
 * </code>
 * </pre>
 *
 * </li>
 * </ul>
 *
 * @author Régis Pouiller
 * @author Julien Roy
 */
public class Table extends AbstractDbData<Table> implements AssertProvider<TableAssert> {

    /**
     * The name of the table.
     */
    private String name;

    /**
     * The list of columns of the table.
     */
    private List<String> columnsList;

    /**
     * The columns to check.
     */
    private String[] columnsToCheck;

    /**
     * The columns to exclude.
     */
    private String[] columnsToExclude;

    /**
     * The columns to order.
     *
     * @since 1.2.0
     */
    private Order[] columnsToOrder;

    /**
     * Start delimiter for column name and table name.
     *
     * @since 1.2.0
     */
    private Character startDelimiter = null;

    /**
     * End delimiter for column name and table name.
     *
     * @since 1.2.0
     */
    private Character endDelimiter = null;

    /**
     * Constructor with a {@link ConnectionProvider}, the name of the table and the columns to check and to exclude.
     *
     * @param connectionProvider {@link ConnectionProvider} to connect to the database.
     * @param name               Name of the table.
     * @param startDelimiter     Start delimiter for column name and table name.
     * @param endDelimiter       End delimiter for column name and table name.
     * @param columnsToOrder     List of column to use as ORDER BY
     * @param columnsToCheck     Array of the name of the columns to check. If {@code null} that means to check all the
     *                           columns.
     * @param columnsToExclude   Array of the name of the columns to exclude. If {@code null} that means to exclude no
     *                           column.
     * @since 3.0.0
     */
    private Table(ConnectionProvider connectionProvider, String name, Character startDelimiter, Character endDelimiter, Order[] columnsToOrder, String[] columnsToCheck, String[] columnsToExclude) {
        super(Table.class, DataType.TABLE, connectionProvider);
        setName(name);
        setStartDelimiter(startDelimiter);
        setEndDelimiter(endDelimiter);
        setColumnsToOrder(columnsToOrder);
        setColumnsToCheck(columnsToCheck);
        setColumnsToExclude(columnsToExclude);
    }

    /**
     * Only used for tests.
     */
    private Table() {
        super(Table.class, DataType.TABLE);
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name of the table.
     *
     * @param name The name of the table.
     * @return The actual instance.
     * @see #getName()
     */
    private Table setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name can not be null");
        }
        this.name = name;
        setNameFromDb();
        return this;
    }

    /**
     * Set the name from the corresponding name in the database.
     */
    private void setNameFromDb() {
        if (name != null && this.getConnectionProvider() != null) {
            LetterCase tableLetterCase = getTableLetterCase();
            LetterCase columnLetterCase = getColumnLetterCase();
            SchemaMetadata metaData = getMetaData();
            for (String tableName : metaData.getTablesName()) {
                if (tableLetterCase.isEqual(tableName, name)) {
                    name = tableLetterCase.convert(tableName);
                    break;
                }
            }
            columnsList = new ArrayList<>();
            for (String column : metaData.getColumnsName(name)) {
                columnsList.add(columnLetterCase.convert(column));
            }
        }
    }

    public String[] getColumnsToCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the columns to check (which are present in {@link AbstractDbData#getColumnsNameList()}).
     *
     * @param columnsToCheck Array of the name of the columns to check. If {@code null} that means to check all the
     *                       columns.
     * @return The actual instance.
     * @throws NullPointerException If one of the name in {@code columnsToCheck} is {@code null}.
     * @see #getColumnsToCheck()
     */
    private Table setColumnsToCheck(String[] columnsToCheck) {
        if (columnsToCheck == null) {
            this.columnsToCheck = null;
            return this;
        }
        if (columnsList == null) {
            throw new AssertJDBException("The table name and the connectionProvider must be set first");
        }
        LetterCase letterCase = getColumnLetterCase();
        // If the parameter is not null, all the names are convert
        // before setting the instance field
        List<String> columnsToCheckList = new ArrayList<>();
        for (String column : columnsToCheck) {
            if (column == null) {
                throw new NullPointerException("The name of the column can not be null");
            }
            int indexOf = NameComparator.INSTANCE.indexOf(columnsList, column, letterCase);
            if (indexOf != -1) {
                columnsToCheckList.add(columnsList.get(indexOf));
            }
        }
        this.columnsToCheck = columnsToCheckList.toArray(new String[0]);
        return this;
    }

    public String[] getColumnsToExclude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the columns to exclude (which are not present in {@link AbstractDbData#getColumnsNameList()}).
     *
     * @param columnsToExclude The columns.
     * @return The actual instance.
     * @see #getColumnsToExclude()
     */
    private Table setColumnsToExclude(String[] columnsToExclude) {
        if (columnsToExclude == null) {
            this.columnsToExclude = null;
            return this;
        }
        if (columnsList == null) {
            throw new AssertJDBException("The table name and the connectionProvider must be set first");
        }
        LetterCase letterCase = getColumnLetterCase();
        this.columnsToExclude = new String[columnsToExclude.length];
        List<String> columnsToExcludeList = new ArrayList<>();
        for (String column : columnsToExclude) {
            if (column == null) {
                throw new NullPointerException("The name of the column can not be null");
            }
            int indexOf = NameComparator.INSTANCE.indexOf(columnsList, column, letterCase);
            if (indexOf != -1) {
                columnsToExcludeList.add(columnsList.get(indexOf));
            }
        }
        this.columnsToExclude = columnsToExcludeList.toArray(new String[0]);
        return this;
    }

    public Order[] getColumnsToOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the columns to order (which are used in {@code ORDER BY}).
     *
     * @param columnsToOrder The columns.
     * @return The actual instance.
     * @see #getColumnsToOrder()
     */
    private Table setColumnsToOrder(Order[] columnsToOrder) {
        if (columnsToOrder == null) {
            this.columnsToOrder = null;
            return this;
        }
        if (columnsList == null) {
            throw new AssertJDBException("The table name and the connectionProvider must be set first");
        }
        LetterCase letterCase = getColumnLetterCase();
        this.columnsToOrder = new Order[columnsToOrder.length];
        List<Order> columnsToOrderList = new ArrayList<>();
        for (Order order : columnsToOrder) {
            if (order == null) {
                throw new NullPointerException("The order can not be null");
            }
            String column = order.getName();
            if (column == null) {
                throw new NullPointerException("The name of the column for order can not be null");
            }
            int indexOf = NameComparator.INSTANCE.indexOf(columnsList, column, letterCase);
            if (indexOf != -1) {
                String columnName = columnsList.get(indexOf);
                columnsToOrderList.add(Order.getOrder(columnName, order.getType()));
            }
        }
        this.columnsToOrder = columnsToOrderList.toArray(new Order[0]);
        return this;
    }

    public Character getStartDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the start delimiter for column name and table name.
     *
     * @param startDelimiter The start delimiter for column name and table name.
     * @return The actual instance.
     * @see #getStartDelimiter()
     * @since 1.2.0
     */
    private Table setStartDelimiter(Character startDelimiter) {
        this.startDelimiter = startDelimiter;
        return this;
    }

    public Character getEndDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the end delimiter for column name and table name.
     *
     * @param endDelimiter The end delimiter for column name and table name.
     * @return The actual instance.
     * @see #getEndDelimiter()
     * @since 1.2.0
     */
    private Table setEndDelimiter(Character endDelimiter) {
        this.endDelimiter = endDelimiter;
        return this;
    }

    /**
     * Encode the column name and table name.
     *
     * @param name The column name or table name.
     *             The encoded column name or table name.
     */
    private String encode(String name) {
        StringBuilder stringBuilder = new StringBuilder();
        if (startDelimiter != null) {
            stringBuilder.append(startDelimiter);
        }
        stringBuilder.append(name);
        if (endDelimiter != null) {
            stringBuilder.append(endDelimiter);
        }
        return stringBuilder.toString();
    }

    public String getRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collects the columns name from the {@code ResultSet} on the table.
     * <p>
     * This method use the {@link ResultSetMetaData} from the <code>resultSet</code> parameter to list the name of the
     * columns. But the columns to exclude are not collected.
     * </p>
     *
     * @param resultSet The {@code ResultSet}.
     * @throws SQLException SQL Exception.
     */
    private void collectColumnsNameFromResultSet(ResultSet resultSet) throws SQLException {
        LetterCase letterCase = getColumnLetterCase();
        ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
        List<String> columnsNameList = new ArrayList<>();
        List<String> columnsToExcludeList = null;
        if (columnsToExclude != null) {
            columnsToExcludeList = Arrays.asList(columnsToExclude);
        }
        for (int i = 1; i <= resultSetMetaData.getColumnCount(); i++) {
            String columnName = letterCase.convert(resultSetMetaData.getColumnLabel(i));
            if (columnsToExcludeList == null || !NameComparator.INSTANCE.contains(columnsToExcludeList, columnName, letterCase)) {
                columnsNameList.add(columnName);
            }
        }
        setColumnsNameList(columnsNameList);
    }

    /**
     * Collects the primary key name from the {@code Connection} to the database.
     * <p>
     * This method use the {@link DatabaseMetaData} from the {@code Connection} parameter to list the primary keys of the
     * table.
     * </p>
     */
    private void collectPrimaryKeyName() {
        List<String> pksNameList = new ArrayList<>();
        SchemaMetadata metaData = getMetaData();
        String tableName = name;
        LetterCase letterCase = getTableLetterCase();
        for (String tableResult : metaData.getTablesName()) {
            if (letterCase.isEqual(tableName, tableResult)) {
                tableName = tableResult;
                break;
            }
        }
        LetterCase pkLetterCase = getPrimaryKeyLetterCase();
        for (String primaryKey : metaData.getPrimaryKeys(tableName)) {
            if (NameComparator.INSTANCE.contains(getColumnsNameList(), primaryKey, pkLetterCase)) {
                String pkName = pkLetterCase.convert(primaryKey);
                pksNameList.add(pkName);
            }
        }
        setPksNameList(pksNameList);
    }

    @Override
    protected void loadImpl(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fluent {@link Table} builder.
     * Use {@link AssertDbConnection} to construct new instance of this builder.
     * <pre>
     * <code class='java'>
     * AssertDbConnection connection = ....;
     * Table table = connection.table(&quot;movie&quot;).build();
     * Table table2 = connection.table(&quot;movie&quot;).columnToCheck(new String[] { &quot;number&quot;, &quot;title&quot; }).build();
     * </code>
     * </pre>
     *
     * @author Julien Roy
     * @since 3.0.0
     */
    public static class Builder {

        private final ConnectionProvider connectionProvider;

        private final String name;

        private Order[] columnsToOrder;

        private Character startDelimiter;

        private Character endDelimiter;

        private String[] columnsToCheck;

        private String[] columnsToExclude;

        Builder(ConnectionProvider connectionProvider, String name) {
            this.connectionProvider = connectionProvider;
            this.name = name;
        }

        public Builder columnsToOrder(Order[] columnsToOrder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder delimiters(Character startDelimiter, Character endDelimiter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder columnsToCheck(String[] columnsToCheck) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder columnsToExclude(String[] columnsToExclude) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Table build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Indicates an order with the name on which is the order and the type.
     *
     * @see org.assertj.db.type.Table.Order.OrderType
     */
    public static class Order {

        /**
         * The name of the order.
         */
        private final String name;

        /**
         * The type of the order.
         */
        private final OrderType type;

        /**
         * Constructor.
         *
         * @param name The name of the order.
         * @param type The type of the order.
         */
        private Order(String name, OrderType type) {
            this.name = name;
            this.type = type;
        }

        public static Order asc(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Order desc(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds an order.
         *
         * @param name The name of the order.
         * @param type The type of the order.
         * @return The instantiated order.
         */
        private static Order getOrder(String name, OrderType type) {
            return new Order(name, type);
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public OrderType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Enumeration of the type of order.
         */
        public enum OrderType {

            /**
             * Ascending order.
             */
            ASC,
            /**
             * Descending order.
             */
            DESC
        }
    }

    @Override
    public TableAssert assertThat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
