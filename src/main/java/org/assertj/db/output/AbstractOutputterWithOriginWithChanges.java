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
package org.assertj.db.output;

import org.assertj.db.navigation.ToChange;
import org.assertj.db.navigation.ToChanges;
import org.assertj.db.navigation.origin.OriginWithChanges;

/**
 * Base class for all outputs with an {@link org.assertj.db.navigation.origin.Origin}
 * and have {@link org.assertj.db.type.Changes}.
 *
 * @param <E> The "self" type of this assertion class. Please read &quot;<a href="http://bit.ly/1IZIRcY"
 *            target="_blank">Emulating 'self types' using Java Generics to simplify fluent API implementation</a>&quot;
 *            for more details.
 * @param <O> The type of the assertion class of {@link org.assertj.db.navigation.origin.Origin}.
 * @author Régis Pouiller
 */
public abstract class AbstractOutputterWithOriginWithChanges<E extends AbstractOutputterWithOriginWithChanges<E, O>, O extends OriginWithChanges<ChangesOutputter, ChangeOutputter>> extends AbstractOutputterWithOrigin<E, O> implements ToChanges<ChangesOutputter>, ToChange<ChangeOutputter> {

    /**
     * Constructor.
     *
     * @param selfType Type of this output class : a sub-class of {@code AbstractOutputterWithOriginWithChanges}.
     * @param origin   The output of {@link org.assertj.db.navigation.origin.Origin}.
     */
    AbstractOutputterWithOriginWithChanges(Class<E> selfType, O origin) {
        super(selfType, origin);
    }

    @Override
    public ChangesOutputter ofAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofModification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofCreationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofModificationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter ofDeletionOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesOutputter onTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter change() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter change(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfCreation(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfModification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfModification(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfDeletion(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOnTableWithPks(String tableName, Object... pksValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfCreationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfCreationOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfModificationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfModificationOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfDeletionOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeOutputter changeOfDeletionOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
