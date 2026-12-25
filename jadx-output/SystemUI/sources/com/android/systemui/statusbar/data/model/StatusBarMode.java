package com.android.systemui.statusbar.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarMode[] $VALUES;
    public static final StatusBarMode LIGHTS_OUT;
    public static final StatusBarMode LIGHTS_OUT_TRANSPARENT;
    public static final StatusBarMode OPAQUE_DARK;
    public static final StatusBarMode SEMI_TRANSPARENT;
    public static final StatusBarMode SHADOW;
    public static final StatusBarMode TRANSPARENT;

    static {
        StatusBarMode statusBarMode = new StatusBarMode("SEMI_TRANSPARENT", 0);
        SEMI_TRANSPARENT = statusBarMode;
        StatusBarMode statusBarMode2 = new StatusBarMode("LIGHTS_OUT", 1);
        LIGHTS_OUT = statusBarMode2;
        StatusBarMode statusBarMode3 = new StatusBarMode("LIGHTS_OUT_TRANSPARENT", 2);
        LIGHTS_OUT_TRANSPARENT = statusBarMode3;
        StatusBarMode statusBarMode4 = new StatusBarMode("OPAQUE_DARK", 3);
        OPAQUE_DARK = statusBarMode4;
        StatusBarMode statusBarMode5 = new StatusBarMode("OPAQUE_LIGHT", 4);
        StatusBarMode statusBarMode6 = new StatusBarMode("TRANSPARENT", 5);
        TRANSPARENT = statusBarMode6;
        StatusBarMode statusBarMode7 = new StatusBarMode("SHADOW", 6);
        SHADOW = statusBarMode7;
        StatusBarMode[] statusBarModeArr = {statusBarMode, statusBarMode2, statusBarMode3, statusBarMode4, statusBarMode5, statusBarMode6, statusBarMode7};
        $VALUES = statusBarModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarModeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StatusBarMode valueOf(String str) {
        return (StatusBarMode) Enum.valueOf(StatusBarMode.class, str);
    }

    public static StatusBarMode[] values() {
        return (StatusBarMode[]) $VALUES.clone();
    }
}
