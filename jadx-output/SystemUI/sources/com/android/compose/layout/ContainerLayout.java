package com.android.compose.layout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerLayout {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerLayout[] $VALUES;
    public static final ContainerLayout HORIZONTAL;
    public static final ContainerLayout VERTICAL;

    static {
        ContainerLayout containerLayout = new ContainerLayout("HORIZONTAL", 0);
        HORIZONTAL = containerLayout;
        ContainerLayout containerLayout2 = new ContainerLayout("VERTICAL", 1);
        VERTICAL = containerLayout2;
        ContainerLayout[] containerLayoutArr = {containerLayout, containerLayout2};
        $VALUES = containerLayoutArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerLayoutArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ContainerLayout valueOf(String str) {
        return (ContainerLayout) Enum.valueOf(ContainerLayout.class, str);
    }

    public static ContainerLayout[] values() {
        return (ContainerLayout[]) $VALUES.clone();
    }
}
