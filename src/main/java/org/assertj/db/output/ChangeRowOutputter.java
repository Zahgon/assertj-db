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

import static org.assertj.db.util.Descriptions.getRowValueDescription;
import java.util.List;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.navigation.PositionWithColumns;
import org.assertj.db.navigation.element.RowElement;
import org.assertj.db.navigation.origin.OriginWithValuesFromRow;
import org.assertj.db.output.impl.Output;
import org.assertj.db.type.Row;
import org.assertj.db.type.Value;

/**
 * Output methods for a {@code Row} of a {@code Change}.
 *
 * @author Régis Pouiller
 */
public class ChangeRowOutputter extends AbstractOutputterWithOriginWithColumnsAndRowsFromChange<ChangeRowOutputter, ChangeOutputter> implements RowElement, OriginWithValuesFromRow<ChangesOutputter, ChangeOutputter, ChangeColumnOutputter, ChangeRowOutputter, ChangeRowValueOutputter> {

    /**
     * Position of navigation to value.
     */
    private final PositionWithColumns<ChangeRowOutputter, ChangeRowValueOutputter, Value> valuePosition;

    /**
     * The actual row on which the output is.
     */
    private final Row row;

    /**
     * Constructor.
     *
     * @param origin The output of {@link org.assertj.db.navigation.origin.Origin}.
     * @param row    The {@link Row} on which are the displays.
     */
    public ChangeRowOutputter(ChangeOutputter origin, Row row) {
        super(ChangeRowOutputter.class, origin);
        this.row = row;
        valuePosition = new PositionWithColumns<ChangeRowOutputter, ChangeRowValueOutputter, Value>(this, ChangeRowValueOutputter.class) {

            @Override
            protected String getDescription(int index) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @Override
    public ChangeRowValueOutputter value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowValueOutputter value(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChangeRowValueOutputter value(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangeOutputter returnToChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getOutput(Output outputType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
