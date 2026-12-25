package com.android.systemui.inputdevice.tutorial.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RequiredHardware {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequiredHardware[] $VALUES;
    public static final RequiredHardware KEYBOARD;
    public static final RequiredHardware TOUCHPAD;

    static {
        RequiredHardware requiredHardware = new RequiredHardware("TOUCHPAD", 0);
        TOUCHPAD = requiredHardware;
        RequiredHardware requiredHardware2 = new RequiredHardware("KEYBOARD", 1);
        KEYBOARD = requiredHardware2;
        RequiredHardware[] requiredHardwareArr = {requiredHardware, requiredHardware2};
        $VALUES = requiredHardwareArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requiredHardwareArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RequiredHardware valueOf(String str) {
        return (RequiredHardware) Enum.valueOf(RequiredHardware.class, str);
    }

    public static RequiredHardware[] values() {
        return (RequiredHardware[]) $VALUES.clone();
    }
}
