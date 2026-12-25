package com.coui.component.responsiveui.layoutgrid;

import com.android.systemui.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MarginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MarginType[] $VALUES;
    public static final MarginType MARGIN_LARGE;
    public static final MarginType MARGIN_SMALL;
    private final int[] resId;

    static {
        MarginType marginType = new MarginType("MARGIN_SMALL", 0, R.dimen.layout_grid_margin_compat_small, R.dimen.layout_grid_margin_medium_small, R.dimen.layout_grid_margin_expanded_small);
        MARGIN_SMALL = marginType;
        MarginType marginType2 = new MarginType("MARGIN_LARGE", 1, R.dimen.layout_grid_margin_compat_large, R.dimen.layout_grid_margin_medium_large, R.dimen.layout_grid_margin_expanded_large);
        MARGIN_LARGE = marginType2;
        MarginType[] marginTypeArr = {marginType, marginType2};
        $VALUES = marginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(marginTypeArr);
    }

    public MarginType(String str, int i, int i2, int i3, int i4) {
        this.resId = new int[]{i2, i3, i4};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MarginType valueOf(String str) {
        return (MarginType) Enum.valueOf(MarginType.class, str);
    }

    public static MarginType[] values() {
        return (MarginType[]) $VALUES.clone();
    }

    public final int[] resId() {
        return this.resId;
    }
}
