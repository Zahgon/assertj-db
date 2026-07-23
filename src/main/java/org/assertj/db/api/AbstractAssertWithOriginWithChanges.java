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

import org.assertj.db.navigation.ToChange;
import org.assertj.db.navigation.ToChanges;
import org.assertj.db.navigation.origin.OriginWithChanges;

/**
 * Base class for all assertions with an {@link org.assertj.db.navigation.origin.Origin}
 * and have {@link org.assertj.db.type.Changes}.
 *
 * @param <E> The "self" type of this assertion class. Please read &quot;<a href="http://bit.ly/1IZIRcY"
 *            target="_blank">Emulating 'self types' using Java Generics to simplify fluent API implementation</a>&quot;
 *            for more details.
 * @param <O> The type of the assertion class of {@link org.assertj.db.navigation.origin.Origin}.
 * @author Régis Pouiller
 */
public abstract class AbstractAssertWithOriginWithChanges<E extends AbstractAssertWithOriginWithChanges<E, O>, O extends OriginWithChanges<ChangesAssert, ChangeAssert>> extends AbstractAssertWithOrigin<E, O> implements ToChanges<ChangesAssert>, ToChange<ChangeAssert> {

    /**
     * Constructor.
     *
     * @param selfType Type of this assertion class : a sub-class of {@code AbstractAssertWithOriginWithChanges}.
     * @param origin   The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     */
    AbstractAssertWithOriginWithChanges(Class<E> selfType, O origin) {
        super(selfType, origin);
    }

    @Override
    public ChangesAssert ofAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofModification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofCreationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofModificationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert ofDeletionOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert onTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert change() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert change(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfCreation(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfModification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfModification(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfDeletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfDeletion(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOnTableWithPks(String tableName, Object... pksValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfCreationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfCreationOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfModificationOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfModificationOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfDeletionOnTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeAssert changeOfDeletionOnTable(String tableName, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
