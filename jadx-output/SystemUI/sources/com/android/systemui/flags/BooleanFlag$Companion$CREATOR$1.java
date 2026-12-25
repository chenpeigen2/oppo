package com.android.systemui.flags;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BooleanFlag$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        return new BooleanFlag$Companion$CREATOR$1$createFromParcel$1(string, string2, parcel.readBoolean(), parcel.readBoolean(), parcel.readBoolean());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new BooleanFlag[i];
    }
}
