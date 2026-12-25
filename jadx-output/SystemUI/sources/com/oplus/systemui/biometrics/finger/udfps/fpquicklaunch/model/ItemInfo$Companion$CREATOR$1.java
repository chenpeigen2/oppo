package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ItemInfo$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ItemInfo itemInfo = new ItemInfo(0, 0);
        itemInfo.setPackageName(parcel.readString());
        itemInfo.setTitle(parcel.readString());
        itemInfo.setClassName(parcel.readString());
        itemInfo.setShortcutId(parcel.readString());
        itemInfo.setUserId(parcel.readInt());
        itemInfo.setPreviewPosition(parcel.readInt());
        itemInfo.setViewType(parcel.readInt());
        return itemInfo;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return null;
    }
}
