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
package org.assertj.db.util;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.WritableAssertionInfo;
import org.assertj.db.type.Change;
import org.assertj.db.type.ChangeType;
import org.assertj.db.type.Changes;
import org.assertj.db.type.Request;
import org.assertj.db.type.Table;
import org.assertj.db.type.Value;

/**
 * Utility methods related to descriptions.
 *
 * @author Régis Pouiller
 * @since 1.0.0
 */
public class Descriptions {

    /**
     * Private constructor.
     */
    private Descriptions() {
        // Empty
    }

    public static String getDescription(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getDescription(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getDescription(Changes changes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRowDescription(WritableAssertionInfo info, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRowAtStartPointDescription(WritableAssertionInfo info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRowAtEndPointDescription(WritableAssertionInfo info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getColumnDescription(WritableAssertionInfo info, int index, String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getColumnValueDescription(WritableAssertionInfo info, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getColumnValueAtStartPointDescription(WritableAssertionInfo info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getColumnValueAtEndPointDescription(WritableAssertionInfo info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRowValueDescription(WritableAssertionInfo info, int index, String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a StringBuilder about the type of change and the table name.
     *
     * @param changeType Type of the change.
     * @param tableName  Name of the table.
     * @return The changes assert implementation.
     */
    private static StringBuilder getStringBuilderAboutChangeTypeAndTableName(ChangeType changeType, String tableName) {
        StringBuilder stringBuilder = new StringBuilder();
        if (changeType != null || tableName != null) {
            stringBuilder.append(" (only");
            if (changeType != null) {
                stringBuilder.append(" ");
                stringBuilder.append(changeType.name().toLowerCase());
            }
            stringBuilder.append(" ");
            stringBuilder.append("changes");
            if (tableName != null) {
                stringBuilder.append(" on ");
                stringBuilder.append(tableName);
                stringBuilder.append(" table");
            }
            stringBuilder.append(")");
        }
        return stringBuilder;
    }

    public static String getChangesDescription(WritableAssertionInfo info, ChangeType changeType, String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getChangeDescription(WritableAssertionInfo info, Changes changes, Change change, int index, ChangeType changeType, String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
