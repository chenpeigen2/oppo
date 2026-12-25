package com.heytap.accessory.bean;

import com.google.gson.annotations.SerializedName;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class QRCodeInfo {

    @SerializedName("AdvChannelV2")
    @Deprecated
    private String mAdvChannel;

    @SerializedName("AdvFreqV2")
    private int mAdvFreq;

    @SerializedName("BtMacV2")
    private String mBtMac;

    @SerializedName("DeviceIdV2")
    private String mDeviceId;

    @SerializedName("DeviceKscV2")
    private String mDeviceKsc;

    @SerializedName("DeviceKscAliasV2")
    private String mDeviceKscAlias;

    @SerializedName("DeviceTypeV2")
    private int mDeviceType;

    @SerializedName("MacV2")
    private String mMac;

    @SerializedName("ModelIdV2")
    private String mModelId;

    @SerializedName("NameV2")
    private String mName;

    @SerializedName("PassphraseV2")
    private String mPassphrase;

    @SerializedName("ServerIpV2")
    private String mServerIp;

    @SerializedName("ServerPortV2")
    @Deprecated
    private String mServerPort;

    @SerializedName("SsidV2")
    private String mSsid;

    @SerializedName("TypeV2")
    private String mType;

    public String getAdvChannel() {
        return this.mAdvChannel;
    }

    public int getAdvFreq() {
        return this.mAdvFreq;
    }

    public String getBtMac() {
        return this.mBtMac;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getDeviceKsc() {
        return this.mDeviceKsc;
    }

    public String getDeviceKscAlias() {
        return this.mDeviceKscAlias;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public String getMac() {
        return this.mMac;
    }

    public String getModelId() {
        return this.mModelId;
    }

    public String getName() {
        return this.mName;
    }

    public String getPassphrase() {
        return this.mPassphrase;
    }

    public String getServerIp() {
        return this.mServerIp;
    }

    public String getServerPort() {
        return this.mServerPort;
    }

    public String getSsid() {
        return this.mSsid;
    }

    public String getType() {
        return this.mType;
    }

    public void setAdvChannel(String str) {
        this.mAdvChannel = str;
    }

    public void setAdvFreq(int i) {
        this.mAdvFreq = i;
    }

    public void setBtMac(String str) {
        this.mBtMac = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setDeviceKsc(String str) {
        this.mDeviceKsc = str;
    }

    public void setDeviceKscAlias(String str) {
        this.mDeviceKscAlias = str;
    }

    public void setDeviceType(int i) {
        this.mDeviceType = i;
    }

    public void setMac(String str) {
        this.mMac = str;
    }

    public void setModelId(String str) {
        this.mModelId = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setPassphrase(String str) {
        this.mPassphrase = str;
    }

    public void setServerIp(String str) {
        this.mServerIp = str;
    }

    public void setServerPort(String str) {
        this.mServerPort = str;
    }

    public void setSsid(String str) {
        this.mSsid = str;
    }

    public void setType(String str) {
        this.mType = str;
    }
}
