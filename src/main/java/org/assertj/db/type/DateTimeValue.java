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

import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;

/**
 * This class represents a date/time value in the database.
 *
 * @author Régis Pouiller
 */
public class DateTimeValue implements Comparable<DateTimeValue>, DateValueContainer {

    private static final String DATE_TIME_SHOULD_BE_NOT_NULL = "date/time should be not null";

    /**
     * Indicates where there are the digits in the {@code String} for {@link DateValue#DateValue(String)}.
     */
    private static final String DATE_FORMAT = "\\d\\d\\d\\d-\\d\\d-\\d\\d";

    /**
     * Indicates where there are the digits for {@code String} for {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT = "\\d\\d\\d\\d-\\d\\d-\\d\\dT\\d\\d:\\d\\d";

    /**
     * Indicates where there are the digits in style with seconds for {@code String} for
     * {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT_WITH_SECONDS = "\\d\\d\\d\\d-\\d\\d-\\d\\dT\\d\\d:\\d\\d:\\d\\d";

    /**
     * Indicates where there are the digits in style with nanoseconds for {@code String} for
     * {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT_WITH_NANO = "\\d\\d\\d\\d-\\d\\d-\\d\\dT\\d\\d:\\d\\d:\\d\\d.\\d\\d\\d\\d\\d\\d\\d\\d\\d";

    /**
     * The date part.
     */
    private final DateValue date;

    /**
     * The time part.
     */
    private final TimeValue time;

    /**
     * Constructor.
     *
     * @param date The date.
     * @param time The time.
     * @throws NullPointerException If {@code date} or {@code time} is {@code null}.
     */
    public DateTimeValue(DateValue date, TimeValue time) {
        if (date == null) {
            throw new NullPointerException("date should be not null");
        }
        if (time == null) {
            throw new NullPointerException("time should be not null");
        }
        this.date = date;
        this.time = time;
    }

    /**
     * Constructor.
     *
     * @param dateTime Time in {@code String} format ({@code yyyy-mm-dd}, {@code yyyy-mm-ddThh:mm},
     *                 {@code yyyy-mm-ddThh:mm:ss} or {@code yyyy-mm-ddThh:mm:ss.nnnnnnnnn}).
     * @throws NullPointerException If {@code dateTime} is {@code null}.
     * @throws ParseException       If {@code date} don't respect the {@code yyyy-mm-dd}, {@code yyyy-mm-ddThh:mm},
     *                              {@code yyyy-mm-ddThh:mm:ss} or {@code yyyy-mm-ddThh:mm:ss.nnnnnnnnn} format.
     */
    public DateTimeValue(String dateTime) throws ParseException {
        if (dateTime == null) {
            throw new NullPointerException(DATE_TIME_SHOULD_BE_NOT_NULL);
        }
        if (dateTime.matches(DATE_FORMAT)) {
            date = DateValue.parse(dateTime);
            time = new TimeValue(0, 0);
        } else if (dateTime.matches(TIME_FORMAT) || dateTime.matches(TIME_FORMAT_WITH_SECONDS) || dateTime.matches(TIME_FORMAT_WITH_NANO)) {
            date = DateValue.parse(dateTime.substring(0, 10));
            time = TimeValue.parse(dateTime.substring(11));
        } else {
            throw new ParseException("date/time must respect yyyy-mm-dd, yyyy-mm-ddThh:mm, " + "yyyy-mm-ddThh:mm:ss or yyyy-mm-ddThh:mm:ss.nnnnnnnnn format", dateTime.length());
        }
    }

    /**
     * Constructor.
     *
     * @param timestamp Timestamp.
     * @throws NullPointerException If {@code dateTime} is {@code null}.
     */
    public DateTimeValue(Timestamp timestamp) {
        if (timestamp == null) {
            throw new NullPointerException(DATE_TIME_SHOULD_BE_NOT_NULL);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp.getTime());
        date = DateValue.of(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH) + 1, calendar.get(Calendar.DAY_OF_MONTH));
        time = TimeValue.of(calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), calendar.get(Calendar.SECOND), timestamp.getNanos());
    }

    /**
     * Constructor.
     *
     * @param calendar Calendar.
     * @throws NullPointerException If {@code calendar} is {@code null}.
     */
    public DateTimeValue(Calendar calendar) {
        if (calendar == null) {
            throw new NullPointerException(DATE_TIME_SHOULD_BE_NOT_NULL);
        }
        date = DateValue.from(calendar);
        time = TimeValue.from(calendar);
    }

    /**
     * Constructor.
     *
     * @param localDateTime LocalDateTime.
     * @throws NullPointerException If {@code localDateTime} is {@code null}.
     * @since 2.0.0
     */
    public DateTimeValue(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            throw new NullPointerException(DATE_TIME_SHOULD_BE_NOT_NULL);
        }
        date = DateValue.from(localDateTime.toLocalDate());
        time = TimeValue.from(localDateTime.toLocalTime());
    }

    public static DateTimeValue of(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue of(DateValue date, TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue parse(String dateTime) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue from(Timestamp timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue from(Calendar calendar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue from(LocalDateTime localDateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateTimeValue now() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DateValue getDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMidnight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(DateTimeValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBefore(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAfter(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue move(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue move(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue move(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
