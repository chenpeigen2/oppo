package com.android.users;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserType implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType CLONED;
    public static final Parcelable.Creator<UserType> CREATOR;
    public static final UserType MAIN;
    public static final UserType PRIVATE;
    public static final UserType SYSTEM_HEADLESS;
    public static final UserType WORK;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return UserType.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new UserType[i];
        }
    }

    static {
        UserType userType = new UserType("MAIN", 0);
        MAIN = userType;
        UserType userType2 = new UserType("WORK", 1);
        WORK = userType2;
        UserType userType3 = new UserType("CLONED", 2);
        CLONED = userType3;
        UserType userType4 = new UserType("PRIVATE", 3);
        PRIVATE = userType4;
        UserType userType5 = new UserType("SYSTEM_HEADLESS", 4);
        SYSTEM_HEADLESS = userType5;
        UserType[] userTypeArr = {userType, userType2, userType3, userType4, userType5};
        $VALUES = userTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userTypeArr);
        CREATOR = new Creator();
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

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
