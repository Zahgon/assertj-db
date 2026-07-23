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

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.global.AbstractElement;
import org.assertj.db.output.impl.Output;

/**
 * Base class for all output of assertj-db.
 *
 * @param <E> the "self" type of this assertion class. Please read &quot;<a href="http://bit.ly/1IZIRcY"
 *            target="_blank">Emulating 'self types' using Java Generics to simplify fluent API implementation</a>&quot;
 *            for more details.
 * @author Régis Pouiller
 * @since 1.1.0
 */
public abstract class AbstractOutputter<E extends AbstractOutputter<E>> extends AbstractElement<E> {

    /**
     * Type of output.
     */
    protected Output outputType;

    /**
     * Constructor.
     *
     * @param selfType Class of this assertion class : a sub-class of {@code AbstractOutputter}.
     */
    AbstractOutputter(Class<E> selfType) {
        super(selfType);
    }

    public E withType(Output outputType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the output for the output
     *
     * @param outputType Type of output.
     * @return The output.
     */
    protected abstract String getOutput(Output outputType);

    @SuppressWarnings("squid:S106")
    public E toConsole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E toStream(OutputStream outputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E toFile(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
