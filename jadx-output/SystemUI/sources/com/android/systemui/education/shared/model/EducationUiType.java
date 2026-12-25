package com.android.systemui.education.shared.model;

import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EducationUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EducationUiType[] $VALUES;
    public static final EducationUiType Notification;
    public static final EducationUiType Toast;

    static {
        EducationUiType educationUiType = new EducationUiType("Toast", 0);
        Toast = educationUiType;
        EducationUiType educationUiType2 = new EducationUiType(LogUtil.TAG_NOTIFICATION, 1);
        Notification = educationUiType2;
        EducationUiType[] educationUiTypeArr = {educationUiType, educationUiType2};
        $VALUES = educationUiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(educationUiTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EducationUiType valueOf(String str) {
        return (EducationUiType) Enum.valueOf(EducationUiType.class, str);
    }

    public static EducationUiType[] values() {
        return (EducationUiType[]) $VALUES.clone();
    }
}
