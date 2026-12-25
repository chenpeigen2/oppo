package com.heytap.accessory.bean;

import android.bluetooth.BluetoothDevice;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.constant.FastPairConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.type.AdvAdditionDataType;
import com.heytap.accessory.utils.HexUtils;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DeviceInfo implements Parcelable {
    private static final String COMPATIBLE_KEY_ADV_TYPE = "adv_type";
    private static final String COMPATIBLE_KEY_BT_INSECURE_STATE = "bt_insecure_state";
    private static final String COMPATIBLE_KEY_KEY_TYPE = "key_type";
    private static final String COMPATIBLE_KEY_LAN_PAIR_STATE = "lan_pair_state";
    private static final String COMPATIBLE_KEY_SCAN_TYPE = "scan_type";
    public static final int DEVICE_ROLE_BOTH = 3;
    public static final int DEVICE_ROLE_CENTRAL = 1;
    public static final int DEVICE_ROLE_PERIPHERAL = 2;
    public static final int DEVICE_ROLE_UNKNOWN = 0;
    public static final int PAIR_NONE = 0;
    public static final int PAIR_PAIRED = 2;
    public static final int PAIR_PAIRING = 1;
    private static final String VERSION_TAG = "DeviceInfo_V1";
    private byte[] mAdditionData;
    private int mAdvertiseType;
    private byte[] mAlias;
    private BluetoothDevice mBluetoothDevice;
    private String mBluetoothName;
    private int mConnectType;
    private byte[] mDeviceId;
    private int mDeviceRole;
    private int mEvent;
    private int mLocalSupportKeyType;
    private int mMajor;
    private int mMinor;
    private byte[] mModelId;
    private String mName;
    private byte[] mNickName;
    private int mPairState;
    private int mScanType;
    private int mSignalStrength;
    private String mTag;
    private static final String TAG = "DeviceInfo";
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new Parcelable.Creator<DeviceInfo>() { // from class: com.heytap.accessory.bean.DeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo[] newArray(int i) {
            return new DeviceInfo[i];
        }
    };
    private BlePairState mBlePairState = new BlePairState();
    private BtPairState mBtPairState = new BtPairState();
    private P2pPairState mP2pPairState = new P2pPairState();
    private LANPairState mLANPairState = new LANPairState();
    private BtInsecurePairState mBtInsecurePairState = new BtInsecurePairState();
    private int mOuterSdkVersion = -1;

    public DeviceInfo(Parcel parcel) {
        readFromParcel(parcel);
    }

    public void addLANPairedBssid(String str) {
        this.mLANPairState.addPairedBssid(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getAdditionData(AdvAdditionDataType advAdditionDataType) {
        return AdditionDataInfo.getAdditionData(advAdditionDataType, this.mAdditionData);
    }

    public int getAdvertiseType() {
        return this.mAdvertiseType;
    }

    public byte[] getAlias() {
        return this.mAlias;
    }

    public String getBleMac() {
        return this.mBlePairState.getMac();
    }

    public BluetoothDevice getBluetoothDevice() {
        return this.mBluetoothDevice;
    }

    public String getBluetoothName() {
        return this.mBluetoothName;
    }

    public String getBtInsecureMac() {
        return this.mBtInsecurePairState.getMac();
    }

    public String getBtMac() {
        return this.mBtPairState.getMac();
    }

    public int getConnectType() {
        return this.mConnectType;
    }

    public byte[] getDeviceId() {
        return this.mDeviceId;
    }

    public int getDeviceRole() {
        return this.mDeviceRole;
    }

    public int getEvent() {
        return this.mEvent;
    }

    public String getLANIp() {
        return this.mLANPairState.getIp();
    }

    public List<String> getLANPairedBssids() {
        return this.mLANPairState.getPairedBssidList();
    }

    public int getLocalSupportKeyType() {
        return this.mLocalSupportKeyType;
    }

    public int getMajor() {
        return this.mMajor;
    }

    public int getMinor() {
        return this.mMinor;
    }

    public byte[] getModelId() {
        return this.mModelId;
    }

    public String getName() {
        return this.mName;
    }

    public byte[] getNickName() {
        return this.mNickName;
    }

    public int getOuterSdkVersion() {
        return this.mOuterSdkVersion;
    }

    public String getP2pIp() {
        return this.mP2pPairState.getIp();
    }

    public String getP2pMac() {
        return this.mP2pPairState.getP2pMac();
    }

    public int getPairState() {
        return this.mPairState;
    }

    public int getPairedType() {
        return (this.mBtPairState.isPaired() ? 1 : 0) + (this.mBlePairState.isPaired() ? 4 : 0) + (this.mP2pPairState.isPaired() ? 2 : 0) + (this.mLANPairState.isPaired() ? 16 : 0) + (this.mBtInsecurePairState.isPaired() ? 32 : 0);
    }

    public int getScanType() {
        return this.mScanType;
    }

    public int getSignalStrength() {
        return this.mSignalStrength;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isPaired() {
        return getPairedType() != 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.mTag = parcel.readString();
        this.mBluetoothName = parcel.readString();
        this.mName = parcel.readString();
        this.mNickName = parcel.createByteArray();
        this.mPairState = parcel.readInt();
        this.mDeviceRole = parcel.readInt();
        this.mConnectType = parcel.readInt();
        this.mEvent = parcel.readInt();
        this.mMajor = parcel.readInt();
        this.mMinor = parcel.readInt();
        this.mSignalStrength = parcel.readInt();
        this.mDeviceId = parcel.createByteArray();
        this.mModelId = parcel.createByteArray();
        this.mAdditionData = parcel.createByteArray();
        this.mAlias = parcel.createByteArray();
        this.mBluetoothDevice = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.mBlePairState = (BlePairState) parcel.readParcelable(BlePairState.class.getClassLoader());
        this.mBtPairState = (BtPairState) parcel.readParcelable(BtPairState.class.getClassLoader());
        this.mP2pPairState = (P2pPairState) parcel.readParcelable(P2pPairState.class.getClassLoader());
        int iDataPosition = parcel.dataPosition();
        try {
            if (!VERSION_TAG.equals(parcel.readString())) {
                SdkLog.i(TAG, "DeviceInfo: VERSION_TAG check error, ignore lan info");
                parcel.setDataPosition(iDataPosition);
                return;
            }
            Bundle bundle = parcel.readBundle(LANPairState.class.getClassLoader());
            if (bundle == null) {
                SdkLog.d(TAG, "DeviceInfo: tag is not correct, reset position");
                parcel.setDataPosition(iDataPosition);
                return;
            }
            this.mLANPairState = (LANPairState) bundle.getParcelable(COMPATIBLE_KEY_LAN_PAIR_STATE);
            this.mScanType = bundle.getInt(COMPATIBLE_KEY_SCAN_TYPE);
            this.mAdvertiseType = bundle.getInt(COMPATIBLE_KEY_ADV_TYPE);
            if (bundle.containsKey(COMPATIBLE_KEY_BT_INSECURE_STATE)) {
                this.mBtInsecurePairState.setPaired(true);
                String string = bundle.getString(COMPATIBLE_KEY_BT_INSECURE_STATE);
                if (!TextUtils.isEmpty(string)) {
                    this.mBtInsecurePairState.setMac(string);
                }
            }
            this.mLocalSupportKeyType = bundle.getInt(COMPATIBLE_KEY_KEY_TYPE);
        } catch (Exception unused) {
            parcel.setDataPosition(iDataPosition);
        }
    }

    public void setAdditionData(AdvAdditionDataType advAdditionDataType, byte[] bArr) {
        this.mAdditionData = AdditionDataInfo.setAdditionData(advAdditionDataType, bArr, this.mAdditionData);
    }

    public void setAdvertiseType(int i) {
        this.mAdvertiseType = i;
    }

    public void setAlias(byte[] bArr) {
        this.mAlias = bArr;
    }

    public void setBleMac(String str) {
        this.mBlePairState.setMac(str);
    }

    public void setBlePaired(boolean z) {
        this.mBlePairState.setPaired(z);
    }

    public void setBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothDevice = bluetoothDevice;
    }

    public void setBluetoothName(String str) {
        this.mBluetoothName = str;
    }

    public void setBtInsecureMac(String str) {
        this.mBtInsecurePairState.setMac(str);
        this.mBtInsecurePairState.setPaired(true);
    }

    public void setBtMac(String str) {
        this.mBtPairState.setMac(str);
    }

    public void setBtPaired(boolean z) {
        this.mBtPairState.setPaired(z);
    }

    public void setConnectType(int i) {
        if (i < 1 || i > 63) {
            SdkLog.e(TAG, new IllegalArgumentException("invalid argument, connectType must be set 1-63"));
        } else {
            this.mConnectType = i;
        }
    }

    public void setConnectTypeFromAdvertiseType(int i) {
        this.mConnectType = FastPairConstants.convertPairTypeAdvToSdk(i);
    }

    public void setDeviceId(byte[] bArr) {
        this.mDeviceId = bArr;
    }

    public void setDeviceRole(int i) {
        if (i < 1 || i > 2) {
            SdkLog.e(TAG, new IllegalArgumentException("invalid argument, deviceRole must be set 1-2"));
        } else {
            this.mDeviceRole = i;
        }
    }

    public void setEvent(int i) {
        this.mEvent = i;
    }

    public void setInsecurePaired(boolean z) {
        this.mBtInsecurePairState.setPaired(z);
    }

    public void setLANIp(String str) {
        this.mLANPairState.setIp(str);
    }

    public void setLANPaired(boolean z) {
        this.mLANPairState.setPaired(z);
    }

    public void setLocalSupportKeyType(int i) {
        this.mLocalSupportKeyType = i;
    }

    public void setMajor(int i) {
        this.mMajor = i;
    }

    public void setMinor(int i) {
        this.mMinor = i;
    }

    public void setModelId(byte[] bArr) {
        this.mModelId = bArr;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setNickName(byte[] bArr) {
        this.mNickName = bArr;
    }

    public void setOuterSdkVersion(int i) {
        this.mOuterSdkVersion = i;
    }

    public void setP2pIp(String str) {
        this.mP2pPairState.setIp(str);
    }

    public void setP2pMac(String str) {
        this.mP2pPairState.setP2pMac(str);
    }

    public void setP2pPaired(boolean z) {
        this.mP2pPairState.setPaired(z);
    }

    public void setPairState(int i) {
        if (i < 0 || i > 2) {
            SdkLog.e(TAG, new IllegalArgumentException("invalid argument, pairState must be set 0-2"));
        } else {
            this.mPairState = i;
        }
    }

    public void setScanType(int i) {
        this.mScanType = i;
    }

    public void setSignalStrength(int i) {
        this.mSignalStrength = i;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo{ modelId=");
        sb.append(HexUtils.byteArrayToHexStr(this.mModelId));
        sb.append(", deviceId=");
        sb.append(HexUtils.hide(this.mDeviceId));
        sb.append(", tag=");
        sb.append(HexUtils.hide(4, this.mTag));
        sb.append(", name=");
        sb.append(HexUtils.hide(4, this.mName));
        sb.append(", major=");
        sb.append(this.mMajor);
        sb.append(", minor=");
        sb.append(this.mMinor);
        sb.append(", scanType=");
        sb.append(this.mScanType);
        sb.append(", advType=");
        sb.append(this.mAdvertiseType);
        sb.append(", getPairedType=");
        sb.append(getPairedType());
        sb.append(", connectType=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mConnectType, " }", sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mTag);
        parcel.writeString(this.mBluetoothName);
        parcel.writeString(this.mName);
        parcel.writeByteArray(this.mNickName);
        parcel.writeInt(this.mPairState);
        parcel.writeInt(this.mDeviceRole);
        parcel.writeInt(this.mConnectType);
        parcel.writeInt(this.mEvent);
        parcel.writeInt(this.mMajor);
        parcel.writeInt(this.mMinor);
        parcel.writeInt(this.mSignalStrength);
        parcel.writeByteArray(this.mDeviceId);
        parcel.writeByteArray(this.mModelId);
        parcel.writeByteArray(this.mAdditionData);
        parcel.writeByteArray(this.mAlias);
        parcel.writeParcelable(this.mBluetoothDevice, 0);
        parcel.writeParcelable(this.mBlePairState, 0);
        parcel.writeParcelable(this.mBtPairState, 0);
        parcel.writeParcelable(this.mP2pPairState, 0);
        if (Initializer.getSdkIntegratorRole() == 0 && Initializer.getOAFVersion() < 20403) {
            SdkLog.i(TAG, "writeToParcel, oaf version doesn't support lan, " + Initializer.getOAFVersion());
            return;
        }
        if (Initializer.getSdkIntegratorRole() == 1 && getOuterSdkVersion() < 30005) {
            SdkLog.i(TAG, "writeToParcel, outer sdk version is less than oaf lan version, current:30005, outer: " + getOuterSdkVersion());
            return;
        }
        parcel.writeString(VERSION_TAG);
        Bundle bundle = new Bundle();
        bundle.putParcelable(COMPATIBLE_KEY_LAN_PAIR_STATE, this.mLANPairState);
        bundle.putInt(COMPATIBLE_KEY_SCAN_TYPE, this.mScanType);
        bundle.putInt(COMPATIBLE_KEY_ADV_TYPE, this.mAdvertiseType);
        if (this.mBtInsecurePairState.isPaired()) {
            bundle.putString(COMPATIBLE_KEY_BT_INSECURE_STATE, this.mBtInsecurePairState.getMac());
        }
        bundle.putInt(COMPATIBLE_KEY_KEY_TYPE, this.mLocalSupportKeyType);
        parcel.writeBundle(bundle);
    }

    public byte[] getAdditionData() {
        return this.mAdditionData;
    }

    public void setAdditionData(byte[] bArr) {
        this.mAdditionData = bArr;
    }

    public DeviceInfo() {
    }
}
