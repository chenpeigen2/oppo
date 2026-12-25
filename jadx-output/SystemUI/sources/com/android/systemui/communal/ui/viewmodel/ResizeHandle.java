package com.android.systemui.communal.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeHandle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResizeHandle[] $VALUES;
    public static final ResizeHandle BOTTOM;
    public static final ResizeHandle TOP;

    static {
        ResizeHandle resizeHandle = new ResizeHandle("TOP", 0);
        TOP = resizeHandle;
        ResizeHandle resizeHandle2 = new ResizeHandle("BOTTOM", 1);
        BOTTOM = resizeHandle2;
        ResizeHandle[] resizeHandleArr = {resizeHandle, resizeHandle2};
        $VALUES = resizeHandleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resizeHandleArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ResizeHandle valueOf(String str) {
        return (ResizeHandle) Enum.valueOf(ResizeHandle.class, str);
    }

    public static ResizeHandle[] values() {
        return (ResizeHandle[]) $VALUES.clone();
    }
}
