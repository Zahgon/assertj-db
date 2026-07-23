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

import javax.sql.DataSource;
import org.assertj.db.type.lettercase.LetterCase;

/**
 * Factory to create a {@link AssertDbConnection} from different database connection input ( Jdbc URL or DataSource ).
 * Allow to configure behavior of connection provider like letter case or schema metadata retrieval mode.
 * <p>
 * For create with JDBC URL :
 * </p>
 * <pre>
 * <code class='java'>
 * AssertDbConnection connection = AssertDbConnectionFactory.of(&quot;jdbc:h2:mem:test&quot;, &quot;sa&quot;, &quot;&quot;).create();
 * Table table = connection.table(&quot;movie&quot;).build();
 * </code>
 * </pre>
 * For create with JDBC URL :
 * <pre>
 * <code class='java'>
 * DataSource dataSource = ...;
 * AssertDbConnection connection = AssertDbConnectionFactory.of(dataSource).create();
 * Table table = connection.table(&quot;song&quot;).columnToCheck(new String[] { &quot;number&quot;, &quot;title&quot; }).build();
 * </code>
 * </pre>
 *
 * @author Julien Roy
 * @since 3.0.0
 */
public abstract class AssertDbConnectionFactory {

    private AssertDbConnectionFactory() {
        throw new UnsupportedOperationException();
    }

    public static DataSourceConnectionProviderFactory of(DataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JdbcUrlConnectionProviderFactory of(String url, String user, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * DataSource variant of ConnectionProviderFactory
     */
    public static class DataSourceConnectionProviderFactory extends AbstractConnectionProviderFactory<DataSourceConnectionProviderFactory> {

        private final DataSource dataSource;

        private DataSourceConnectionProviderFactory(DataSource dataSource) {
            super();
            this.dataSource = dataSource;
        }

        @Override
        public ConnectionProvider createConnectionProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Jdbc url variant of ConnectionProviderFactory
     */
    public static class JdbcUrlConnectionProviderFactory extends AbstractConnectionProviderFactory<JdbcUrlConnectionProviderFactory> {

        private final String url;

        private final String user;

        private final String password;

        private JdbcUrlConnectionProviderFactory(String url, String user, String password) {
            super();
            this.url = url;
            this.user = user;
            this.password = password;
        }

        @Override
        public ConnectionProvider createConnectionProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("unchecked")
    private abstract static class AbstractConnectionProviderFactory<T> {

        /**
         * Schema metadata retrieval mode.
         */
        protected SchemaMetaDataMode schemaMetaDataMode = SchemaMetaDataMode.DYNAMIC;

        /**
         * Tables letter case.
         */
        protected LetterCase tableLetterCase = LetterCase.TABLE_DEFAULT;

        /**
         * Columns letter case.
         */
        protected LetterCase columnLetterCase = LetterCase.COLUMN_DEFAULT;

        /**
         * PKs letter case.
         */
        protected LetterCase primaryKeyLetterCase = LetterCase.PRIMARY_KEY_DEFAULT;

        private AbstractConnectionProviderFactory() {
        }

        public T letterCase(LetterCase tableLetterCase, LetterCase columnLetterCase, LetterCase primaryKeyLetterCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T schemaMetaDataMode(SchemaMetaDataMode mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Build the Connection Provider
         *
         * @return Connection provider to use for Table, Request or Changes
         */
        protected abstract ConnectionProvider createConnectionProvider();

        public AssertDbConnection create() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
