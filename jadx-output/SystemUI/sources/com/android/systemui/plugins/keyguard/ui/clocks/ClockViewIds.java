package com.android.systemui.plugins.keyguard.ui.clocks;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockViewIds {
    public static final int $stable = 0;
    public static final ClockViewIds INSTANCE = new ClockViewIds();
    private static final int LOCKSCREEN_CLOCK_VIEW_LARGE = View.generateViewId();
    private static final int LOCKSCREEN_CLOCK_VIEW_SMALL = View.generateViewId();
    private static final int HOUR_DIGIT_PAIR = View.generateViewId();
    private static final int MINUTE_DIGIT_PAIR = View.generateViewId();
    private static final int HOUR_FIRST_DIGIT = View.generateViewId();
    private static final int HOUR_SECOND_DIGIT = View.generateViewId();
    private static final int MINUTE_FIRST_DIGIT = View.generateViewId();
    private static final int MINUTE_SECOND_DIGIT = View.generateViewId();
    private static final int TIME_FULL_FORMAT = View.generateViewId();
    private static final int DATE_FORMAT = View.generateViewId();
    private static final int WEATHER_CLOCK_TIME = View.generateViewId();
    private static final int WEATHER_CLOCK_DATE = View.generateViewId();
    private static final int WEATHER_CLOCK_ICON = View.generateViewId();
    private static final int WEATHER_CLOCK_TEMP = View.generateViewId();
    private static final int WEATHER_CLOCK_ALARM_DND = View.generateViewId();
    private static final int WEATHER_CLOCK_DATE_BARRIER_BOTTOM = View.generateViewId();

    private ClockViewIds() {
    }

    public final int getDATE_FORMAT() {
        return DATE_FORMAT;
    }

    public final int getHOUR_DIGIT_PAIR() {
        return HOUR_DIGIT_PAIR;
    }

    public final int getHOUR_FIRST_DIGIT() {
        return HOUR_FIRST_DIGIT;
    }

    public final int getHOUR_SECOND_DIGIT() {
        return HOUR_SECOND_DIGIT;
    }

    public final int getLOCKSCREEN_CLOCK_VIEW_LARGE() {
        return LOCKSCREEN_CLOCK_VIEW_LARGE;
    }

    public final int getLOCKSCREEN_CLOCK_VIEW_SMALL() {
        return LOCKSCREEN_CLOCK_VIEW_SMALL;
    }

    public final int getMINUTE_DIGIT_PAIR() {
        return MINUTE_DIGIT_PAIR;
    }

    public final int getMINUTE_FIRST_DIGIT() {
        return MINUTE_FIRST_DIGIT;
    }

    public final int getMINUTE_SECOND_DIGIT() {
        return MINUTE_SECOND_DIGIT;
    }

    public final int getTIME_FULL_FORMAT() {
        return TIME_FULL_FORMAT;
    }

    public final int getWEATHER_CLOCK_ALARM_DND() {
        return WEATHER_CLOCK_ALARM_DND;
    }

    public final int getWEATHER_CLOCK_DATE() {
        return WEATHER_CLOCK_DATE;
    }

    public final int getWEATHER_CLOCK_DATE_BARRIER_BOTTOM() {
        return WEATHER_CLOCK_DATE_BARRIER_BOTTOM;
    }

    public final int getWEATHER_CLOCK_ICON() {
        return WEATHER_CLOCK_ICON;
    }

    public final int getWEATHER_CLOCK_TEMP() {
        return WEATHER_CLOCK_TEMP;
    }

    public final int getWEATHER_CLOCK_TIME() {
        return WEATHER_CLOCK_TIME;
    }
}
