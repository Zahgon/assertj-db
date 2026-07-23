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

import java.util.List;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.db.type.Change;
import org.assertj.db.type.ChangeType;
import org.assertj.db.type.Changes;
import org.assertj.db.type.Column;
import org.assertj.db.type.DataType;
import org.assertj.db.type.Request;
import org.assertj.db.type.Row;
import org.assertj.db.type.Table;
import org.assertj.db.type.Value;

/**
 * Implementation of html output of assertj-db.
 *
 * @author Régis Pouiller
 * @since 1.1.0
 */
enum HtmlOutput implements Output {

    /**
     * Singleton instance.
     */
    INSTANCE;

    /**
     * Returns the html document for output.
     *
     * @param info    Writable information about an assertion.
     * @param content Content of the html document.
     * @return The html document.
     */
    private static String getHtml(WritableAssertionInfo info, String content) {
        return "<html><head><title>description</title></head>" + "<body><h1>" + info.descriptionText() + "</h1>" + content + "</body></html>";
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
