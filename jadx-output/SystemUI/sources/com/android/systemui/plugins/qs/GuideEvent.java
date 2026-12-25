package com.android.systemui.plugins.qs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GuideEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideEvent[] $VALUES;
    public static final GuideEvent START_LISTENING = new GuideEvent("START_LISTENING", 0);
    public static final GuideEvent STOP_LISTENING = new GuideEvent("STOP_LISTENING", 1);
    public static final GuideEvent NOTIFICATION_PANEL_ENTER = new GuideEvent("NOTIFICATION_PANEL_ENTER", 2);
    public static final GuideEvent NOTIFICATION_PANEL_EXIT = new GuideEvent("NOTIFICATION_PANEL_EXIT", 3);
    public static final GuideEvent QS_PANEL_ENTER = new GuideEvent("QS_PANEL_ENTER", 4);
    public static final GuideEvent QS_PANEL_EXIT = new GuideEvent("QS_PANEL_EXIT", 5);
    public static final GuideEvent HEADS_UP_NOTIFICATION_SHOW = new GuideEvent("HEADS_UP_NOTIFICATION_SHOW", 6);
    public static final GuideEvent HEADS_UP_NOTIFICATION_DISMISS = new GuideEvent("HEADS_UP_NOTIFICATION_DISMISS", 7);
    public static final GuideEvent LAUNCH_APP_ENTER = new GuideEvent("LAUNCH_APP_ENTER", 8);
    public static final GuideEvent LAUNCH_APP_EXIT = new GuideEvent("LAUNCH_APP_EXIT", 9);
    public static final GuideEvent MAIN_USER_CHANGE = new GuideEvent("MAIN_USER_CHANGE", 10);
    public static final GuideEvent SELECT_DIALOG_DISMISS = new GuideEvent("SELECT_DIALOG_DISMISS", 11);
    public static final GuideEvent SUPER_SAVE_MODE_CHANGE = new GuideEvent("SUPER_SAVE_MODE_CHANGE", 12);
    public static final GuideEvent KEYGUARD_DISMISS = new GuideEvent("KEYGUARD_DISMISS", 13);
    public static final GuideEvent SCREEN_OFF = new GuideEvent("SCREEN_OFF", 14);
    public static final GuideEvent SCREEN_DIRECTION_CHANGE = new GuideEvent("SCREEN_DIRECTION_CHANGE", 15);
    public static final GuideEvent PROVISION_COMPLETE = new GuideEvent("PROVISION_COMPLETE", 16);
    public static final GuideEvent SCENARIO_ASSISTANT = new GuideEvent("SCENARIO_ASSISTANT", 17);
    public static final GuideEvent FULLSCREEN_ENTER = new GuideEvent("FULLSCREEN_ENTER", 18);
    public static final GuideEvent FULLSCREEN_EXIT = new GuideEvent("FULLSCREEN_EXIT", 19);

    private static final /* synthetic */ GuideEvent[] $values() {
        return new GuideEvent[]{START_LISTENING, STOP_LISTENING, NOTIFICATION_PANEL_ENTER, NOTIFICATION_PANEL_EXIT, QS_PANEL_ENTER, QS_PANEL_EXIT, HEADS_UP_NOTIFICATION_SHOW, HEADS_UP_NOTIFICATION_DISMISS, LAUNCH_APP_ENTER, LAUNCH_APP_EXIT, MAIN_USER_CHANGE, SELECT_DIALOG_DISMISS, SUPER_SAVE_MODE_CHANGE, KEYGUARD_DISMISS, SCREEN_OFF, SCREEN_DIRECTION_CHANGE, PROVISION_COMPLETE, SCENARIO_ASSISTANT, FULLSCREEN_ENTER, FULLSCREEN_EXIT};
    }

    static {
        GuideEvent[] guideEventArr$values = $values();
        $VALUES = guideEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(guideEventArr$values);
    }

    private GuideEvent(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GuideEvent valueOf(String str) {
        return (GuideEvent) Enum.valueOf(GuideEvent.class, str);
    }

    public static GuideEvent[] values() {
        return (GuideEvent[]) $VALUES.clone();
    }
}
