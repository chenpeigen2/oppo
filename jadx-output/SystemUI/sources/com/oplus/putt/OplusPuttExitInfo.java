package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPuttExitInfo implements Parcelable {
    public static final Parcelable.Creator<OplusPuttExitInfo> CREATOR = new Parcelable.Creator<OplusPuttExitInfo>() { // from class: com.oplus.putt.OplusPuttExitInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusPuttExitInfo createFromParcel(Parcel parcel) {
            return new OplusPuttExitInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusPuttExitInfo[] newArray(int i) {
            return new OplusPuttExitInfo[i];
        }
    };
    public int puttDisplayId;

    public OplusPuttExitInfo(Parcel parcel) {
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

    public OplusPuttExitInfo() {
    }

    public OplusPuttExitInfo(OplusPuttExitInfo oplusPuttExitInfo) {
        if (oplusPuttExitInfo != null) {
            this.puttDisplayId = oplusPuttExitInfo.puttDisplayId;
        }
    }
}
