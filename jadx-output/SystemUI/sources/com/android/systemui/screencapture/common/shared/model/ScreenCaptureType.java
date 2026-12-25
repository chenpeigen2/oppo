package com.android.systemui.screencapture.common.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenCaptureType[] $VALUES;
    public static final ScreenCaptureType CAST;
    public static final ScreenCaptureType RECORD;
    public static final ScreenCaptureType SHARE_SCREEN;

    static {
        ScreenCaptureType screenCaptureType = new ScreenCaptureType("CAST", 0);
        CAST = screenCaptureType;
        ScreenCaptureType screenCaptureType2 = new ScreenCaptureType("RECORD", 1);
        RECORD = screenCaptureType2;
        ScreenCaptureType screenCaptureType3 = new ScreenCaptureType("SHARE_SCREEN", 2);
        SHARE_SCREEN = screenCaptureType3;
        ScreenCaptureType[] screenCaptureTypeArr = {screenCaptureType, screenCaptureType2, screenCaptureType3};
        $VALUES = screenCaptureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenCaptureTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenCaptureType valueOf(String str) {
        return (ScreenCaptureType) Enum.valueOf(ScreenCaptureType.class, str);
    }

    public static ScreenCaptureType[] values() {
        return (ScreenCaptureType[]) $VALUES.clone();
    }
}
