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

import java.sql.Date;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.Calendar;

/**
 * This class represents a date value in the database.
 *
 * @author Régis Pouiller
 */
public class DateValue implements Comparable<DateValue>, DateValueContainer {

    private static final String DATE_SHOULD_BE_NOT_NULL = "date should be not null";

    /**
     * Indicates where there are the digits in the {@code String} for {@link DateValue#DateValue(String)}.
     */
    private static final String DATE_FORMAT = "\\d\\d\\d\\d-\\d\\d-\\d\\d";

    /**
     * Day of the month.
     */
    private final int dayOfTheMonth;

    /**
     * Month.
     */
    private final int month;

    /**
     * Year.
     */
    private final int year;

    /**
     * Constructor.
     *
     * @param year          Year.
     * @param month         Month.
     * @param dayOfTheMonth Day of the month.
     */
    public DateValue(int year, int month, int dayOfTheMonth) {
        this.dayOfTheMonth = dayOfTheMonth;
        this.month = month;
        this.year = year;
    }

    /**
     * Constructor.
     *
     * @param date Date in {@code String} format ({@code yyyy-mm-dd}).
     * @throws NullPointerException If {@code date} is {@code null}.
     * @throws ParseException       If {@code date} don't respect the {@code yyyy-mm-dd} format.
     */
    public DateValue(String date) throws ParseException {
        if (date == null) {
            throw new NullPointerException(DATE_SHOULD_BE_NOT_NULL);
        }
        if (date.matches(DATE_FORMAT)) {
            year = Integer.parseInt(date.substring(0, 4));
            month = Integer.parseInt(date.substring(5, 7));
            dayOfTheMonth = Integer.parseInt(date.substring(8));
        } else {
            throw new ParseException("date must respect yyyy-mm-dd format", date.length());
        }
    }

    /**
     * Constructor.
     *
     * @param date Date.
     * @throws NullPointerException If {@code date} is {@code null}.
     */
    public DateValue(Date date) {
        if (date == null) {
            throw new NullPointerException(DATE_SHOULD_BE_NOT_NULL);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date.getTime());
        dayOfTheMonth = calendar.get(Calendar.DAY_OF_MONTH);
        month = calendar.get(Calendar.MONTH) + 1;
        year = calendar.get(Calendar.YEAR);
    }

    /**
     * Constructor.
     *
     * @param calendar Calendar.
     * @throws NullPointerException If {@code calendar} is {@code null}.
     */
    public DateValue(Calendar calendar) {
        if (calendar == null) {
            throw new NullPointerException(DATE_SHOULD_BE_NOT_NULL);
        }
        dayOfTheMonth = calendar.get(Calendar.DAY_OF_MONTH);
        month = calendar.get(Calendar.MONTH) + 1;
        year = calendar.get(Calendar.YEAR);
    }

    /**
     * Constructor.
     *
     * @param localDate LocalDate.
     * @throws NullPointerException If {@code localDate} is {@code null}.
     * @since 2.0.0
     */
    public DateValue(LocalDate localDate) {
        if (localDate == null) {
            throw new NullPointerException(DATE_SHOULD_BE_NOT_NULL);
        }
        dayOfTheMonth = localDate.getDayOfMonth();
        month = localDate.getMonthValue();
        year = localDate.getYear();
    }

    public static DateValue of(int year, int month, int dayOfTheMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateValue parse(String date) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateValue from(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateValue from(Calendar calendar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateValue from(LocalDate localDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DateValue now() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DateValue getDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMidnight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDayOfTheMonth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMonth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getYear() {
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
    public int compareTo(DateValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBefore(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAfter(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateValue move(DateValue date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue move(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeValue move(DateTimeValue dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateValue reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
