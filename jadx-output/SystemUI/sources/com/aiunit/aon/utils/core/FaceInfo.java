package com.aiunit.aon.utils.core;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FaceInfo implements Parcelable {
    private static final String CHARSET_UTF8 = "UTF-8";
    public static final Parcelable.Creator<FaceInfo> CREATOR = new AnonymousClass1();
    private Bundle mExtra;
    private int mHeight;
    private float mPitch;
    private float mRoll;
    private int mWidth;
    private float mYaw;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.aiunit.aon.utils.core.FaceInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            FaceInfo faceInfo = new FaceInfo();
            faceInfo.readFromParcel(parcel);
            return faceInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new FaceInfo[i];
        }
    }

    public FaceInfo() {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mYaw = -1.0f;
        this.mPitch = -1.0f;
        this.mRoll = -1.0f;
        this.mExtra = new Bundle();
    }

    public void addExtraFloatData(String str, float f) {
        if (this.mExtra == null) {
            this.mExtra = new Bundle();
        }
        this.mExtra.putFloat(str, f);
    }

    public void addExtraIntData(String str, int i) {
        if (this.mExtra == null) {
            this.mExtra = new Bundle();
        }
        this.mExtra.putInt(str, i);
    }

    public void addExtraStringData(String str, String str2) {
        if (this.mExtra == null) {
            this.mExtra = new Bundle();
        }
        this.mExtra.putString(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getExtraData() {
        return this.mExtra;
    }

    public int getmHeight() {
        return this.mHeight;
    }

    public float getmPitch() {
        return this.mPitch;
    }

    public float getmRoll() {
        return this.mRoll;
    }

    public int getmWidth() {
        return this.mWidth;
    }

    public float getmYaw() {
        return this.mYaw;
    }

    public void readFromParcel(Parcel parcel) {
        this.mWidth = parcel.readInt();
        this.mHeight = parcel.readInt();
        this.mYaw = parcel.readFloat();
        this.mPitch = parcel.readInt();
        this.mRoll = parcel.readInt();
        this.mExtra = parcel.readBundle(getClass().getClassLoader());
    }

    public void setmHeight(int i) {
        this.mHeight = i;
    }

    public void setmPitch(float f) {
        this.mPitch = f;
    }

    public void setmRoll(float f) {
        this.mRoll = f;
    }

    public void setmWidth(int i) {
        this.mWidth = i;
    }

    public void setmYaw(float f) {
        this.mYaw = f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mHeight);
        parcel.writeFloat(this.mYaw);
        parcel.writeFloat(this.mPitch);
        parcel.writeFloat(this.mRoll);
        parcel.writeBundle(this.mExtra);
    }

    public FaceInfo(int i, int i2, float f, float f2, float f3, Bundle bundle) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mYaw = f;
        this.mPitch = f2;
        this.mRoll = f3;
        this.mExtra = bundle;
    }

    public FaceInfo(int i, int i2, float f, float f2, float f3) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mYaw = f;
        this.mPitch = f2;
        this.mRoll = f3;
        this.mExtra = new Bundle();
    }
}
