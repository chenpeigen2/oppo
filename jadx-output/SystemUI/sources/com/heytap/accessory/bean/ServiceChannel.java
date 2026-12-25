package com.heytap.accessory.bean;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ServiceChannel {
    public static final int PRIORITY_HIGH = 2;
    public static final int PRIORITY_LOW = 0;
    public static final int PRIORITY_MEDIUM = 1;
    public static final int RELIABILITY_DISABLE = 4;
    public static final int RELIABILITY_ENABLE = 5;
    private int mChannelId;
    private int mClassType;
    private int mPriority;
    private int mReliability;

    public ServiceChannel(int i, int i2, int i3, int i4) {
        this.mChannelId = i;
        this.mPriority = i2;
        this.mReliability = i3;
        this.mClassType = i4;
    }

    public int getChannelId() {
        return this.mChannelId;
    }

    public int getClassType() {
        return this.mClassType;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public int getReliability() {
        return this.mReliability;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ServiceChannel{mChannelId=");
        sb.append(this.mChannelId);
        sb.append(", mPriority=");
        sb.append(this.mPriority);
        sb.append(", mReliability=");
        sb.append(this.mReliability);
        sb.append(", mClassType=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mClassType, '}');
    }
}
