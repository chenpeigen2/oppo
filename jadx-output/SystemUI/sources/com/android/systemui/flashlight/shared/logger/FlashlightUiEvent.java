package com.android.systemui.flashlight.shared.logger;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashlightUiEvent[] $VALUES;
    public static final FlashlightUiEvent FLASHLIGHT_SLIDER_SET_LEVEL;
    private final int eventId = 2285;

    static {
        FlashlightUiEvent flashlightUiEvent = new FlashlightUiEvent();
        FLASHLIGHT_SLIDER_SET_LEVEL = flashlightUiEvent;
        FlashlightUiEvent[] flashlightUiEventArr = {flashlightUiEvent};
        $VALUES = flashlightUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashlightUiEventArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FlashlightUiEvent valueOf(String str) {
        return (FlashlightUiEvent) Enum.valueOf(FlashlightUiEvent.class, str);
    }

    public static FlashlightUiEvent[] values() {
        return (FlashlightUiEvent[]) $VALUES.clone();
    }

    public final int getEventId() {
        return this.eventId;
    }

    public int getId() {
        return this.eventId;
    }
}
