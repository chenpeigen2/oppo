package com.android.settingslib.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.settingslib.widget.BannerMessagePreferenceGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BannerMessagePreferenceGroup$SavedState$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new BannerMessagePreferenceGroup.SavedState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new BannerMessagePreferenceGroup.SavedState[i];
    }
}
