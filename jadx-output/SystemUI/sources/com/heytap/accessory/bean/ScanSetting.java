package com.heytap.accessory.bean;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScanSetting implements Parcelable {
    public static final Parcelable.Creator<ScanSetting> CREATOR = new Parcelable.Creator<ScanSetting>() { // from class: com.heytap.accessory.bean.ScanSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSetting createFromParcel(Parcel parcel) {
            return new ScanSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSetting[] newArray(int i) {
            return new ScanSetting[i];
        }
    };
    private static final String EXTRA_NDS_DURATION = "nds_duration";
    private static final int LIMITS_BALANCED_MAX_DURATION = 10800000;
    private static final int LIMITS_LOW_LATENCY_MAX_DURATION = 10800000;
    private static final int LIMITS_LOW_POWER_MAX_DURATION = 10800000;
    private static final int LIMITS_NDS_MAX_DURATION = 300000;
    private static final int LIMITS_TOTAL_SCAN_MAX_DURATION = 10800000;
    public static final int SUPPORT_MULTI_SCAN_SETTING_VERSION_CODE = 30003;
    private static final String VERSION_TAG = "ScanSetting_V1";
    private final int mBalancedDuration;
    private final boolean mForcedDiscovery;
    private int mFpCoreVersion;
    private final boolean mHandleByService;
    private final int mLowLatencyDuration;
    private final int mLowPowerDuration;
    private int mNsdDuration;
    private int mScanType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private int mScanType = 1;
        private int mLowLatencyDuration = 0;
        private int mBalancedDuration = 0;
        private int mLowPowerDuration = 0;
        private boolean mHandleByService = false;
        private boolean mForcedDiscovery = false;
        private int mNsdDuration = 0;

        public ScanSetting build() {
            return new ScanSetting(this.mScanType, this.mLowLatencyDuration, this.mBalancedDuration, this.mLowPowerDuration, this.mHandleByService, this.mForcedDiscovery, this.mNsdDuration);
        }

        public Builder setBalancedDuration(int i) {
            if (i < 0 || i > 10800000) {
                Path$$ExternalSyntheticBUOutline0.m("balancedDuration invalid (must be 0-10800000 milliseconds)");
                return null;
            }
            this.mBalancedDuration = i;
            return this;
        }

        public Builder setForcedDiscovery(boolean z) {
            this.mForcedDiscovery = z;
            return this;
        }

        public Builder setHandleByService(boolean z) {
            this.mHandleByService = z;
            return this;
        }

        public Builder setLowLatencyDuration(int i) {
            if (i < 0 || i > 10800000) {
                Path$$ExternalSyntheticBUOutline0.m("lowLatencyDuration invalid (must be 0-10800000 milliseconds)");
                return null;
            }
            this.mLowLatencyDuration = i;
            return this;
        }

        public Builder setLowPowerDuration(int i) {
            if (i < 0 || i > 10800000) {
                Path$$ExternalSyntheticBUOutline0.m("lowPowerDuration invalid (must be 0-10800000 milliseconds)");
                return null;
            }
            this.mLowPowerDuration = i;
            return this;
        }

        public Builder setNsdDuration(int i) {
            if (i <= 0 || i > ScanSetting.LIMITS_NDS_MAX_DURATION) {
                Path$$ExternalSyntheticBUOutline0.m("nsdDuration invalid (must be 0-300000 milliseconds)");
                return null;
            }
            this.mNsdDuration = i;
            return this;
        }

        public Builder setScanType(int i) {
            if (i < 1 || i > 15) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown scan type "));
                return null;
            }
            this.mScanType = i;
            return this;
        }
    }

    public ScanSetting(Parcel parcel) {
        int i = parcel.readInt();
        if (i == 0) {
            Log.d("AF.SDK", "for compatibility, scanType must be bigger than 0");
            i = 1;
        }
        this.mScanType = i;
        this.mLowLatencyDuration = parcel.readInt();
        this.mBalancedDuration = parcel.readInt();
        this.mLowPowerDuration = parcel.readInt();
        this.mHandleByService = parcel.readBoolean();
        this.mForcedDiscovery = parcel.readBoolean();
        int iDataPosition = parcel.dataPosition();
        try {
            if (!VERSION_TAG.equals(parcel.readString())) {
                parcel.setDataPosition(iDataPosition);
                return;
            }
            Bundle bundle = parcel.readBundle(ScanSetting.class.getClassLoader());
            if (bundle == null) {
                parcel.setDataPosition(iDataPosition);
            } else {
                this.mNsdDuration = bundle.getInt(EXTRA_NDS_DURATION, 0);
            }
        } catch (Exception unused) {
            parcel.setDataPosition(iDataPosition);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBalancedDuration() {
        return this.mBalancedDuration;
    }

    public int getLowLatencyDuration() {
        return this.mLowLatencyDuration;
    }

    public int getLowPowerDuration() {
        return this.mLowPowerDuration;
    }

    public int getNsdDuration() {
        return this.mNsdDuration;
    }

    public int getScanDuration(int i) {
        if (i == 1) {
            return this.mLowPowerDuration + this.mBalancedDuration + this.mLowLatencyDuration;
        }
        if (i != 4) {
            return 0;
        }
        return this.mNsdDuration;
    }

    public int getScanTotalDuration() {
        return Math.max(getScanDuration(4), getScanDuration(1));
    }

    public int getScanType() {
        return this.mScanType;
    }

    public boolean isForcedDiscovery() {
        return this.mForcedDiscovery;
    }

    public boolean isHandleByService() {
        return this.mHandleByService;
    }

    public void resetScanType(int i) {
        this.mScanType = i;
    }

    public void setFpCoreVersion(int i) {
        this.mFpCoreVersion = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ScanSetting{mScanType=");
        sb.append(this.mScanType);
        sb.append(", mLowLatencyDuration=");
        sb.append(this.mLowLatencyDuration);
        sb.append(", mBalancedDuration=");
        sb.append(this.mBalancedDuration);
        sb.append(", mLowPowerDuration=");
        sb.append(this.mLowPowerDuration);
        sb.append(", mHandleByService=");
        sb.append(this.mHandleByService);
        sb.append(", mForcedDiscovery=");
        sb.append(this.mForcedDiscovery);
        sb.append(", mNsdDuration=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mNsdDuration, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mScanType);
        parcel.writeInt(this.mLowLatencyDuration);
        parcel.writeInt(this.mBalancedDuration);
        parcel.writeInt(this.mLowPowerDuration);
        parcel.writeBoolean(this.mHandleByService);
        parcel.writeBoolean(this.mForcedDiscovery);
        if (this.mFpCoreVersion >= 30003) {
            parcel.writeString(VERSION_TAG);
            Bundle bundle = new Bundle();
            bundle.putInt(EXTRA_NDS_DURATION, this.mNsdDuration);
            parcel.writeBundle(bundle);
        }
    }

    private ScanSetting(int i, int i2, int i3, int i4, boolean z, boolean z2, int i5) {
        this.mScanType = i;
        this.mLowLatencyDuration = i2;
        this.mBalancedDuration = i3;
        this.mLowPowerDuration = i4;
        this.mHandleByService = z;
        this.mForcedDiscovery = z2;
        this.mNsdDuration = i5;
    }
}
