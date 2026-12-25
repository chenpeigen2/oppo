package com.oplus.compatui;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class Entity {
    protected String mConfig;
    protected String mCustomConfigBody;
    protected int mInstalled;
    protected int mMode;
    protected String mPackageName;
    protected int mSources;
    protected int mStatus;
    protected String mUseFunction;
    protected String mVersion;

    public Entity(String str, String str2, int i, int i2, String str3, String str4, int i3, int i4) {
        this.mPackageName = str;
        this.mUseFunction = str2;
        this.mConfig = str3;
        this.mSources = i4;
        this.mStatus = i;
        this.mMode = i3;
        this.mVersion = str4;
        this.mInstalled = i2;
        this.mCustomConfigBody = "";
    }

    public String getConfig() {
        return this.mConfig;
    }

    public String getCustomConfig() {
        return this.mCustomConfigBody;
    }

    public int getInstalled() {
        return this.mInstalled;
    }

    public int getMode() {
        return this.mMode;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public int getSources() {
        return this.mSources;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public String getUseFunction() {
        return this.mUseFunction;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Entity{mPackageName=");
        sb.append(this.mPackageName);
        sb.append(", mUseFunction=");
        sb.append(this.mUseFunction);
        sb.append(", mConfig=");
        sb.append(this.mConfig);
        sb.append(", mSources=");
        sb.append(this.mSources);
        sb.append(", mStatus=");
        sb.append(this.mStatus);
        sb.append(", mMode=");
        sb.append(this.mMode);
        sb.append(", mCustomConfigBody=");
        sb.append(this.mCustomConfigBody);
        sb.append(", mVersion=");
        sb.append(this.mVersion);
        sb.append(", mInstalled=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mInstalled, '}');
    }

    public Entity() {
    }

    public Entity(String str, String str2, int i, int i2, String str3, String str4, int i3, int i4, String str5) {
        this.mPackageName = str;
        this.mUseFunction = str2;
        this.mConfig = str3;
        this.mSources = i4;
        this.mStatus = i;
        this.mMode = i3;
        this.mVersion = str4;
        this.mInstalled = i2;
        this.mCustomConfigBody = str5;
    }

    public Entity(String str, String str2, String str3, int i, int i2, int i3, String str4, String str5, int i4) {
        this.mPackageName = str;
        this.mUseFunction = str2;
        this.mConfig = str3;
        this.mSources = i;
        this.mStatus = i2;
        this.mMode = i3;
        this.mCustomConfigBody = str4;
        this.mVersion = str5;
        this.mInstalled = i4;
    }
}
