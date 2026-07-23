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

import java.util.HashMap;
import java.util.Map;

/**
 * The letter case which indicates a case conversion and a case comparison.
 *
 * @author Régis Pouiller
 * @since 1.1.0
 */
public class LetterCase implements CaseConversion, CaseComparison {

    /**
     * The cache containing the different possible letter case after the first instantiation.
     */
    private static Map<CaseConversion, Map<CaseComparison, LetterCase>> cache;

    /**
     * The default letter case for table.
     */
    public static final LetterCase TABLE_DEFAULT = getLetterCase(CaseConversions.NO, CaseComparisons.IGNORE);

    /**
     * The default letter case for table.
     */
    public static final LetterCase COLUMN_DEFAULT = getLetterCase(CaseConversions.UPPER, CaseComparisons.IGNORE);

    /**
     * The default letter case for table.
     */
    public static final LetterCase PRIMARY_KEY_DEFAULT = getLetterCase(CaseConversions.UPPER, CaseComparisons.IGNORE);

    /**
     * The conversion of the case of a {@link java.lang.String}.
     */
    private final CaseConversion conversion;

    /**
     * The comparison on {@link java.lang.String} which consider the case.
     */
    private final CaseComparison comparison;

    /**
     * Constructor.
     *
     * @param conversion The conversion of the case of a {@link java.lang.String}.
     * @param comparison The comparison on {@link java.lang.String} which consider the case.
     */
    private LetterCase(CaseConversion conversion, CaseComparison comparison) {
        this.conversion = conversion;
        this.comparison = comparison;
    }

    public static synchronized LetterCase getLetterCase(CaseConversion conversion, CaseComparison comparison) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getComparisonName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEqual(String value1, String value2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(String value1, String value2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getConversionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String convert(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
