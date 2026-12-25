package com.android.systemui.scene.shared.model;

import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeEducationElement {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DualShadeEducationElement[] $VALUES;
    public static final DualShadeEducationElement Notifications;
    public static final DualShadeEducationElement QuickSettings;

    static {
        DualShadeEducationElement dualShadeEducationElement = new DualShadeEducationElement("Notifications", 0);
        Notifications = dualShadeEducationElement;
        DualShadeEducationElement dualShadeEducationElement2 = new DualShadeEducationElement(LogUtil.TAG_QS, 1);
        QuickSettings = dualShadeEducationElement2;
        DualShadeEducationElement[] dualShadeEducationElementArr = {dualShadeEducationElement, dualShadeEducationElement2};
        $VALUES = dualShadeEducationElementArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dualShadeEducationElementArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DualShadeEducationElement valueOf(String str) {
        return (DualShadeEducationElement) Enum.valueOf(DualShadeEducationElement.class, str);
    }

    public static DualShadeEducationElement[] values() {
        return (DualShadeEducationElement[]) $VALUES.clone();
    }
}
