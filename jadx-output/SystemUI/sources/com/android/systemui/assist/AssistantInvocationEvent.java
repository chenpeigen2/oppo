package com.android.systemui.assist;

import com.android.internal.logging.UiEventLogger;
import com.heytap.accessory.BaseJobAgent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AssistantInvocationEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AssistantInvocationEvent[] $VALUES;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_HOME_LONG_PRESS;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_HOTWORD;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_PHYSICAL_GESTURE;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_POWER_LONG_PRESS;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_QUICK_SEARCH_BAR;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_START_PHYSICAL_GESTURE;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_START_TOUCH_GESTURE;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_START_UNKNOWN;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_STATUS_BAR_ICON;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_TOUCH_GESTURE;
    public static final AssistantInvocationEvent ASSISTANT_INVOCATION_UNKNOWN;
    public static final Companion Companion;
    private final int id;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AssistantInvocationEvent eventFromLegacyInvocationType(int i, boolean z) {
            if (!z) {
                return i != 1 ? i != 2 ? AssistantInvocationEvent.ASSISTANT_INVOCATION_START_UNKNOWN : AssistantInvocationEvent.ASSISTANT_INVOCATION_START_PHYSICAL_GESTURE : AssistantInvocationEvent.ASSISTANT_INVOCATION_START_TOUCH_GESTURE;
            }
            if (i == 10) {
                return AssistantInvocationEvent.ASSISTANT_INVOCATION_STATUS_BAR_ICON;
            }
            switch (i) {
                case 1:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_TOUCH_GESTURE;
                case 2:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_PHYSICAL_GESTURE;
                case 3:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_HOTWORD;
                case 4:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_QUICK_SEARCH_BAR;
                case 5:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_HOME_LONG_PRESS;
                case 6:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_POWER_LONG_PRESS;
                default:
                    return AssistantInvocationEvent.ASSISTANT_INVOCATION_UNKNOWN;
            }
        }
    }

    static {
        AssistantInvocationEvent assistantInvocationEvent = new AssistantInvocationEvent("ASSISTANT_INVOCATION_UNKNOWN", 0, 442);
        ASSISTANT_INVOCATION_UNKNOWN = assistantInvocationEvent;
        AssistantInvocationEvent assistantInvocationEvent2 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_TOUCH_GESTURE", 1, 443);
        ASSISTANT_INVOCATION_TOUCH_GESTURE = assistantInvocationEvent2;
        AssistantInvocationEvent assistantInvocationEvent3 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_TOUCH_GESTURE_ALT", 2, 444);
        AssistantInvocationEvent assistantInvocationEvent4 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_HOTWORD", 3, 445);
        ASSISTANT_INVOCATION_HOTWORD = assistantInvocationEvent4;
        AssistantInvocationEvent assistantInvocationEvent5 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_QUICK_SEARCH_BAR", 4, 446);
        ASSISTANT_INVOCATION_QUICK_SEARCH_BAR = assistantInvocationEvent5;
        AssistantInvocationEvent assistantInvocationEvent6 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_HOME_LONG_PRESS", 5, 447);
        ASSISTANT_INVOCATION_HOME_LONG_PRESS = assistantInvocationEvent6;
        AssistantInvocationEvent assistantInvocationEvent7 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_PHYSICAL_GESTURE", 6, 448);
        ASSISTANT_INVOCATION_PHYSICAL_GESTURE = assistantInvocationEvent7;
        AssistantInvocationEvent assistantInvocationEvent8 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_START_UNKNOWN", 7, 530);
        ASSISTANT_INVOCATION_START_UNKNOWN = assistantInvocationEvent8;
        AssistantInvocationEvent assistantInvocationEvent9 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_START_TOUCH_GESTURE", 8, 531);
        ASSISTANT_INVOCATION_START_TOUCH_GESTURE = assistantInvocationEvent9;
        AssistantInvocationEvent assistantInvocationEvent10 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_START_PHYSICAL_GESTURE", 9, 532);
        ASSISTANT_INVOCATION_START_PHYSICAL_GESTURE = assistantInvocationEvent10;
        AssistantInvocationEvent assistantInvocationEvent11 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_POWER_LONG_PRESS", 10, 758);
        ASSISTANT_INVOCATION_POWER_LONG_PRESS = assistantInvocationEvent11;
        AssistantInvocationEvent assistantInvocationEvent12 = new AssistantInvocationEvent("ASSISTANT_INVOCATION_STATUS_BAR_ICON", 11, BaseJobAgent.ERROR_AGENT_REQUEST_IN_PROGRESS);
        ASSISTANT_INVOCATION_STATUS_BAR_ICON = assistantInvocationEvent12;
        AssistantInvocationEvent[] assistantInvocationEventArr = {assistantInvocationEvent, assistantInvocationEvent2, assistantInvocationEvent3, assistantInvocationEvent4, assistantInvocationEvent5, assistantInvocationEvent6, assistantInvocationEvent7, assistantInvocationEvent8, assistantInvocationEvent9, assistantInvocationEvent10, assistantInvocationEvent11, assistantInvocationEvent12};
        $VALUES = assistantInvocationEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(assistantInvocationEventArr);
        Companion = new Companion();
    }

    public AssistantInvocationEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AssistantInvocationEvent valueOf(String str) {
        return (AssistantInvocationEvent) Enum.valueOf(AssistantInvocationEvent.class, str);
    }

    public static AssistantInvocationEvent[] values() {
        return (AssistantInvocationEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
