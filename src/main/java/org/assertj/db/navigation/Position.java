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
package org.assertj.db.navigation;

import static org.assertj.db.util.Proxies.unProxy;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.assertj.db.exception.AssertJDBException;
import org.assertj.db.global.AbstractElement;
import org.assertj.db.type.DbElement;
import org.assertj.db.type.Row;

/**
 * Position during navigation.
 *
 * @param <E> The class of the actual position (an sub-class of {@link org.assertj.db.global.AbstractElement} and of {@link org.assertj.db.navigation.Navigation}).
 * @param <N> The class of the next position where the navigation go (an sub-class of {@link org.assertj.db.global.AbstractElement} and of {@link org.assertj.db.navigation.Navigation}).
 * @param <D> The class of the database element on which is the next position (an sub-class of {@link org.assertj.db.type.DbElement}).
 * @author Régis Pouiller
 * @since 1.1.0
 */
public abstract class Position<E extends AbstractElement<E> & Navigation, N extends AbstractElement<N> & Navigation, D extends DbElement> {

    /**
     * Actual value.
     */
    private final E myself;

    /**
     * Class of the element of navigation (used to make instance).
     */
    private final Class<N> elementClass;

    /**
     * Map the elements of navigation with their index in key (contains the elements of navigation already generated).
     */
    private final Map<Integer, N> elementsMap = new HashMap<>();

    /**
     * Index of the next to get.
     */
    private int nextIndex;

    /**
     * Constructor.
     *
     * @param myself       Actual value.
     * @param elementClass Class of the element of navigation (used to make instance).
     */
    public Position(E myself, Class<N> elementClass) {
        this.myself = myself;
        this.elementClass = elementClass;
    }

    protected D getDbElement(List<D> dbElementsList, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public N getInstance(List<D> elementsList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an instance of element of navigation corresponding to the index.
     * If this instance is already instanced, the method returns it from the cache.
     *
     * @param elementsList List of elements.
     * @param index        Index of the element on which is the instance of element of navigation.
     * @return The instance of element of navigation.
     */
    public N getInstance(List<D> elementsList, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the description.
     *
     * @param index Index of the value.
     * @return The description
     */
    protected abstract String getDescription(int index);
}
