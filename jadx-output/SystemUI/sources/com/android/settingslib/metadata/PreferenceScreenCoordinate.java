package com.android.settingslib.metadata;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PreferenceScreenCoordinate implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private final Bundle args;
    private final KeyParameters keyParameters;
    private final String screenKey;

    public PreferenceScreenCoordinate(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.screenKey = string;
        if (!CatalystFlagProviderFactory.INSTANCE.catalystUseKeyParameters()) {
            this.args = parcel.readBundle(getClass().getClassLoader());
            this.keyParameters = null;
        } else {
            String string2 = parcel.readString();
            this.keyParameters = string2 != null ? new KeyParameters(MapStringsKt.deserializeToMap(string2)) : null;
            this.args = null;
        }
    }

    @Deprecated
    public static /* synthetic */ void getArgs$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        PreferenceScreenCoordinate preferenceScreenCoordinate = (PreferenceScreenCoordinate) obj;
        return Intrinsics.areEqual(this.screenKey, preferenceScreenCoordinate.screenKey) && BundlesKt.contentEquals(this.args, preferenceScreenCoordinate.args) && Intrinsics.areEqual(this.keyParameters, preferenceScreenCoordinate.keyParameters);
    }

    public final Bundle getArgs() {
        return this.args;
    }

    public final KeyParameters getKeyParameters() {
        return this.keyParameters;
    }

    public final String getScreenKey() {
        return this.screenKey;
    }

    public final int hashCode() {
        return this.screenKey.hashCode();
    }

    public String toString() {
        return "PreferenceCoordinate(screenKey=" + this.screenKey + ", keyParameters=" + this.keyParameters + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.screenKey);
        if (!CatalystFlagProviderFactory.INSTANCE.catalystUseKeyParameters()) {
            parcel.writeBundle(this.args);
        } else {
            KeyParameters keyParameters = this.keyParameters;
            parcel.writeString(keyParameters != null ? keyParameters.toParametersString() : null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public PreferenceScreenCoordinate createFromParcel(Parcel parcel) {
            return new PreferenceScreenCoordinate(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PreferenceScreenCoordinate[] newArray(int i) {
            return new PreferenceScreenCoordinate[i];
        }
    }

    @Deprecated
    public PreferenceScreenCoordinate(String str, Bundle bundle) {
        this.screenKey = str;
        this.args = bundle;
        this.keyParameters = null;
    }

    public PreferenceScreenCoordinate(String str, KeyParameters keyParameters) {
        this.screenKey = str;
        this.keyParameters = keyParameters;
        this.args = null;
    }

    public PreferenceScreenCoordinate(String str) {
        this.screenKey = str;
        this.args = null;
        this.keyParameters = null;
    }
}
