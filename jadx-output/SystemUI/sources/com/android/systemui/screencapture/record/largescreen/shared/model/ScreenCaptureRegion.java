package com.android.systemui.screencapture.record.largescreen.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRegion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenCaptureRegion[] $VALUES;
    public static final ScreenCaptureRegion APP_WINDOW;
    public static final ScreenCaptureRegion FULLSCREEN;
    public static final ScreenCaptureRegion PARTIAL;

    static {
        ScreenCaptureRegion screenCaptureRegion = new ScreenCaptureRegion("FULLSCREEN", 0);
        FULLSCREEN = screenCaptureRegion;
        ScreenCaptureRegion screenCaptureRegion2 = new ScreenCaptureRegion("PARTIAL", 1);
        PARTIAL = screenCaptureRegion2;
        ScreenCaptureRegion screenCaptureRegion3 = new ScreenCaptureRegion("APP_WINDOW", 2);
        APP_WINDOW = screenCaptureRegion3;
        ScreenCaptureRegion[] screenCaptureRegionArr = {screenCaptureRegion, screenCaptureRegion2, screenCaptureRegion3};
        $VALUES = screenCaptureRegionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenCaptureRegionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenCaptureRegion valueOf(String str) {
        return (ScreenCaptureRegion) Enum.valueOf(ScreenCaptureRegion.class, str);
    }

    public static ScreenCaptureRegion[] values() {
        return (ScreenCaptureRegion[]) $VALUES.clone();
    }
}
