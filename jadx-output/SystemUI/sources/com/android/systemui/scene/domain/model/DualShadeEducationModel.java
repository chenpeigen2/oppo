package com.android.systemui.scene.domain.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeEducationModel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DualShadeEducationModel[] $VALUES;
    public static final DualShadeEducationModel ForNotificationsShade;
    public static final DualShadeEducationModel ForQuickSettingsShade;
    public static final DualShadeEducationModel None;

    static {
        DualShadeEducationModel dualShadeEducationModel = new DualShadeEducationModel("None", 0);
        None = dualShadeEducationModel;
        DualShadeEducationModel dualShadeEducationModel2 = new DualShadeEducationModel("ForNotificationsShade", 1);
        ForNotificationsShade = dualShadeEducationModel2;
        DualShadeEducationModel dualShadeEducationModel3 = new DualShadeEducationModel("ForQuickSettingsShade", 2);
        ForQuickSettingsShade = dualShadeEducationModel3;
        DualShadeEducationModel[] dualShadeEducationModelArr = {dualShadeEducationModel, dualShadeEducationModel2, dualShadeEducationModel3};
        $VALUES = dualShadeEducationModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dualShadeEducationModelArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DualShadeEducationModel valueOf(String str) {
        return (DualShadeEducationModel) Enum.valueOf(DualShadeEducationModel.class, str);
    }

    public static DualShadeEducationModel[] values() {
        return (DualShadeEducationModel[]) $VALUES.clone();
    }
}
