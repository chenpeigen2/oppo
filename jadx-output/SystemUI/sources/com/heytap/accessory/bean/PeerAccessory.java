package com.heytap.accessory.bean;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.HexUtils;
import com.heytap.accessory.utils.SdkConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PeerAccessory implements Parcelable {
    static final int DEFAULT_APDU_SIZE = 1048576;
    static final int DEFAULT_ENCRYPTION_PADDING_LENGTH = 0;
    static final int DEFAULT_MXDU_SIZE = 65524;
    static final int DEFAULT_SSDU_SIZE = 65530;
    public static final String VERSION_TAG = "newPA_V1";
    private final String mAddress;
    private final int mApduSize;
    private byte[] mDeviceId;
    private int mDeviceType;
    private final int mEncryptionPaddingLength;
    private final long mId;
    private final int mMxduSize;
    private final String mName;
    private final String mPeerId;
    private final String mProductId;
    private final int mSsduSize;
    private int mStatus;
    private final boolean mSupportCompression;
    private final boolean mSupportFile;
    private final boolean mSupportMessage;
    private final boolean mSupportStream;
    private final int mTransportType;
    private int mUUIDType;
    private final String mVendorId;
    private final int mVersion;
    public static final String TAG = "PeerAccessory";
    public static final Parcelable.Creator<PeerAccessory> CREATOR = new Parcelable.Creator<PeerAccessory>() { // from class: com.heytap.accessory.bean.PeerAccessory.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PeerAccessory createFromParcel(Parcel parcel) {
            return new PeerAccessory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PeerAccessory[] newArray(int i) {
            return new PeerAccessory[i];
        }
    };

    public PeerAccessory(List<String> list) {
        this.mVersion = Integer.parseInt(list.get(0));
        this.mId = Integer.parseInt(list.get(1));
        this.mAddress = list.get(2);
        this.mName = list.get(3);
        this.mTransportType = Integer.parseInt(list.get(4));
        this.mProductId = list.get(5);
        this.mVendorId = list.get(6);
        this.mSsduSize = Integer.parseInt(list.get(7));
        this.mPeerId = list.get(8);
        this.mMxduSize = Integer.parseInt(list.get(9));
        this.mApduSize = Integer.parseInt(list.get(10));
        this.mEncryptionPaddingLength = Integer.parseInt(list.get(11));
        this.mSupportMessage = Boolean.parseBoolean(list.get(12));
        this.mSupportFile = Boolean.parseBoolean(list.get(13));
        this.mSupportCompression = Boolean.parseBoolean(list.get(14));
        this.mSupportStream = Boolean.parseBoolean(list.get(15));
        this.mUUIDType = Integer.parseInt(list.get(16));
        this.mStatus = Integer.parseInt(list.get(17));
        this.mDeviceId = HexUtils.hexStrToByteArray(list.get(18));
        this.mDeviceType = Integer.parseInt(list.get(19));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public String getAccessoryId() {
        return this.mPeerId;
    }

    public String getAddress() {
        return this.mAddress;
    }

    public int getApduSize() {
        return this.mApduSize;
    }

    public List<String> getContent() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.toString(this.mVersion));
        arrayList.add(Long.toString(this.mId));
        arrayList.add(this.mAddress);
        arrayList.add(this.mName);
        arrayList.add(Integer.toString(this.mTransportType));
        arrayList.add(this.mProductId);
        arrayList.add(this.mVendorId);
        arrayList.add(Integer.toString(this.mSsduSize));
        arrayList.add(this.mPeerId);
        arrayList.add(Integer.toString(this.mMxduSize));
        arrayList.add(Integer.toString(this.mApduSize));
        arrayList.add(Integer.toString(this.mEncryptionPaddingLength));
        arrayList.add(Boolean.toString(this.mSupportMessage));
        arrayList.add(Boolean.toString(this.mSupportFile));
        arrayList.add(Boolean.toString(this.mSupportCompression));
        arrayList.add(Boolean.toString(this.mSupportStream));
        arrayList.add(Integer.toString(this.mUUIDType));
        arrayList.add(Integer.toString(this.mStatus));
        arrayList.add(HexUtils.byteArrayToHexStr(this.mDeviceId));
        arrayList.add(String.valueOf(this.mDeviceType));
        return arrayList;
    }

    public byte[] getDeviceId() {
        return this.mDeviceId;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public int getEncryptionPaddingLength() {
        return this.mEncryptionPaddingLength;
    }

    public long getId() {
        return this.mId;
    }

    public int getMxduSize() {
        return this.mMxduSize;
    }

    public String getName() {
        return this.mName;
    }

    public String getPeerId() {
        return this.mPeerId;
    }

    public String getProductId() {
        return this.mProductId;
    }

    public int getSsduSize() {
        return this.mSsduSize;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public int getTransportType() {
        return this.mTransportType;
    }

    public int getUUIDType() {
        return this.mUUIDType;
    }

    public String getVendorId() {
        return this.mVendorId;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public void setStatus(int i) {
        this.mStatus = i;
    }

    public boolean supportCompression() {
        return this.mSupportCompression;
    }

    public boolean supportFile() {
        return this.mSupportFile;
    }

    public boolean supportMessage() {
        return this.mSupportMessage;
    }

    public boolean supportStream() {
        return this.mSupportStream;
    }

    public String toShortString() {
        StringBuilder sb = new StringBuilder("PeerAccessory{, mAddress='");
        sb.append(HexUtils.hide(6, this.mAddress));
        sb.append("', fraVer='");
        sb.append(SdkConfig.getCompatibleFrameworkVersion());
        sb.append("', mName='");
        sb.append(HexUtils.hide(4, this.mName));
        sb.append("', mTransportType=");
        sb.append(this.mTransportType);
        sb.append(", mDeviceId=");
        sb.append(HexUtils.hide(this.mDeviceId));
        sb.append(", mDeviceType=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mDeviceType, '}');
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PeerAccessory{mVersion=");
        sb.append(this.mVersion);
        sb.append(", mId=");
        sb.append(this.mId);
        sb.append(", mAddress='");
        sb.append(HexUtils.hide(6, this.mAddress));
        sb.append("', mName='");
        sb.append(HexUtils.hide(4, this.mName));
        sb.append("', mTransportType=");
        sb.append(this.mTransportType);
        sb.append(", mUUnameType=");
        sb.append(this.mUUIDType);
        sb.append(", mProductId='");
        sb.append(HexUtils.hide(4, this.mProductId));
        sb.append("', mVendorId='");
        sb.append(HexUtils.hide(4, this.mVendorId));
        sb.append("', mApduSize=");
        sb.append(this.mApduSize);
        sb.append(", mSsduSize=");
        sb.append(this.mSsduSize);
        sb.append(", mMxduSize=");
        sb.append(this.mMxduSize);
        sb.append(", mEncryptionPaddingLength=");
        sb.append(this.mEncryptionPaddingLength);
        sb.append(", mPeerId='");
        sb.append(this.mPeerId);
        sb.append("', mSupportMessage=");
        sb.append(this.mSupportMessage);
        sb.append(", mSupportFile=");
        sb.append(this.mSupportFile);
        sb.append(", mSupportCompression=");
        sb.append(this.mSupportCompression);
        sb.append(", mSupportStream=");
        sb.append(this.mSupportStream);
        sb.append(", mStatus=");
        sb.append(this.mStatus);
        sb.append(", mDeviceId=");
        sb.append(HexUtils.hide(this.mDeviceId));
        sb.append(", mDeviceType=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mDeviceType, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mVersion);
        parcel.writeLong(this.mId);
        parcel.writeString(this.mAddress);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mTransportType);
        parcel.writeString(this.mProductId);
        parcel.writeString(this.mVendorId);
        parcel.writeInt(this.mSsduSize);
        parcel.writeString(this.mPeerId);
        parcel.writeInt(this.mMxduSize);
        parcel.writeInt(this.mApduSize);
        parcel.writeInt(this.mEncryptionPaddingLength);
        parcel.writeInt(this.mSupportMessage ? 1 : 0);
        parcel.writeInt(this.mSupportFile ? 1 : 0);
        parcel.writeInt(this.mSupportCompression ? 1 : 0);
        parcel.writeInt(this.mSupportStream ? 1 : 0);
        if (SdkConfig.getCompatibleFrameworkVersion() >= 1) {
            parcel.writeString(VERSION_TAG);
            Bundle bundle = new Bundle();
            bundle.putInt(AFConstants.EXTRA_UUID, this.mUUIDType);
            bundle.putInt("status", this.mStatus);
            bundle.putByteArray(AFConstants.EXTRA_DEVICE_ID, this.mDeviceId);
            bundle.putInt("deviceType", this.mDeviceType);
            parcel.writeBundle(bundle);
        }
    }

    private PeerAccessory(Parcel parcel) {
        this.mVersion = parcel.readInt();
        this.mId = parcel.readLong();
        this.mAddress = parcel.readString();
        this.mName = parcel.readString();
        this.mTransportType = parcel.readInt();
        this.mProductId = parcel.readString();
        this.mVendorId = parcel.readString();
        this.mSsduSize = parcel.readInt();
        this.mPeerId = parcel.readString();
        this.mMxduSize = parcel.readInt();
        this.mApduSize = parcel.readInt();
        this.mEncryptionPaddingLength = parcel.readInt();
        this.mSupportMessage = parcel.readInt() == 1;
        this.mSupportFile = parcel.readInt() == 1;
        this.mSupportCompression = parcel.readInt() == 1;
        this.mSupportStream = parcel.readInt() == 1;
        int iDataPosition = parcel.dataPosition();
        try {
            String string = parcel.readString();
            if (!VERSION_TAG.equals(string)) {
                SdkLog.d(TAG, "PeerAccessory: tag is not correct, reset position");
                parcel.setDataPosition(iDataPosition);
                return;
            }
            String str = TAG;
            SdkLog.d(str, "PeerAccessory: tag not empty:" + string);
            Bundle bundle = parcel.readBundle(PeerAccessory.class.getClassLoader());
            if (bundle == null) {
                SdkLog.d(str, "PeerAccessory: tag is not correct, reset position");
                parcel.setDataPosition(iDataPosition);
            } else {
                this.mUUIDType = bundle.getInt(AFConstants.EXTRA_UUID, 0);
                this.mStatus = bundle.getInt("status", 0);
                this.mDeviceId = bundle.getByteArray(AFConstants.EXTRA_DEVICE_ID);
                this.mDeviceType = bundle.getInt("deviceType", 0);
            }
        } catch (Exception e) {
            SdkLog.d(TAG, "PeerAccessory:  get tag exception," + e.getMessage());
            parcel.setDataPosition(iDataPosition);
        }
    }

    public PeerAccessory(int i, long j, String str, String str2, int i2, int i3, String str3, String str4, int i4, int i5, int i6, int i7, String str5, boolean z, boolean z2, boolean z3, boolean z4, int i8, byte[] bArr, int i9) {
        this.mVersion = i;
        this.mId = j;
        this.mAddress = str;
        this.mName = str2;
        this.mTransportType = i2;
        this.mUUIDType = i3;
        this.mProductId = str3;
        this.mVendorId = str4;
        this.mSsduSize = i4;
        this.mApduSize = i5;
        this.mMxduSize = i6;
        this.mEncryptionPaddingLength = i7;
        this.mPeerId = str5;
        this.mSupportMessage = z;
        this.mSupportFile = z2;
        this.mSupportCompression = z3;
        this.mSupportStream = z4;
        this.mStatus = i8;
        this.mDeviceId = bArr;
        this.mDeviceType = i9;
    }
}
