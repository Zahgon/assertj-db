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

/**
 * Utilities for manage proxies.
 *
 * @author Julien Roy
 */
public class Proxies {

    private static final String BYTE_BUDDY_PATTERN = "$ByteBuddy$";

    private Proxies() {
        throw new IllegalStateException("Utility class");
    }

    public static boolean isProxied(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> unProxy(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
