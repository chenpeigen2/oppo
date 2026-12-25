package com.android.systemui.screencapture.record.largescreen.ui.compose;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PointerDevice {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PointerDevice[] $VALUES;
    public static final PointerDevice Mouse;
    public static final PointerDevice Other;
    public static final PointerDevice Stylus;
    public static final PointerDevice Touchpad;
    public static final PointerDevice Touchscreen;

    static {
        PointerDevice pointerDevice = new PointerDevice("Mouse", 0);
        Mouse = pointerDevice;
        PointerDevice pointerDevice2 = new PointerDevice("Touchpad", 1);
        Touchpad = pointerDevice2;
        PointerDevice pointerDevice3 = new PointerDevice("Touchscreen", 2);
        Touchscreen = pointerDevice3;
        PointerDevice pointerDevice4 = new PointerDevice("Stylus", 3);
        Stylus = pointerDevice4;
        PointerDevice pointerDevice5 = new PointerDevice("Other", 4);
        Other = pointerDevice5;
        PointerDevice[] pointerDeviceArr = {pointerDevice, pointerDevice2, pointerDevice3, pointerDevice4, pointerDevice5};
        $VALUES = pointerDeviceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pointerDeviceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PointerDevice valueOf(String str) {
        return (PointerDevice) Enum.valueOf(PointerDevice.class, str);
    }

    public static PointerDevice[] values() {
        return (PointerDevice[]) $VALUES.clone();
    }
}
