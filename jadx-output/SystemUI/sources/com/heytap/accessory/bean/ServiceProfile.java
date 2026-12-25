package com.heytap.accessory.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ServiceProfile implements Parcelable {
    public static final Parcelable.Creator<ServiceProfile> CREATOR = new Parcelable.Creator<ServiceProfile>() { // from class: com.heytap.accessory.bean.ServiceProfile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ServiceProfile createFromParcel(Parcel parcel) {
            return new ServiceProfile(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ServiceProfile[] newArray(int i) {
            return new ServiceProfile[i];
        }
    };
    public static final int FEATURE_DISABLED = 0;
    public static final int FEATURE_ENABLED = 1;
    public static final int ROLE_CONSUMER = 1;
    public static final int ROLE_PROVIDER = 0;
    public static final int SERVICE_LIMIT_ANY = 0;
    public static final int SERVICE_LIMIT_ONE_ACCESSORY = 1;
    public static final int SERVICE_LIMIT_ONE_PEERAGENT = 2;
    private int mAwakenable;
    private String mId;
    private int mIsMexSupported;
    private int mIsSocketSupported;
    private String mName;
    private int mRole;
    private List<ServiceChannel> mServiceChannelList;
    private String mServiceImpl;
    private int mServiceLimit;
    private int mServiceTimeout;
    private int mTransportType;
    private String mVersion;

    public ServiceProfile(Parcel parcel) {
        this.mServiceChannelList = new ArrayList();
        this.mId = parcel.readString();
        this.mName = parcel.readString();
        this.mServiceImpl = parcel.readString();
        this.mVersion = parcel.readString();
        this.mRole = parcel.readInt();
        this.mServiceLimit = parcel.readInt();
        this.mServiceTimeout = parcel.readInt();
        this.mTransportType = parcel.readInt();
        this.mIsMexSupported = parcel.readInt();
        this.mIsSocketSupported = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public int getRole() {
        return this.mRole;
    }

    public List<ServiceChannel> getServiceChannelList() {
        return this.mServiceChannelList;
    }

    public String getServiceImpl() {
        return this.mServiceImpl;
    }

    public int getServiceLimit() {
        return this.mServiceLimit;
    }

    public int getServiceTimeout() {
        return this.mServiceTimeout;
    }

    public int getTransportType() {
        return this.mTransportType;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public int isAwakenable() {
        return this.mAwakenable;
    }

    public int isMexSupported() {
        return this.mIsMexSupported;
    }

    public int isSocketSupported() {
        return this.mIsSocketSupported;
    }

    public void setAwakenable(int i) {
        this.mAwakenable = i;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setIsMexSupported(int i) {
        this.mIsMexSupported = i;
    }

    public void setIsSocketSupported(int i) {
        this.mIsSocketSupported = i;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setRole(int i) {
        this.mRole = i;
    }

    public void setServiceChannelList(List<ServiceChannel> list) {
        this.mServiceChannelList = list;
    }

    public void setServiceImpl(String str) {
        this.mServiceImpl = str;
    }

    public void setServiceLimit(int i) {
        this.mServiceLimit = i;
    }

    public void setServiceTimeout(int i) {
        this.mServiceTimeout = i;
    }

    public void setTransportType(int i) {
        this.mTransportType = i;
    }

    public void setVersion(String str) {
        this.mVersion = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ServiceProfile{mId='");
        sb.append(this.mId);
        sb.append("', mName='");
        sb.append(this.mName);
        sb.append("', mServiceImpl='");
        sb.append(this.mServiceImpl);
        sb.append("', mVersion='");
        sb.append(this.mVersion);
        sb.append("', mRole='");
        sb.append(this.mRole);
        sb.append("', mServiceLimit=");
        sb.append(this.mServiceLimit);
        sb.append(", mServiceTimeout=");
        sb.append(this.mServiceTimeout);
        sb.append(", mTransportType=");
        sb.append(this.mTransportType);
        sb.append(", isMexSupported=");
        sb.append(this.mIsMexSupported);
        sb.append(", isSocketSupported=");
        sb.append(this.mIsSocketSupported);
        sb.append(", mServiceChannelList=");
        sb.append(this.mServiceChannelList);
        sb.append(", Awakenable=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mAwakenable, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mName);
        parcel.writeString(this.mServiceImpl);
        parcel.writeString(this.mVersion);
        parcel.writeInt(this.mRole);
        parcel.writeInt(this.mServiceLimit);
        parcel.writeInt(this.mServiceTimeout);
        parcel.writeInt(this.mTransportType);
        parcel.writeInt(this.mIsMexSupported);
        parcel.writeInt(this.mIsSocketSupported);
    }

    public ServiceProfile(String str, String str2, int i, String str3, String str4, int i2, int i3, int i4, List<ServiceChannel> list, int i5, int i6, int i7) {
        new ArrayList();
        this.mId = str;
        this.mName = str2;
        this.mRole = i;
        this.mServiceImpl = str3;
        this.mVersion = str4;
        this.mServiceLimit = i2;
        this.mServiceTimeout = i3;
        this.mTransportType = i4;
        this.mServiceChannelList = list;
        this.mIsMexSupported = i5;
        this.mIsSocketSupported = i6;
        this.mAwakenable = i7;
    }

    public ServiceProfile() {
        this.mServiceChannelList = new ArrayList();
    }
}
