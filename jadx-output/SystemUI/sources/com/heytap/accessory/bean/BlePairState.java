package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BlePairState implements Parcelable {
    public static final Parcelable.Creator<BlePairState> CREATOR = new Parcelable.Creator<BlePairState>() { // from class: com.heytap.accessory.bean.BlePairState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlePairState createFromParcel(Parcel parcel) {
            return new BlePairState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlePairState[] newArray(int i) {
            return new BlePairState[i];
        }
    };
    private String mMac;
    private PairState mPairState;

    public BlePairState(Parcel parcel) {
        this.mPairState = (PairState) parcel.readParcelable(PairState.class.getClassLoader());
        this.mMac = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMac() {
        return this.mMac;
    }

    public boolean isPaired() {
        PairState pairState = this.mPairState;
        if (pairState != null) {
            return pairState.isPaired();
        }
        return false;
    }

    public void setMac(String str) {
        this.mMac = str;
    }

    public void setPaired(boolean z) {
        this.mPairState.setPaired(z);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mPairState, i);
        parcel.writeString(this.mMac);
    }

    public BlePairState() {
        this.mPairState = new PairState();
    }
}
