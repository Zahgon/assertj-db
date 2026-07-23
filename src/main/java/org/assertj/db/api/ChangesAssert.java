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

import org.assertj.db.api.assertions.AssertOnNumberOfChanges;
import org.assertj.db.api.assertions.impl.AssertionsOnNumberOfChanges;
import org.assertj.db.navigation.PositionWithChanges;
import org.assertj.db.navigation.element.ChangesElement;
import org.assertj.db.navigation.origin.OriginWithChanges;
import org.assertj.db.type.Change;
import org.assertj.db.type.ChangeType;
import org.assertj.db.type.Changes;
import org.assertj.db.util.Descriptions;

/**
 * Assertion methods for {@link Changes}.
 *
 * @author Régis Pouiller
 */
public class ChangesAssert extends AbstractAssertWithOrigin<ChangesAssert, ChangesAssert> implements ChangesElement, OriginWithChanges<ChangesAssert, ChangeAssert>, AssertOnNumberOfChanges<ChangesAssert> {

    /**
     * The actual changes on which the assertion is.
     */
    private final Changes changes;

    /**
     * Position of navigation to changes and to change.
     */
    private final PositionWithChanges<ChangesAssert, ChangeAssert> changesPosition;

    /**
     * Constructor.
     *
     * @param changes The {@link Changes} on which are the assertions.
     */
    public ChangesAssert(Changes changes) {
        this(null, changes);
    }

    /**
     * Constructor.
     *
     * @param origin  The assertion of {@link org.assertj.db.navigation.origin.Origin}.
     * @param changes The {@link Changes} on which are the assertions.
     */
    public ChangesAssert(ChangesAssert origin, Changes changes) {
        super(ChangesAssert.class, origin);
        this.changes = changes;
        changesPosition = new PositionWithChanges<ChangesAssert, ChangeAssert>(this, ChangesAssert.class, ChangeAssert.class) {

            @Override
            protected String getChangesDescription(ChangeType changeType, String tableName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected String getChangeDescription(Changes changes, Change change, int index, ChangeType changeType, String tableName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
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

    @Override
    public ChangesAssert hasNumberOfChanges(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert hasNumberOfChangesGreaterThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert hasNumberOfChangesLessThan(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert hasNumberOfChangesGreaterThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangesAssert hasNumberOfChangesLessThanOrEqualTo(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
