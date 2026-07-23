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
package org.assertj.db.type.lettercase;

/**
 * Comparisons on {@link java.lang.String} which consider the case.
 *
 * @author Régis Pouiller
 * @since 1.1.0
 */
public enum CaseComparisons implements CaseComparison {

    /**
     * Comparison on {@link java.lang.String} which ignore the case.
     */
    IGNORE {

        @Override
        public String getComparisonName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compare(String value1, String value2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEqual(String value1, String value2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    /**
     * Comparison on {@link java.lang.String} which strictly consider the case.
     */
    STRICT {

        @Override
        public String getComparisonName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compare(String value1, String value2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEqual(String value1, String value2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

}
