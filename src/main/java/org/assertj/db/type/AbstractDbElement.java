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
import java.sql.SQLException;
import org.assertj.db.type.lettercase.LetterCase;
import org.assertj.db.type.lettercase.WithLetterCase;

/**
 * This class represents element from the database (either a {@link AbstractDbData} or a {@link Change}).
 * So this class contains : the way to access the database with {@link #getConnectionProvider()}.<br>
 *
 * @param <D> Class of the subclass (an implementation of {@link AbstractDbElement}) : useful for the fluent methods
 *            (setters).
 * @author Régis Pouiller
 * @author Julien Roy
 */
public abstract class AbstractDbElement<D extends AbstractDbElement<D>> implements DbElement, WithLetterCase {

    /**
     * Class of the element.
     */
    protected final D myself;

    /**
     * Database connection provider.
     */
    private final ConnectionProvider connectionProvider;

    /**
     * Constructor.
     *
     * @param selfType           Class of this element : a subclass of {@code AbstractDbElement}.
     * @param connectionProvider The {@link ConnectionProvider} to connect to the database (must be not {@code null}).
     * @throws NullPointerException If {@code connectionProvider} is {@code null}.
     */
    protected AbstractDbElement(Class<D> selfType, ConnectionProvider connectionProvider) {
        this.myself = selfType.cast(this);
        if (connectionProvider == null) {
            throw new IllegalArgumentException("connectionProvider can not be null");
        }
        this.connectionProvider = connectionProvider;
    }

    /**
     * Only used for tests.
     *
     * @param selfType Class of DbElement.
     */
    protected AbstractDbElement(Class<D> selfType) {
        this.myself = selfType.cast(this);
        this.connectionProvider = null;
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

    public ConnectionProvider getConnectionProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Connection getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SchemaMetadata getMetaData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
