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

import java.util.List;
import org.assertj.core.api.SoftAssertionError;
import org.assertj.core.groups.Properties;
import org.assertj.db.type.Changes;
import org.assertj.db.type.Request;
import org.assertj.db.type.Table;

/**
 * Implementation of AssertJ SoftAssertions for {@link Table}, {@link Request} and {@link Changes}.
 * <p>
 * This implementation works like AssertJ SoftAssertions implementation by providing you with
 * proxies of the AssertJ-DB assertion objects.
 * <p>
 * For more details see AssertJ implementation : {@link org.assertj.core.api.SoftAssertions}
 *
 * @author Julien Roy
 */
public final class SoftAssertions extends AbstractSoftAssertions {

    /**
     * Create a new SoftAssertions class that allow chain many assertion and detect all assertion failure ( not only the first one ).
     */
    public SoftAssertions() {
        super();
    }

    public TableAssert assertThat(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RequestAssert assertThat(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChangesAssert assertThat(Changes changes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
