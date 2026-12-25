package com.android.systemui.globalactions.shared.model;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlobalActionsEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GlobalActionsEvent[] $VALUES;
    public static final GlobalActionsEvent GA_BUGREPORT_LONG_PRESS;
    public static final GlobalActionsEvent GA_BUGREPORT_PRESS;
    public static final GlobalActionsEvent GA_CLOSE_BACK;
    public static final GlobalActionsEvent GA_CLOSE_TAP_OUTSIDE;
    public static final GlobalActionsEvent GA_CLOSE_TIMEOUT;
    public static final GlobalActionsEvent GA_EMERGENCY_DIALER_PRESS;
    public static final GlobalActionsEvent GA_FEEDBACK_PRESS;
    public static final GlobalActionsEvent GA_LOCKDOWN_PRESS;
    public static final GlobalActionsEvent GA_LOCK_PRESS;
    public static final GlobalActionsEvent GA_OPEN_QS;
    public static final GlobalActionsEvent GA_POWER_MENU_CLOSE;
    public static final GlobalActionsEvent GA_POWER_MENU_OPEN;
    public static final GlobalActionsEvent GA_REBOOT_LONG_PRESS;
    public static final GlobalActionsEvent GA_REBOOT_PRESS;
    public static final GlobalActionsEvent GA_SCREENSHOT_PRESS;
    public static final GlobalActionsEvent GA_SHUTDOWN_LONG_PRESS;
    public static final GlobalActionsEvent GA_SHUTDOWN_PRESS;
    public static final GlobalActionsEvent GA_STANDBY_PRESS;
    public static final GlobalActionsEvent GA_SYSTEM_UPDATE_PRESS;
    private final int id;

    static {
        GlobalActionsEvent globalActionsEvent = new GlobalActionsEvent("GA_POWER_MENU_OPEN", 0, 337);
        GA_POWER_MENU_OPEN = globalActionsEvent;
        GlobalActionsEvent globalActionsEvent2 = new GlobalActionsEvent("GA_POWER_MENU_CLOSE", 1, 471);
        GA_POWER_MENU_CLOSE = globalActionsEvent2;
        GlobalActionsEvent globalActionsEvent3 = new GlobalActionsEvent("GA_BUGREPORT_PRESS", 2, 344);
        GA_BUGREPORT_PRESS = globalActionsEvent3;
        GlobalActionsEvent globalActionsEvent4 = new GlobalActionsEvent("GA_BUGREPORT_LONG_PRESS", 3, 345);
        GA_BUGREPORT_LONG_PRESS = globalActionsEvent4;
        GlobalActionsEvent globalActionsEvent5 = new GlobalActionsEvent("GA_EMERGENCY_DIALER_PRESS", 4, 346);
        GA_EMERGENCY_DIALER_PRESS = globalActionsEvent5;
        GlobalActionsEvent globalActionsEvent6 = new GlobalActionsEvent("GA_SCREENSHOT_PRESS", 5, 347);
        GA_SCREENSHOT_PRESS = globalActionsEvent6;
        GlobalActionsEvent globalActionsEvent7 = new GlobalActionsEvent("GA_SCREENSHOT_LONG_PRESS", 6, 348);
        GlobalActionsEvent globalActionsEvent8 = new GlobalActionsEvent("GA_SHUTDOWN_PRESS", 7, 802);
        GA_SHUTDOWN_PRESS = globalActionsEvent8;
        GlobalActionsEvent globalActionsEvent9 = new GlobalActionsEvent("GA_SHUTDOWN_LONG_PRESS", 8, 803);
        GA_SHUTDOWN_LONG_PRESS = globalActionsEvent9;
        GlobalActionsEvent globalActionsEvent10 = new GlobalActionsEvent("GA_REBOOT_PRESS", 9, 349);
        GA_REBOOT_PRESS = globalActionsEvent10;
        GlobalActionsEvent globalActionsEvent11 = new GlobalActionsEvent("GA_REBOOT_LONG_PRESS", 10, 804);
        GA_REBOOT_LONG_PRESS = globalActionsEvent11;
        GlobalActionsEvent globalActionsEvent12 = new GlobalActionsEvent("GA_LOCKDOWN_PRESS", 11, 354);
        GA_LOCKDOWN_PRESS = globalActionsEvent12;
        GlobalActionsEvent globalActionsEvent13 = new GlobalActionsEvent("GA_OPEN_QS", 12, 805);
        GA_OPEN_QS = globalActionsEvent13;
        GlobalActionsEvent globalActionsEvent14 = new GlobalActionsEvent("GA_OPEN_POWER_VOLUP", 13, 806);
        GlobalActionsEvent globalActionsEvent15 = new GlobalActionsEvent("GA_OPEN_LONG_PRESS_POWER", 14, 807);
        GlobalActionsEvent globalActionsEvent16 = new GlobalActionsEvent("GA_CLOSE_LONG_PRESS_POWER", 15, 808);
        GlobalActionsEvent globalActionsEvent17 = new GlobalActionsEvent("GA_CLOSE_BACK", 16, 809);
        GA_CLOSE_BACK = globalActionsEvent17;
        GlobalActionsEvent globalActionsEvent18 = new GlobalActionsEvent("GA_CLOSE_TAP_OUTSIDE", 17, 810);
        GA_CLOSE_TAP_OUTSIDE = globalActionsEvent18;
        GlobalActionsEvent globalActionsEvent19 = new GlobalActionsEvent("GA_CLOSE_POWER_VOLUP", 18, 811);
        GlobalActionsEvent globalActionsEvent20 = new GlobalActionsEvent("GA_SYSTEM_UPDATE_PRESS", 19, 1716);
        GA_SYSTEM_UPDATE_PRESS = globalActionsEvent20;
        GlobalActionsEvent globalActionsEvent21 = new GlobalActionsEvent("GA_CLOSE_TIMEOUT", 20, 2148);
        GA_CLOSE_TIMEOUT = globalActionsEvent21;
        GlobalActionsEvent globalActionsEvent22 = new GlobalActionsEvent("GA_STANDBY_PRESS", 21, 2210);
        GA_STANDBY_PRESS = globalActionsEvent22;
        GlobalActionsEvent globalActionsEvent23 = new GlobalActionsEvent("GA_LOCK_PRESS", 22, 2402);
        GA_LOCK_PRESS = globalActionsEvent23;
        GlobalActionsEvent globalActionsEvent24 = new GlobalActionsEvent("GA_FEEDBACK_PRESS", 23, 2509);
        GA_FEEDBACK_PRESS = globalActionsEvent24;
        GlobalActionsEvent[] globalActionsEventArr = {globalActionsEvent, globalActionsEvent2, globalActionsEvent3, globalActionsEvent4, globalActionsEvent5, globalActionsEvent6, globalActionsEvent7, globalActionsEvent8, globalActionsEvent9, globalActionsEvent10, globalActionsEvent11, globalActionsEvent12, globalActionsEvent13, globalActionsEvent14, globalActionsEvent15, globalActionsEvent16, globalActionsEvent17, globalActionsEvent18, globalActionsEvent19, globalActionsEvent20, globalActionsEvent21, globalActionsEvent22, globalActionsEvent23, globalActionsEvent24};
        $VALUES = globalActionsEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(globalActionsEventArr);
    }

    public GlobalActionsEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GlobalActionsEvent valueOf(String str) {
        return (GlobalActionsEvent) Enum.valueOf(GlobalActionsEvent.class, str);
    }

    public static GlobalActionsEvent[] values() {
        return (GlobalActionsEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
