package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PairSetting implements Parcelable {
    public static final Parcelable.Creator<PairSetting> CREATOR = new Parcelable.Creator<PairSetting>() { // from class: com.heytap.accessory.bean.PairSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PairSetting createFromParcel(Parcel parcel) {
            return new PairSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PairSetting[] newArray(int i) {
            return new PairSetting[i];
        }
    };
    private final byte mGoIntent;
    private int mKeyType;
    private final int mPort;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private byte mGoIntent = -1;
        private int mPort = 0;
        private int mKeyType = 2;

        public PairSetting build() {
            return new PairSetting(this.mGoIntent, this.mPort, this.mKeyType);
        }

        public Builder setGoIntent(byte b) {
            if (b < 0 || b > 15) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(b, "unknown go intent "));
                return null;
            }
            this.mGoIntent = b;
            return this;
        }

        public Builder setKeyType(int i) {
            this.mKeyType = i;
            return this;
        }

        public Builder setPort(int i) {
            this.mPort = i;
            return this;
        }
    }

    public PairSetting(Parcel parcel) {
        this.mGoIntent = parcel.readByte();
        this.mPort = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getGoIntent() {
        return this.mGoIntent;
    }

    public int getKeyType() {
        return this.mKeyType;
    }

    public int getPort() {
        return this.mPort;
    }

    public void setKeyType(int i) {
        this.mKeyType = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PairSetting{mGoIntent=");
        sb.append((int) this.mGoIntent);
        sb.append(", mPort=");
        sb.append(this.mPort);
        sb.append(", mKeyType=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mKeyType, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mGoIntent);
        parcel.writeInt(this.mPort);
    }

    private PairSetting(byte b, int i, int i2) {
        this.mGoIntent = b;
        this.mPort = i;
        this.mKeyType = i2;
    }
}
