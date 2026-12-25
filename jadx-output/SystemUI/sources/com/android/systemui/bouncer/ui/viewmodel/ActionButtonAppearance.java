package com.android.systemui.bouncer.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionButtonAppearance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionButtonAppearance[] $VALUES;
    public static final ActionButtonAppearance Hidden;
    public static final ActionButtonAppearance Shown;
    public static final ActionButtonAppearance Subtle;

    static {
        ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance("Hidden", 0);
        Hidden = actionButtonAppearance;
        ActionButtonAppearance actionButtonAppearance2 = new ActionButtonAppearance("Subtle", 1);
        Subtle = actionButtonAppearance2;
        ActionButtonAppearance actionButtonAppearance3 = new ActionButtonAppearance("Shown", 2);
        Shown = actionButtonAppearance3;
        ActionButtonAppearance[] actionButtonAppearanceArr = {actionButtonAppearance, actionButtonAppearance2, actionButtonAppearance3};
        $VALUES = actionButtonAppearanceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionButtonAppearanceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ActionButtonAppearance valueOf(String str) {
        return (ActionButtonAppearance) Enum.valueOf(ActionButtonAppearance.class, str);
    }

    public static ActionButtonAppearance[] values() {
        return (ActionButtonAppearance[]) $VALUES.clone();
    }
}
