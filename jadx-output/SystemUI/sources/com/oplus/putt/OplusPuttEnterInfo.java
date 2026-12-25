package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPuttEnterInfo implements Parcelable {
    public static final Parcelable.Creator<OplusPuttEnterInfo> CREATOR = new Parcelable.Creator<OplusPuttEnterInfo>() { // from class: com.oplus.putt.OplusPuttEnterInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusPuttEnterInfo createFromParcel(Parcel parcel) {
            return new OplusPuttEnterInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusPuttEnterInfo[] newArray(int i) {
            return new OplusPuttEnterInfo[i];
        }
    };
    public int puttDisplayId;

    public OplusPuttEnterInfo(Parcel parcel) {
        this.puttDisplayId = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.puttDisplayId);
    }

    public OplusPuttEnterInfo() {
    }

    public OplusPuttEnterInfo(OplusPuttEnterInfo oplusPuttEnterInfo) {
        if (oplusPuttEnterInfo != null) {
            this.puttDisplayId = oplusPuttEnterInfo.puttDisplayId;
        }
    }
}
