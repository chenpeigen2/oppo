package com.android.systemui.dreams.ui.metrics;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamSetupUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DreamSetupUiEvent[] $VALUES;
    public static final DreamSetupUiEvent DREAM_SETUP_DISMISSED;
    public static final DreamSetupUiEvent DREAM_SETUP_SNOOZED;
    public static final DreamSetupUiEvent DREAM_SETUP_TRIGGERED;
    private final int id;

    static {
        DreamSetupUiEvent dreamSetupUiEvent = new DreamSetupUiEvent("DREAM_SETUP_TRIGGERED", 0, 2630);
        DREAM_SETUP_TRIGGERED = dreamSetupUiEvent;
        DreamSetupUiEvent dreamSetupUiEvent2 = new DreamSetupUiEvent("DREAM_SETUP_COMPLETED", 1, 2631);
        DreamSetupUiEvent dreamSetupUiEvent3 = new DreamSetupUiEvent("DREAM_SETUP_SNOOZED", 2, 2632);
        DREAM_SETUP_SNOOZED = dreamSetupUiEvent3;
        DreamSetupUiEvent dreamSetupUiEvent4 = new DreamSetupUiEvent("DREAM_SETUP_FAILED_PERMANENTLY", 3, 2633);
        DreamSetupUiEvent dreamSetupUiEvent5 = new DreamSetupUiEvent("DREAM_SETUP_SECURITY_CHECK_FAILED", 4, 2634);
        DreamSetupUiEvent dreamSetupUiEvent6 = new DreamSetupUiEvent("DREAM_SETUP_DISMISSED", 5, 2635);
        DREAM_SETUP_DISMISSED = dreamSetupUiEvent6;
        DreamSetupUiEvent[] dreamSetupUiEventArr = {dreamSetupUiEvent, dreamSetupUiEvent2, dreamSetupUiEvent3, dreamSetupUiEvent4, dreamSetupUiEvent5, dreamSetupUiEvent6};
        $VALUES = dreamSetupUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dreamSetupUiEventArr);
    }

    public DreamSetupUiEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DreamSetupUiEvent valueOf(String str) {
        return (DreamSetupUiEvent) Enum.valueOf(DreamSetupUiEvent.class, str);
    }

    public static DreamSetupUiEvent[] values() {
        return (DreamSetupUiEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
