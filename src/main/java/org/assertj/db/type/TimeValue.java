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

import java.sql.Time;
import java.text.ParseException;
import java.time.LocalTime;
import java.util.Calendar;

/**
 * This class represents a time value in the database.
 *
 * @author Régis Pouiller
 * @author Julien Roy
 */
public class TimeValue implements Comparable<TimeValue> {

    /**
     * Indicates where there are the digits for {@code String} for {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT = "\\d\\d:\\d\\d";

    /**
     * Indicates where there are the digits in style with seconds for {@code String} for
     * {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT_WITH_SECONDS = "\\d\\d:\\d\\d:\\d\\d";

    /**
     * Indicates where there are the digits in style with nanoseconds for {@code String} for
     * {@link TimeValue#TimeValue(String)}.
     */
    private static final String TIME_FORMAT_WITH_NANO = "\\d\\d:\\d\\d:\\d\\d.\\d\\d\\d\\d\\d\\d\\d\\d\\d";

    /**
     * Hours.
     */
    private final int hours;

    /**
     * Minutes.
     */
    private final int minutes;

    /**
     * Seconds.
     */
    private final int seconds;

    /**
     * Nanoseconds.
     */
    private final int nanoSeconds;

    /**
     * Constructor.
     *
     * @param hours       Hours.
     * @param minutes     Minutes.
     * @param seconds     Seconds.
     * @param nanoSeconds Nanoseconds.
     */
    public TimeValue(int hours, int minutes, int seconds, int nanoSeconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        this.nanoSeconds = nanoSeconds;
    }

    /**
     * Constructor.
     *
     * @param hours   Hours.
     * @param minutes Minutes.
     * @param seconds Seconds.
     */
    public TimeValue(int hours, int minutes, int seconds) {
        this(hours, minutes, seconds, 0);
    }

    /**
     * Constructor.
     *
     * @param hours   Hours.
     * @param minutes Minutes.
     */
    public TimeValue(int hours, int minutes) {
        this(hours, minutes, 0, 0);
    }

    /**
     * Constructor.
     *
     * @param time Time in {@code String} format ({@code hh:mm}, {@code hh:mm:ss} or {@code hh:mm:ss.nnnnnnnnn}).
     * @throws NullPointerException If {@code time} is {@code null}.
     * @throws ParseException       If {@code time} don't respect the {@code hh:mm}, {@code hh:mm:ss} or
     *                              {@code hh:mm:ss.nnnnnnnnn} format.
     */
    public TimeValue(String time) throws ParseException {
        if (time == null) {
            throw new NullPointerException("time should be not null");
        }
        if (time.matches(TIME_FORMAT)) {
            hours = Integer.parseInt(time.substring(0, 2));
            minutes = Integer.parseInt(time.substring(3));
            seconds = 0;
            nanoSeconds = 0;
        } else if (time.matches(TIME_FORMAT_WITH_SECONDS)) {
            hours = Integer.parseInt(time.substring(0, 2));
            minutes = Integer.parseInt(time.substring(3, 5));
            seconds = Integer.parseInt(time.substring(6));
            nanoSeconds = 0;
        } else if (time.matches(TIME_FORMAT_WITH_NANO)) {
            hours = Integer.parseInt(time.substring(0, 2));
            minutes = Integer.parseInt(time.substring(3, 5));
            seconds = Integer.parseInt(time.substring(6, 8));
            nanoSeconds = Integer.parseInt(time.substring(9));
        } else {
            throw new ParseException("time must respect hh:mm, hh:mm:ss or hh:mm:ss.nnnnnnnnn format", time.length());
        }
    }

    /**
     * Constructor.
     *
     * @param time Time.
     * @throws NullPointerException If {@code time} is {@code null}.
     */
    public TimeValue(Time time) {
        if (time == null) {
            throw new NullPointerException("time should be not null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time.getTime());
        hours = calendar.get(Calendar.HOUR_OF_DAY);
        minutes = calendar.get(Calendar.MINUTE);
        seconds = calendar.get(Calendar.SECOND);
        nanoSeconds = calendar.get(Calendar.MILLISECOND) * 1000000;
    }

    /**
     * Constructor.
     *
     * @param calendar Calendar.
     * @throws NullPointerException If {@code calendar} is {@code null}.
     */
    public TimeValue(Calendar calendar) {
        if (calendar == null) {
            throw new NullPointerException("time should be not null");
        }
        hours = calendar.get(Calendar.HOUR_OF_DAY);
        minutes = calendar.get(Calendar.MINUTE);
        seconds = calendar.get(Calendar.SECOND);
        nanoSeconds = calendar.get(Calendar.MILLISECOND) * 1000000;
    }

    /**
     * Constructor.
     *
     * @param localTime LocalTime.
     * @throws NullPointerException If {@code localTime} is {@code null}.
     * @since 2.0.0
     */
    public TimeValue(LocalTime localTime) {
        if (localTime == null) {
            throw new NullPointerException("time should be not null");
        }
        hours = localTime.getHour();
        minutes = localTime.getMinute();
        seconds = localTime.getSecond();
        nanoSeconds = localTime.getNano();
    }

    public static TimeValue of(int hours, int minutes, int seconds, int nanoSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue of(int hours, int minutes, int seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue of(int hours, int minutes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue parse(String time) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue from(Time time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue from(Calendar calendar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue from(LocalTime localTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue now() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHours() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinutes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNanoSeconds() {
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
    public int compareTo(TimeValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBefore(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAfter(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue move(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
