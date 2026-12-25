package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusZoomWindowRUSConfig implements Parcelable {
    public static final Parcelable.Creator<OplusZoomWindowRUSConfig> CREATOR = new Parcelable.Creator<OplusZoomWindowRUSConfig>() { // from class: com.oplus.zoomwindow.OplusZoomWindowRUSConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusZoomWindowRUSConfig createFromParcel(Parcel parcel) {
            return new OplusZoomWindowRUSConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusZoomWindowRUSConfig[] newArray(int i) {
            return new OplusZoomWindowRUSConfig[i];
        }
    };
    private float mCornerRadius;
    private List<String> mCpnList;
    private List<String> mForcedRelaunchCpnList;
    private List<String> mForcedShowToastPkgList;
    private List<String> mNotShowToastPkgList;
    private boolean mOnlySupportPkgListSwitch;
    private OplusZoomWindowRegion mOplusZoomWindowRegion;
    private OplusZoomWindowSize mOplusZoomWindowSize;
    private List<String> mPkgList;
    private List<String> mReplyPkgList;
    private boolean mShowToastSwitch;
    private boolean mSupportStartZoomOnNewTaskSwitch;
    private List<String> mUnRelaunchCpnList;
    private List<String> mUnReusedCpnList;
    private List<String> mUnSupportCallerPkgList;
    private List<String> mUnSupportCpnList;
    private List<String> mUnSupportPkgList;
    private List<String> mUnusedZoomDisplayInfoPkgList;
    private int mVersion;
    private List<OplusZoomWindowSupportAppInfo> mVersionLimitPkgList;
    private List<OplusZoomWindowSupportAppInfo> mVersionLimitReplyPkgList;
    private boolean mZoomWindowSwitch;

    public OplusZoomWindowRUSConfig(Parcel parcel) {
        this.mPkgList = new ArrayList();
        this.mReplyPkgList = new ArrayList();
        this.mUnSupportPkgList = new ArrayList();
        this.mUnSupportCallerPkgList = new ArrayList();
        this.mForcedShowToastPkgList = new ArrayList();
        this.mNotShowToastPkgList = new ArrayList();
        this.mUnusedZoomDisplayInfoPkgList = new ArrayList();
        this.mCpnList = new ArrayList();
        this.mUnSupportCpnList = new ArrayList();
        this.mUnReusedCpnList = new ArrayList();
        this.mUnRelaunchCpnList = new ArrayList();
        this.mForcedRelaunchCpnList = new ArrayList();
        this.mOplusZoomWindowSize = new OplusZoomWindowSize();
        this.mOplusZoomWindowRegion = new OplusZoomWindowRegion();
        this.mVersionLimitPkgList = new ArrayList();
        this.mVersionLimitReplyPkgList = new ArrayList();
        this.mVersion = parcel.readInt();
        this.mZoomWindowSwitch = parcel.readByte() != 0;
        this.mShowToastSwitch = parcel.readByte() != 0;
        this.mOnlySupportPkgListSwitch = parcel.readByte() != 0;
        this.mSupportStartZoomOnNewTaskSwitch = parcel.readByte() != 0;
        this.mPkgList = parcel.createStringArrayList();
        this.mReplyPkgList = parcel.createStringArrayList();
        this.mUnSupportPkgList = parcel.createStringArrayList();
        this.mUnSupportCallerPkgList = parcel.createStringArrayList();
        this.mForcedShowToastPkgList = parcel.createStringArrayList();
        this.mNotShowToastPkgList = parcel.createStringArrayList();
        this.mUnusedZoomDisplayInfoPkgList = parcel.createStringArrayList();
        this.mCpnList = parcel.createStringArrayList();
        this.mUnSupportCpnList = parcel.createStringArrayList();
        this.mUnReusedCpnList = parcel.createStringArrayList();
        this.mUnRelaunchCpnList = parcel.createStringArrayList();
        this.mForcedRelaunchCpnList = parcel.createStringArrayList();
        this.mCornerRadius = parcel.readFloat();
        this.mOplusZoomWindowSize = parcel.readParcelable(OplusZoomWindowSize.class.getClassLoader());
        this.mOplusZoomWindowRegion = parcel.readParcelable(OplusZoomWindowRegion.class.getClassLoader());
        this.mVersionLimitPkgList = parcel.readParcelableList(this.mVersionLimitPkgList, OplusZoomWindowSupportAppInfo.class.getClassLoader());
        this.mVersionLimitReplyPkgList = parcel.readParcelableList(this.mVersionLimitReplyPkgList, OplusZoomWindowSupportAppInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public List<String> getCpnList() {
        return this.mCpnList;
    }

    public List<String> getForcedRelaunchCpnList() {
        return this.mForcedRelaunchCpnList;
    }

    public List<String> getForcedShowToastPkgList() {
        return this.mForcedShowToastPkgList;
    }

    public List<String> getNotShowToastPkgList() {
        return this.mNotShowToastPkgList;
    }

    public boolean getOnlySupportPkgListSwitch() {
        return this.mOnlySupportPkgListSwitch;
    }

    public OplusZoomWindowRegion getOplusZoomWindowRegion() {
        return this.mOplusZoomWindowRegion;
    }

    public OplusZoomWindowSize getOplusZoomWindowSize() {
        return this.mOplusZoomWindowSize;
    }

    public List<String> getPkgList() {
        return this.mPkgList;
    }

    public List<String> getReplyPkgList() {
        return this.mReplyPkgList;
    }

    public boolean getShowToastSwitch() {
        return this.mShowToastSwitch;
    }

    public List<String> getUnRelaunchCpnList() {
        return this.mUnRelaunchCpnList;
    }

    public List<String> getUnReusedCpnList() {
        return this.mUnReusedCpnList;
    }

    public List<String> getUnSupportCallerPkgList() {
        return this.mUnSupportCallerPkgList;
    }

    public List<String> getUnSupportCpnList() {
        return this.mUnSupportCpnList;
    }

    public List<String> getUnSupportPkgList() {
        return this.mUnSupportPkgList;
    }

    public List<String> getUnusedZoomDisplayInfoPkgList() {
        return this.mUnusedZoomDisplayInfoPkgList;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public List<OplusZoomWindowSupportAppInfo> getVersionLimitPkgList() {
        return this.mVersionLimitPkgList;
    }

    public List<OplusZoomWindowSupportAppInfo> getVersionLimitReplyPkgList() {
        return this.mVersionLimitReplyPkgList;
    }

    public boolean getZoomWindowSwitch() {
        return this.mZoomWindowSwitch;
    }

    public boolean isSupportStartZoomOnNewTaskSwitch() {
        return this.mSupportStartZoomOnNewTaskSwitch;
    }

    public void setCornerRadius(float f) {
        this.mCornerRadius = f;
    }

    public void setCpnList(List<String> list) {
        this.mCpnList = list;
    }

    public void setForcedRelaunchCpnList(List<String> list) {
        this.mForcedRelaunchCpnList = list;
    }

    public void setForcedShowToastPkgList(List<String> list) {
        this.mForcedShowToastPkgList = list;
    }

    public void setNotShowToastPkgList(List<String> list) {
        this.mNotShowToastPkgList = list;
    }

    public void setOnlySupportPkgListSwitch(boolean z) {
        this.mOnlySupportPkgListSwitch = z;
    }

    public void setOplusZoomWindowRegion(OplusZoomWindowRegion oplusZoomWindowRegion) {
        this.mOplusZoomWindowRegion = oplusZoomWindowRegion;
    }

    public void setOplusZoomWindowSize(OplusZoomWindowSize oplusZoomWindowSize) {
        this.mOplusZoomWindowSize = oplusZoomWindowSize;
    }

    public void setPkgList(List<String> list) {
        this.mPkgList = list;
    }

    public void setReplyPkgList(List<String> list) {
        this.mReplyPkgList = list;
    }

    public void setShowToastSwitch(boolean z) {
        this.mShowToastSwitch = z;
    }

    public void setSupportStartZoomOnNewTaskSwitch(boolean z) {
        this.mSupportStartZoomOnNewTaskSwitch = z;
    }

    public void setUnRelaunchCpnList(List<String> list) {
        this.mUnRelaunchCpnList = list;
    }

    public void setUnReusedCpnList(List<String> list) {
        this.mUnReusedCpnList = list;
    }

    public void setUnSupportCallerPkgList(List<String> list) {
        this.mUnSupportCallerPkgList = list;
    }

    public void setUnSupportCpnList(List<String> list) {
        this.mUnSupportCpnList = list;
    }

    public void setUnSupportPkgList(List<String> list) {
        this.mUnSupportPkgList = list;
    }

    public void setUnusedZoomDisplayInfoPkgList(List<String> list) {
        this.mUnusedZoomDisplayInfoPkgList = list;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public void setVersionLimitPkgList(List<OplusZoomWindowSupportAppInfo> list) {
        this.mVersionLimitPkgList = list;
    }

    public void setVersionLimitReplyPkgList(List<OplusZoomWindowSupportAppInfo> list) {
        this.mVersionLimitReplyPkgList = list;
    }

    public void setZoomWindowSwitch(boolean z) {
        this.mZoomWindowSwitch = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OplusZoomWindowRUSConfig{");
        sb.append("version = " + this.mVersion);
        sb.append("\nZoomWindowSwitch = " + this.mZoomWindowSwitch);
        sb.append("\nShowToastSwitch = " + this.mShowToastSwitch);
        sb.append("\nOnlySupportPkgListSwitch = " + this.mOnlySupportPkgListSwitch);
        sb.append("\nPkgList = " + this.mPkgList);
        sb.append("\nReplyPkgList = " + this.mReplyPkgList);
        sb.append("\nUnSupportPkgList = " + this.mUnSupportPkgList);
        sb.append("\nmSupportStartZoomOnNewTaskSwitch = " + this.mSupportStartZoomOnNewTaskSwitch);
        sb.append("\nUnSupportCallerPkgList = " + this.mUnSupportCallerPkgList);
        sb.append("\nForcedShowToastPkgList = " + this.mForcedShowToastPkgList);
        sb.append("\nNotShowToastPkgList = " + this.mNotShowToastPkgList);
        sb.append("\nUnusedZoomDisplayInfoPkgList = " + this.mUnusedZoomDisplayInfoPkgList);
        sb.append("\nCpnList = " + this.mCpnList);
        sb.append("\nUnSupportCpnList = " + this.mUnSupportCpnList);
        sb.append("\nUnReusedCpnList = " + this.mUnReusedCpnList);
        sb.append("\nUnRelaunchCpnList = " + this.mUnRelaunchCpnList);
        sb.append("\nForcedRelaunchCpnList = " + this.mForcedRelaunchCpnList);
        sb.append("\nCornerRadius=" + this.mCornerRadius);
        sb.append("\nZoom Window size =  = " + this.mOplusZoomWindowSize.toString());
        sb.append("\nRegion = " + this.mOplusZoomWindowRegion.toString());
        sb.append("\nVersionLimitPkgList = " + this.mVersionLimitPkgList);
        sb.append("\nVersionLimitReplyPkgList = " + this.mVersionLimitReplyPkgList);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mVersion);
        parcel.writeByte(this.mZoomWindowSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mShowToastSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mOnlySupportPkgListSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mSupportStartZoomOnNewTaskSwitch ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.mPkgList);
        parcel.writeStringList(this.mReplyPkgList);
        parcel.writeStringList(this.mUnSupportPkgList);
        parcel.writeStringList(this.mUnSupportCallerPkgList);
        parcel.writeStringList(this.mForcedShowToastPkgList);
        parcel.writeStringList(this.mNotShowToastPkgList);
        parcel.writeStringList(this.mUnusedZoomDisplayInfoPkgList);
        parcel.writeStringList(this.mCpnList);
        parcel.writeStringList(this.mUnSupportCpnList);
        parcel.writeStringList(this.mUnReusedCpnList);
        parcel.writeStringList(this.mUnRelaunchCpnList);
        parcel.writeStringList(this.mForcedRelaunchCpnList);
        parcel.writeFloat(this.mCornerRadius);
        parcel.writeParcelable(this.mOplusZoomWindowSize, i);
        parcel.writeParcelable(this.mOplusZoomWindowRegion, i);
        parcel.writeParcelableList(this.mVersionLimitPkgList, i);
        parcel.writeParcelableList(this.mVersionLimitReplyPkgList, i);
    }

    public OplusZoomWindowRUSConfig() {
        this.mPkgList = new ArrayList();
        this.mReplyPkgList = new ArrayList();
        this.mUnSupportPkgList = new ArrayList();
        this.mUnSupportCallerPkgList = new ArrayList();
        this.mForcedShowToastPkgList = new ArrayList();
        this.mNotShowToastPkgList = new ArrayList();
        this.mUnusedZoomDisplayInfoPkgList = new ArrayList();
        this.mCpnList = new ArrayList();
        this.mUnSupportCpnList = new ArrayList();
        this.mUnReusedCpnList = new ArrayList();
        this.mUnRelaunchCpnList = new ArrayList();
        this.mForcedRelaunchCpnList = new ArrayList();
        this.mOplusZoomWindowSize = new OplusZoomWindowSize();
        this.mOplusZoomWindowRegion = new OplusZoomWindowRegion();
        this.mVersionLimitPkgList = new ArrayList();
        this.mVersionLimitReplyPkgList = new ArrayList();
    }
}
