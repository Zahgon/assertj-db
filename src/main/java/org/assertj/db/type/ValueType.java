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

/**
 * Enumeration of the different type of value that are in the database.
 *
 * @author Régis Pouiller
 * @author Otoniel Isidoro
 */
public enum ValueType {

    /**
     * Bytes type.
     */
    BYTES,
    /**
     * Boolean type.
     */
    BOOLEAN,
    /**
     * Text type (CHAR or VARCHAR column).
     */
    TEXT,
    /**
     * Date type.
     */
    DATE,
    /**
     * Time type.
     */
    TIME,
    /**
     * Date/time type (TIMESTAMP column).
     */
    DATE_TIME,
    /**
     * Number type (INT, SMALLINT, TINYINT, BIGINT, REAL or DECIMAL column).
     */
    NUMBER,
    /**
     * UUID type.
     */
    UUID,
    /**
     * Array type
     */
    ARRAY,
    /**
     * Not identified type : null value for example.
     */
    NOT_IDENTIFIED;

    public static ValueType[] getPossibleTypesForComparison(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
