package com.android.settingslib.bluetooth.devicesettings;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToggleInfo implements Parcelable {
    public static final Parcelable.Creator<ToggleInfo> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public Bitmap mIcon;
    public String mLabel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.ToggleInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            Bitmap bitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
            Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
            ToggleInfo toggleInfo = new ToggleInfo();
            if (string == null) {
                Path$$ExternalSyntheticBUOutline0.m("Label must be set");
                return null;
            }
            if (bitmap == null) {
                Path$$ExternalSyntheticBUOutline0.m("Icon must be set");
                return null;
            }
            toggleInfo.mLabel = string;
            toggleInfo.mIcon = bitmap;
            toggleInfo.mExtras = bundle;
            VarHandle.storeStoreFence();
            return toggleInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ToggleInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Bitmap getIcon() {
        return this.mIcon;
    }

    public String getLabel() {
        return this.mLabel;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mLabel);
        parcel.writeParcelable(this.mIcon, i);
        parcel.writeBundle(this.mExtras);
    }
}
