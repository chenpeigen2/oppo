package com.android.personalcontext.ace.client.prototype.clientaction;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharePhotoParams implements ClientActionParams {
    public static final Parcelable.Creator<SharePhotoParams> CREATOR = new Creator();
    private final String query;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new SharePhotoParams(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SharePhotoParams[i];
        }
    }

    public SharePhotoParams(String str) {
        this.query = str;
    }

    public final String component1() {
        return this.query;
    }

    public final SharePhotoParams copy(String str) {
        return new SharePhotoParams(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SharePhotoParams) && Intrinsics.areEqual(this.query, ((SharePhotoParams) obj).query);
    }

    public final String getQuery() {
        return this.query;
    }

    public final int hashCode() {
        return this.query.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("SharePhotoParams(query=", this.query, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.query);
    }
}
