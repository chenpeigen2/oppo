package com.oplus.systemui.notification.row.material;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationBlurMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotificationBlurMode[] $VALUES;
    public static final NotificationBlurMode HEADS_UP_MATERIAL_DARK;
    public static final NotificationBlurMode HEADS_UP_MATERIAL_LIGHT;
    public static final NotificationBlurMode NO_BLUR_DARK;
    public static final NotificationBlurMode NO_BLUR_LIGHT;
    public static final NotificationBlurMode SHADE_DARK;
    public static final NotificationBlurMode SHADE_LIGHT;
    public static final NotificationBlurMode UNINITIATED;
    public static final NotificationBlurMode WALLPAPER_A;
    public static final NotificationBlurMode WALLPAPER_B;
    private final boolean light;
    private final boolean noBlur;
    private final boolean shade;

    static {
        NotificationBlurMode notificationBlurMode = new NotificationBlurMode("UNINITIATED", true, false, true, 0);
        UNINITIATED = notificationBlurMode;
        NotificationBlurMode notificationBlurMode2 = new NotificationBlurMode("SHADE_LIGHT", 1, 1 == true ? 1 : 0);
        SHADE_LIGHT = notificationBlurMode2;
        NotificationBlurMode notificationBlurMode3 = new NotificationBlurMode("SHADE_DARK", 2, false);
        SHADE_DARK = notificationBlurMode3;
        NotificationBlurMode notificationBlurMode4 = new NotificationBlurMode("NO_BLUR_LIGHT", true, false, true, 3);
        NO_BLUR_LIGHT = notificationBlurMode4;
        NotificationBlurMode notificationBlurMode5 = new NotificationBlurMode("NO_BLUR_DARK", false, false, true, 4);
        NO_BLUR_DARK = notificationBlurMode5;
        NotificationBlurMode notificationBlurMode6 = new NotificationBlurMode("WALLPAPER_A", true, false, false, 5);
        WALLPAPER_A = notificationBlurMode6;
        NotificationBlurMode notificationBlurMode7 = new NotificationBlurMode("WALLPAPER_B", true, false, false, 6);
        WALLPAPER_B = notificationBlurMode7;
        NotificationBlurMode notificationBlurMode8 = new NotificationBlurMode("HEADS_UP_MATERIAL_LIGHT", true, true, false, 7);
        HEADS_UP_MATERIAL_LIGHT = notificationBlurMode8;
        NotificationBlurMode notificationBlurMode9 = new NotificationBlurMode("HEADS_UP_MATERIAL_DARK", true, true, false, 8);
        HEADS_UP_MATERIAL_DARK = notificationBlurMode9;
        NotificationBlurMode[] notificationBlurModeArr = {notificationBlurMode, notificationBlurMode2, notificationBlurMode3, notificationBlurMode4, notificationBlurMode5, notificationBlurMode6, notificationBlurMode7, notificationBlurMode8, notificationBlurMode9};
        $VALUES = notificationBlurModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notificationBlurModeArr);
    }

    public /* synthetic */ NotificationBlurMode(String str, int i, boolean z) {
        this(str, z, true, false, i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NotificationBlurMode valueOf(String str) {
        return (NotificationBlurMode) Enum.valueOf(NotificationBlurMode.class, str);
    }

    public static NotificationBlurMode[] values() {
        return (NotificationBlurMode[]) $VALUES.clone();
    }

    public final boolean getLight() {
        return this.light;
    }

    public final boolean getNoBlur() {
        return this.noBlur;
    }

    public final boolean getShade() {
        return this.shade;
    }

    public NotificationBlurMode(String str, boolean z, boolean z2, boolean z3, int i) {
        this.light = z;
        this.shade = z2;
        this.noBlur = z3;
    }
}
