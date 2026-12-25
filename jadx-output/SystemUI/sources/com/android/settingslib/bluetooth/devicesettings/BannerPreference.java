package com.android.settingslib.bluetooth.devicesettings;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BannerPreference extends DeviceSettingPreference implements Parcelable {
    public static final Parcelable.Creator<BannerPreference> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public DeviceSettingIcon mIcon;
    public String mMessage;
    public ButtonInfo mNegativeButtonInfo;
    public ButtonInfo mPositiveButtonInfo;
    public String mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.BannerPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return BannerPreference.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BannerPreference[i];
        }
    }

    public static BannerPreference readFromParcel(Parcel parcel) {
        String string = parcel.readString();
        String string2 = parcel.readString();
        DeviceSettingIcon deviceSettingIcon = DeviceSettingIcon.NO_ICON;
        DeviceSettingIcon deviceSettingIcon2 = new DeviceSettingIcon(parcel.readInt(), (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader()), parcel.readBundle(Bundle.class.getClassLoader()));
        ButtonInfo buttonInfo = (ButtonInfo) parcel.readParcelable(ButtonInfo.class.getClassLoader());
        ButtonInfo buttonInfo2 = (ButtonInfo) parcel.readParcelable(ButtonInfo.class.getClassLoader());
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        BannerPreference bannerPreference = new BannerPreference(5);
        if (string == null) {
            Path$$ExternalSyntheticBUOutline0.m("Title must be set");
            return null;
        }
        if (string2 == null) {
            Path$$ExternalSyntheticBUOutline0.m("Message must be set");
            return null;
        }
        bannerPreference.mTitle = string;
        bannerPreference.mMessage = string2;
        bannerPreference.mIcon = deviceSettingIcon2;
        bannerPreference.mPositiveButtonInfo = buttonInfo;
        bannerPreference.mNegativeButtonInfo = buttonInfo2;
        bannerPreference.mExtras = bundle;
        VarHandle.storeStoreFence();
        return bannerPreference;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public DeviceSettingIcon getIcon() {
        return this.mIcon;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public ButtonInfo getNegativeButtonInfo() {
        return this.mNegativeButtonInfo;
    }

    public ButtonInfo getPositiveButtonInfo() {
        return this.mPositiveButtonInfo;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreference, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mMessage);
        this.mIcon.writeToParcel(parcel, i);
        parcel.writeParcelable(this.mPositiveButtonInfo, i);
        parcel.writeParcelable(this.mNegativeButtonInfo, i);
        parcel.writeBundle(this.mExtras);
    }
}
