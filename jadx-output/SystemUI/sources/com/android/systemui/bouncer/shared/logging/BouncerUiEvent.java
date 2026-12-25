package com.android.systemui.bouncer.shared.logging;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BouncerUiEvent[] $VALUES;
    public static final BouncerUiEvent ALTERNATE_BOUNCER_SHOWN;
    public static final BouncerUiEvent BOUNCER_FAILURE_PASSWORD;
    public static final BouncerUiEvent BOUNCER_FAILURE_PATTERN;
    public static final BouncerUiEvent BOUNCER_FAILURE_PIN;
    public static final BouncerUiEvent BOUNCER_PASSWORD_FAILURE;
    public static final BouncerUiEvent BOUNCER_PASSWORD_SUCCESS;
    public static final BouncerUiEvent BOUNCER_SUCCESS_PASSWORD;
    public static final BouncerUiEvent BOUNCER_SUCCESS_PATTERN;
    public static final BouncerUiEvent BOUNCER_SUCCESS_PIN;
    private final int _id;

    static {
        BouncerUiEvent bouncerUiEvent = new BouncerUiEvent("BOUNCER_DISMISS_EXTENDED_ACCESS", 0, 413);
        BouncerUiEvent bouncerUiEvent2 = new BouncerUiEvent("BOUNCER_PASSWORD_SUCCESS", 1, 418);
        BOUNCER_PASSWORD_SUCCESS = bouncerUiEvent2;
        BouncerUiEvent bouncerUiEvent3 = new BouncerUiEvent("BOUNCER_PASSWORD_FAILURE", 2, 419);
        BOUNCER_PASSWORD_FAILURE = bouncerUiEvent3;
        BouncerUiEvent bouncerUiEvent4 = new BouncerUiEvent("ALTERNATE_BOUNCER_SHOWN", 3, 2577);
        ALTERNATE_BOUNCER_SHOWN = bouncerUiEvent4;
        BouncerUiEvent bouncerUiEvent5 = new BouncerUiEvent("BOUNCER_SUCCESS_PASSWORD", 4, 2578);
        BOUNCER_SUCCESS_PASSWORD = bouncerUiEvent5;
        BouncerUiEvent bouncerUiEvent6 = new BouncerUiEvent("BOUNCER_SUCCESS_PIN", 5, 2579);
        BOUNCER_SUCCESS_PIN = bouncerUiEvent6;
        BouncerUiEvent bouncerUiEvent7 = new BouncerUiEvent("BOUNCER_SUCCESS_PATTERN", 6, 2580);
        BOUNCER_SUCCESS_PATTERN = bouncerUiEvent7;
        BouncerUiEvent bouncerUiEvent8 = new BouncerUiEvent("BOUNCER_FAILURE_PASSWORD", 7, 2581);
        BOUNCER_FAILURE_PASSWORD = bouncerUiEvent8;
        BouncerUiEvent bouncerUiEvent9 = new BouncerUiEvent("BOUNCER_FAILURE_PIN", 8, 2582);
        BOUNCER_FAILURE_PIN = bouncerUiEvent9;
        BouncerUiEvent bouncerUiEvent10 = new BouncerUiEvent("BOUNCER_FAILURE_PATTERN", 9, 2583);
        BOUNCER_FAILURE_PATTERN = bouncerUiEvent10;
        BouncerUiEvent[] bouncerUiEventArr = {bouncerUiEvent, bouncerUiEvent2, bouncerUiEvent3, bouncerUiEvent4, bouncerUiEvent5, bouncerUiEvent6, bouncerUiEvent7, bouncerUiEvent8, bouncerUiEvent9, bouncerUiEvent10};
        $VALUES = bouncerUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bouncerUiEventArr);
    }

    public BouncerUiEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BouncerUiEvent valueOf(String str) {
        return (BouncerUiEvent) Enum.valueOf(BouncerUiEvent.class, str);
    }

    public static BouncerUiEvent[] values() {
        return (BouncerUiEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
