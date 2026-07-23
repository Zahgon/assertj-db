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

import static org.assertj.db.util.Descriptions.getDescription;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.type.Changes;
import org.assertj.db.type.ConnectionProvider;
import org.assertj.db.type.Request;
import org.assertj.db.type.Table;

/**
 * Entry point of all the assertions.
 * <p>
 * The navigation methods are defined in <a href="navigation/package-summary.html">navigation package</a>.<br>
 * The assertion methods are defined in <a href="assertions/package-summary.html">assertions package</a>.
 * </p>
 * <p>
 * Example with a {@link ConnectionProvider} and a {@link Table} with test on the content on the first row of the {@code movie}
 * table that the {@code title} column contains "Alien" like text and the next column contains 1979 like number :
 * </p>
 *
 * <pre>
 * <code class='java'>
 * ConnectionProvider connectionProvider = ConnectionProviderFactory.of(&quot;jdbc:h2:mem:test&quot;, &quot;sa&quot;, &quot;&quot;).create();
 * Table table = new Table(connectionProvider, &quot;movie&quot;);
 * assertThat(table)
 *     .row()
 *        .value("title")
 *            .isEqualTo("Alien")
 *        .returnToRow()
 *        .value()
 *            .isEqualTo(1979);
 * </code>
 * </pre>
 *
 * <p>
 * It is possible to chain assertion on a value :
 * </p>
 *
 * <pre>
 * <code class='java'>
 * assertThat(table)
 *     .row()
 *         .value("title")
 *             .isText()
 *             .isEqualTo("Alien");
 * </code>
 * </pre>
 *
 * <p>
 * It is not necessary to use the <code>returnToXxxx</code> methods. The next example is equivalent to the first :
 * </p>
 *
 * <pre>
 * <code class='java'>
 * ConnectionProvider connectionProvider = ConnectionProviderFactory.of(&quot;jdbc:h2:mem:test&quot;, &quot;sa&quot;, &quot;&quot;).create();
 * Table table = new Table(connectionProvider, &quot;movie&quot;);
 * assertThat(table)
 *     .row()
 *        .value("title")
 *            .isEqualTo("Alien")
 *        .value()
 *            .isEqualTo(1979);
 * </code>
 * </pre>
 *
 * <p>
 * It is possible to do the same thing with column and the row :
 * </p>
 *
 * <pre>
 * <code class='java'>
 * assertThat(table)
 *     .row()
 *        .value("title")
 *            .isEqualTo("Alien")
 *     .row()
 *        .value()
 *            .isEqualTo("The Village")
 *     .column("year")
 *         .value(1)
 *            .equalTo(2004);
 * </code>
 * </pre>
 *
 * @author Régis Pouiller
 */
public final class Assertions {

    /**
     * Private constructor of the entry point.
     */
    private Assertions() {
        // empty
    }

    public static TableAssert assertThat(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RequestAssert assertThat(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ChangesAssert assertThat(Changes changes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the bytes from an {@link InputStream}.
     *
     * @param inputStream The {@link InputStream}
     * @return A array of {@code byte}
     * @throws AssertJDBException If triggered, this exception wrap a possible {@link IOException} during the loading.
     */
    private static byte[] read(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int byteInt = inputStream.read();
            while (byteInt != -1) {
                byteArrayOutputStream.write(byteInt);
                byteInt = inputStream.read();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new AssertJDBException(e);
        }
    }

    public static byte[] bytesContentOf(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] bytesContentFromClassPathOf(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
