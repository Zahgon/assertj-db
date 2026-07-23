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

import static org.assertj.db.util.Descriptions.getColumnDescription;
import static org.assertj.db.util.Descriptions.getRowAtEndPointDescription;
import static org.assertj.db.util.Descriptions.getRowAtStartPointDescription;
import org.assertj.db.navigation.PositionWithColumnsChange;
import org.assertj.db.navigation.PositionWithPoints;
import org.assertj.db.navigation.element.ChangeElement;
import org.assertj.db.navigation.origin.OriginWithColumnsAndRowsFromChange;
import org.assertj.db.output.impl.Output;
import org.assertj.db.type.Change;
import org.assertj.db.type.Row;
import org.assertj.db.util.Changes;

/**
 * Output methods for a {@link Change}.
 *
 * @author Régis Pouiller
 */
public class ChangeOutputter extends AbstractOutputterWithOriginWithChanges<ChangeOutputter, ChangesOutputter> implements ChangeElement, OriginWithColumnsAndRowsFromChange<ChangesOutputter, ChangeOutputter, ChangeColumnOutputter, ChangeRowOutputter> {

    /**
     * The actual change on which the output is.
     */
    private final Change change;

    /**
     * Position of navigation to row.
     */
    private final PositionWithPoints<ChangeOutputter, ChangeRowOutputter, Row> rowPosition;

    /**
     * Position of navigation to column.
     */
    private final PositionWithColumnsChange<ChangeOutputter, ChangeColumnOutputter> columnPosition;

    /**
     * Constructor.
     *
     * @param origin The output of {@link org.assertj.db.navigation.origin.Origin}.
     * @param change The {@link Change} on which are the displays.
     */
    public ChangeOutputter(ChangesOutputter origin, Change change) {
        super(ChangeOutputter.class, origin);
        this.change = change;
        rowPosition = new PositionWithPoints<ChangeOutputter, ChangeRowOutputter, Row>(this, ChangeRowOutputter.class, Row.class, change.getRowAtStartPoint(), change.getRowAtEndPoint()) {

            @Override
            protected String getDescriptionAtStartPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected String getDescriptionAtEndPoint() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        columnPosition = new PositionWithColumnsChange<ChangeOutputter, ChangeColumnOutputter>(this, ChangeColumnOutputter.class) {

            @Override
            protected String getDescription(int index, String columnName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @Override
    public ChangeRowOutputter rowAtStartPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowOutputter rowAtEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter column() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter column(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter column(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter columnAmongTheModifiedOnes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter columnAmongTheModifiedOnes(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeColumnOutputter columnAmongTheModifiedOnes(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangesOutputter returnToChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getOutput(Output outputType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
