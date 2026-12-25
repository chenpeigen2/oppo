package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageType[] $VALUES;
    public static final PageType BLUR;
    public static final PageType MAIN;
    public static final PageType SENSOR_ACTIVITY;
    public static final PageType STUDIO_LOOK;

    static {
        PageType pageType = new PageType("MAIN", 0);
        MAIN = pageType;
        PageType pageType2 = new PageType("BLUR", 1);
        BLUR = pageType2;
        PageType pageType3 = new PageType("STUDIO_LOOK", 2);
        STUDIO_LOOK = pageType3;
        PageType pageType4 = new PageType("SENSOR_ACTIVITY", 3);
        SENSOR_ACTIVITY = pageType4;
        PageType[] pageTypeArr = {pageType, pageType2, pageType3, pageType4};
        $VALUES = pageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }
}
