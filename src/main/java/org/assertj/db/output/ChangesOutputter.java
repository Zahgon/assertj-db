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

import org.assertj.db.navigation.PositionWithChanges;
import org.assertj.db.navigation.element.ChangesElement;
import org.assertj.db.navigation.origin.OriginWithChanges;
import org.assertj.db.output.impl.Output;
import org.assertj.db.output.impl.OutputType;
import org.assertj.db.type.Change;
import org.assertj.db.type.ChangeType;
import org.assertj.db.type.Changes;
import org.assertj.db.util.Descriptions;

/**
 * Output methods for {@link Changes}.
 *
 * @author Régis Pouiller
 */
public class ChangesOutputter extends AbstractOutputterWithOrigin<ChangesOutputter, ChangesOutputter> implements ChangesElement, OriginWithChanges<ChangesOutputter, ChangeOutputter> {

    /**
     * The actual changes on which the output is.
     */
    private final Changes changes;

    /**
     * Position of navigation to changes and to change.
     */
    private final PositionWithChanges<ChangesOutputter, ChangeOutputter> changesPosition;

    /**
     * Constructor.
     *
     * @param changes The {@link Changes} on which are the displays.
     */
    ChangesOutputter(Changes changes) {
        this(null, changes);
    }

    /**
     * Constructor.
     *
     * @param origin  The output of {@link org.assertj.db.navigation.origin.Origin}.
     * @param changes The {@link Changes} on which are the displays.
     */
    public ChangesOutputter(ChangesOutputter origin, Changes changes) {
        super(ChangesOutputter.class, origin);
        this.changes = changes;
        changesPosition = new PositionWithChanges<ChangesOutputter, ChangeOutputter>(this, ChangesOutputter.class, ChangeOutputter.class) {

            @Override
            protected String getChangesDescription(ChangeType changeType, String tableName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected String getChangeDescription(Changes changes, Change change, int index, ChangeType changeType, String tableName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        withType(OutputType.PLAIN);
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

    @Override
    protected String getOutput(Output outputType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
