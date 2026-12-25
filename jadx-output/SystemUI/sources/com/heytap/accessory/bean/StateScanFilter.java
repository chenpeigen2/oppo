package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.heytap.accessory.discovery.IScanFilter;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class StateScanFilter implements IScanFilter {
    public static final Parcelable.Creator<StateScanFilter> CREATOR = new Parcelable.Creator<StateScanFilter>() { // from class: com.heytap.accessory.bean.StateScanFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StateScanFilter createFromParcel(Parcel parcel) {
            return new StateScanFilter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StateScanFilter[] newArray(int i) {
            return new StateScanFilter[i];
        }
    };
    public static final String KEY = "StateScanFilter";
    public static final int PAIR_STATE_ALL = 1;
    public static final int PAIR_STATE_UNPAIR = 0;
    private int mPairState;

    public StateScanFilter(Parcel parcel) {
        this.mPairState = 1;
        this.mPairState = parcel.readInt();
    }

    public static StateScanFilter create() {
        return new StateScanFilter();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.heytap.accessory.discovery.IScanFilter
    public String getKey() {
        return KEY;
    }

    public int getPairState() {
        return this.mPairState;
    }

    public StateScanFilter setPairState(int i) {
        if (i < 0 || i > 1) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown pair state "));
            return null;
        }
        this.mPairState = i;
        return this;
    }

    public String toString() {
        return FloatList$$ExternalSyntheticOutline0.m(new StringBuilder("StateScanFilter{mPairState="), this.mPairState, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mPairState);
    }

    private StateScanFilter() {
        this.mPairState = 1;
    }
}
