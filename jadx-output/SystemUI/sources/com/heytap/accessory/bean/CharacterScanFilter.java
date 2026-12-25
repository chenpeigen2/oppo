package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.heytap.accessory.discovery.IScanFilter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class CharacterScanFilter implements IScanFilter {
    public static final Parcelable.Creator<CharacterScanFilter> CREATOR = new Parcelable.Creator<CharacterScanFilter>() { // from class: com.heytap.accessory.bean.CharacterScanFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CharacterScanFilter createFromParcel(Parcel parcel) {
            return new CharacterScanFilter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CharacterScanFilter[] newArray(int i) {
            return new CharacterScanFilter[i];
        }
    };
    public static final String KEY = "CharaScanFilter";
    private static final int LIMITED_DEVICEID_LENGTH = 6;
    private Set<byte[]> mDeviceIdSet = new HashSet();

    public CharacterScanFilter(Parcel parcel) {
        int i = parcel.readInt();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                this.mDeviceIdSet.add(parcel.createByteArray());
            }
        }
    }

    public static CharacterScanFilter create() {
        return new CharacterScanFilter();
    }

    public CharacterScanFilter addDeviceId(byte[] bArr) {
        if (bArr == null || bArr.length != 6) {
            Path$$ExternalSyntheticBUOutline0.m("device id invalid (length must be 6 byte)");
            return null;
        }
        this.mDeviceIdSet.add(bArr);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Set<byte[]> getDeviceIdSet() {
        return this.mDeviceIdSet;
    }

    @Override // com.heytap.accessory.discovery.IScanFilter
    public String getKey() {
        return KEY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDeviceIdSet.size());
        Iterator<byte[]> it = this.mDeviceIdSet.iterator();
        while (it.hasNext()) {
            parcel.writeByteArray(it.next());
        }
    }

    private CharacterScanFilter() {
    }
}
