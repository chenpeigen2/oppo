package com.android.systemui.shade.ui.composable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeader$LayoutId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShadeHeader$LayoutId[] $VALUES;
    public static final ShadeHeader$LayoutId EndContent;
    public static final ShadeHeader$LayoutId StartContent;

    static {
        ShadeHeader$LayoutId shadeHeader$LayoutId = new ShadeHeader$LayoutId("StartContent", 0);
        StartContent = shadeHeader$LayoutId;
        ShadeHeader$LayoutId shadeHeader$LayoutId2 = new ShadeHeader$LayoutId("EndContent", 1);
        EndContent = shadeHeader$LayoutId2;
        ShadeHeader$LayoutId[] shadeHeader$LayoutIdArr = {shadeHeader$LayoutId, shadeHeader$LayoutId2};
        $VALUES = shadeHeader$LayoutIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shadeHeader$LayoutIdArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShadeHeader$LayoutId valueOf(String str) {
        return (ShadeHeader$LayoutId) Enum.valueOf(ShadeHeader$LayoutId.class, str);
    }

    public static ShadeHeader$LayoutId[] values() {
        return (ShadeHeader$LayoutId[]) $VALUES.clone();
    }
}
