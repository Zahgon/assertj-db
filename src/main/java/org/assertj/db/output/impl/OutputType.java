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
package org.assertj.db.output.impl;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.db.type.Change;
import org.assertj.db.type.Changes;
import org.assertj.db.type.Column;
import org.assertj.db.type.DataType;
import org.assertj.db.type.DateTimeValue;
import org.assertj.db.type.DateValue;
import org.assertj.db.type.Request;
import org.assertj.db.type.Row;
import org.assertj.db.type.Table;
import org.assertj.db.type.TimeValue;
import org.assertj.db.type.Value;
import org.assertj.db.type.ValueType;

/**
 * Enumeration of the different types of output.
 *
 * @author Régis Pouiller
 * @since 1.1.0
 */
public enum OutputType implements Output {

    /**
     * Plain output.
     *
     * @see PlainOutput
     */
    PLAIN(PlainOutput.INSTANCE),
    /**
     * Html output.
     *
     * @see HtmlOutput
     */
    HTML(HtmlOutput.INSTANCE);

    /**
     * The implementation of the output.
     */
    private final Output displayer;

    /**
     * Constructor.
     *
     * @param displayer The implementation of the output.
     */
    OutputType(Output displayer) {
        this.displayer = displayer;
    }

    static String getDataName(Change change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getType(Value... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getText(Value value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<String> getTypesList(Row... rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StringBuilder[] getPksValueStringBuilder(Row... rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StringBuilder[] getPksValueStringBuilder(Change... changes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTableOutput(WritableAssertionInfo info, Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestOutput(WritableAssertionInfo info, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getChangesOutput(WritableAssertionInfo info, Changes changes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getChangeOutput(WritableAssertionInfo info, Change change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRowOutput(WritableAssertionInfo info, Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnOutput(WritableAssertionInfo info, Column column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getChangeColumnOutput(WritableAssertionInfo info, String columnName, Value valueAtStartPoint, Value valueAtEndPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getValueOutput(WritableAssertionInfo info, Value value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
