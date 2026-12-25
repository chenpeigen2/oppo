package com.android.settingslib.bluetooth;

import android.util.SparseIntArray;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HearingAidInfo {
    public static final SparseIntArray ASHA_DEVICE_MODE_TO_INTERNAL_MODE_MAPPING;
    public static final SparseIntArray ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING;
    public static final SparseIntArray HAP_DEVICE_TYPE_TO_INTERNAL_MODE_MAPPING;
    public long mHiSyncId;
    public int mMode;
    public int mSide;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int mSide = -1;
        public int mMode = -1;
        public long mHiSyncId = 0;

        public final HearingAidInfo build() {
            int i = this.mSide;
            int i2 = this.mMode;
            long j = this.mHiSyncId;
            HearingAidInfo hearingAidInfo = new HearingAidInfo();
            hearingAidInfo.mSide = i;
            hearingAidInfo.mMode = i2;
            hearingAidInfo.mHiSyncId = j;
            VarHandle.storeStoreFence();
            return hearingAidInfo;
        }

        public Builder setAshaDeviceMode(int i) {
            this.mMode = HearingAidInfo.ASHA_DEVICE_MODE_TO_INTERNAL_MODE_MAPPING.get(i, -1);
            return this;
        }

        public Builder setAshaDeviceSide(int i) {
            this.mSide = HearingAidInfo.ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING.get(i, -1);
            return this;
        }

        public Builder setHapDeviceType(int i) {
            this.mMode = HearingAidInfo.HAP_DEVICE_TYPE_TO_INTERNAL_MODE_MAPPING.get(i, -1);
            return this;
        }

        public Builder setHiSyncId(long j) {
            this.mHiSyncId = j;
            return this;
        }

        public Builder setLeAudioLocation(int i) {
            int i2;
            SparseIntArray sparseIntArray = HearingAidInfo.ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING;
            if (i == 0) {
                i2 = 3;
            } else {
                boolean z = (88413265 & i) != 0;
                boolean z2 = (i & 176826530) != 0;
                i2 = (z && z2) ? 2 : z ? 0 : z2 ? 1 : -1;
            }
            this.mSide = i2;
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING = sparseIntArray;
        sparseIntArray.put(-1, -1);
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, 1);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ASHA_DEVICE_MODE_TO_INTERNAL_MODE_MAPPING = sparseIntArray2;
        sparseIntArray2.put(-1, -1);
        sparseIntArray2.put(0, 0);
        sparseIntArray2.put(1, 1);
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        HAP_DEVICE_TYPE_TO_INTERNAL_MODE_MAPPING = sparseIntArray3;
        sparseIntArray3.put(-1, -1);
        sparseIntArray3.put(0, 1);
        sparseIntArray3.put(1, 0);
        sparseIntArray3.put(2, 2);
        sparseIntArray3.put(3, -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HearingAidInfo)) {
            return false;
        }
        HearingAidInfo hearingAidInfo = (HearingAidInfo) obj;
        return this.mSide == hearingAidInfo.mSide && this.mMode == hearingAidInfo.mMode && this.mHiSyncId == hearingAidInfo.mHiSyncId;
    }

    public long getHiSyncId() {
        return this.mHiSyncId;
    }

    public int getMode() {
        return this.mMode;
    }

    public int getSide() {
        return this.mSide;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSide), Integer.valueOf(this.mMode), Long.valueOf(this.mHiSyncId));
    }

    public final String toString() {
        return "HearingAidInfo{mSide=" + this.mSide + ", mMode=" + this.mMode + ", mHiSyncId=" + this.mHiSyncId + '}';
    }
}
