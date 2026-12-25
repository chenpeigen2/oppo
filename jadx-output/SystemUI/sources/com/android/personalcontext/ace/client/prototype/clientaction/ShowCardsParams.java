package com.android.personalcontext.ace.client.prototype.clientaction;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ShowCardsParams implements ClientActionParams {
    public static final Parcelable.Creator<ShowCardsParams> CREATOR = new Creator();
    private final String clientSessionId;
    private final Map<String, Bundle> liveDataQueryBundle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readBundle(ShowCardsParams.class.getClassLoader()));
            }
            return new ShowCardsParams(string, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ShowCardsParams[i];
        }
    }

    public ShowCardsParams(String str, Map<String, Bundle> map) {
        this.clientSessionId = str;
        this.liveDataQueryBundle = map;
    }

    public final String component1() {
        return this.clientSessionId;
    }

    public final Map<String, Bundle> component2() {
        return this.liveDataQueryBundle;
    }

    public final ShowCardsParams copy(String str, Map<String, Bundle> map) {
        return new ShowCardsParams(str, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowCardsParams)) {
            return false;
        }
        ShowCardsParams showCardsParams = (ShowCardsParams) obj;
        return Intrinsics.areEqual(this.clientSessionId, showCardsParams.clientSessionId) && Intrinsics.areEqual(this.liveDataQueryBundle, showCardsParams.liveDataQueryBundle);
    }

    public final String getClientSessionId() {
        return this.clientSessionId;
    }

    public final Map<String, Bundle> getLiveDataQueryBundle() {
        return this.liveDataQueryBundle;
    }

    public final int hashCode() {
        return this.liveDataQueryBundle.hashCode() + (this.clientSessionId.hashCode() * 31);
    }

    public String toString() {
        return "ShowCardsParams(clientSessionId=" + this.clientSessionId + ", liveDataQueryBundle=" + this.liveDataQueryBundle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.clientSessionId);
        Map<String, Bundle> map = this.liveDataQueryBundle;
        parcel.writeInt(map.size());
        for (Map.Entry<String, Bundle> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeBundle(entry.getValue());
        }
    }
}
