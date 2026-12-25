package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.heytap.accessory.discovery.IScanFilter;
import com.heytap.accessory.type.AdvAdditionDataType;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AdvertiseCategoryFilter implements IScanFilter {
    public static final int ADVERTISE_CATEGORY_ALL = 0;
    public static final int ADVERTISE_CATEGORY_OAF = 1;
    public static final int ADVERTISE_CATEGORY_ONET = 2;
    public static final Parcelable.Creator<AdvertiseCategoryFilter> CREATOR = new Parcelable.Creator<AdvertiseCategoryFilter>() { // from class: com.heytap.accessory.bean.AdvertiseCategoryFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertiseCategoryFilter createFromParcel(Parcel parcel) {
            return new AdvertiseCategoryFilter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvertiseCategoryFilter[] newArray(int i) {
            return new AdvertiseCategoryFilter[i];
        }
    };
    public static final String KEY = "AdvertiseCategoryFilter";
    private int mAdvertiseCategory;

    public AdvertiseCategoryFilter(Parcel parcel) {
        this.mAdvertiseCategory = 0;
        this.mAdvertiseCategory = parcel.readInt();
    }

    public static AdvertiseCategoryFilter create() {
        return new AdvertiseCategoryFilter();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdvertiseCategory() {
        return this.mAdvertiseCategory;
    }

    @Override // com.heytap.accessory.discovery.IScanFilter
    public String getKey() {
        return KEY;
    }

    public boolean isFiltered(DeviceInfo deviceInfo) {
        if (this.mAdvertiseCategory == 0) {
            return false;
        }
        byte[] additionData = deviceInfo.getAdditionData(AdvAdditionDataType.ABILITY);
        return this.mAdvertiseCategory != ((additionData == null || additionData.length <= 0) ? 1 : 2);
    }

    public AdvertiseCategoryFilter setAdvertiseCategory(int i) {
        if (i < 1 || i > 2) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "illegal advertise category: "));
            return null;
        }
        this.mAdvertiseCategory = i;
        return this;
    }

    public String toString() {
        return FloatList$$ExternalSyntheticOutline0.m(new StringBuilder("AdvertiseCategoryFilter{mAdvertiseCategory="), this.mAdvertiseCategory, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mAdvertiseCategory);
    }

    private AdvertiseCategoryFilter() {
        this.mAdvertiseCategory = 0;
    }
}
