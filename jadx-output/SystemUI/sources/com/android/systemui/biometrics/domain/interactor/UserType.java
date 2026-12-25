package com.android.systemui.biometrics.domain.interactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class UserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType MANAGED_PROFILE;
    public static final UserType PRIMARY;
    public static final UserType SECONDARY;

    static {
        UserType userType = new UserType("PRIMARY", 0);
        PRIMARY = userType;
        UserType userType2 = new UserType("MANAGED_PROFILE", 1);
        MANAGED_PROFILE = userType2;
        UserType userType3 = new UserType("SECONDARY", 2);
        SECONDARY = userType3;
        UserType[] userTypeArr = {userType, userType2, userType3};
        $VALUES = userTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UserType valueOf(String str) {
        return (UserType) Enum.valueOf(UserType.class, str);
    }

    public static UserType[] values() {
        return (UserType[]) $VALUES.clone();
    }
}
