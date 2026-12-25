package com.oplus.backup.sdk.common.plugin;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BRPluginConfig implements Parcelable {
    public static final Parcelable.Creator<BRPluginConfig> CREATOR = new AnonymousClass1();
    public Bundle mBundle;
    public String mKey = new String(getUniqueID() + "_" + getVersion());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.backup.sdk.common.plugin.BRPluginConfig$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            BRPluginConfig bRPluginConfig = new BRPluginConfig();
            bRPluginConfig.mKey = parcel.readString();
            bRPluginConfig.mBundle = parcel.readBundle();
            return bRPluginConfig;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BRPluginConfig[i];
        }
    }

    public BRPluginConfig(Bundle bundle) {
        this.mBundle = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BRPluginConfig) {
            return getKey().equals(((BRPluginConfig) obj).getKey());
        }
        return false;
    }

    public String getBackupFolder() {
        return this.mBundle.getString("backupFolder");
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public int getDataPattern() {
        return this.mBundle.getInt("dataPattern", 0);
    }

    public Intent getIntent() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.backup.sdk", "com.oplus.backup.sdk.demo.ClockBRPluginService"));
        return intent;
    }

    public String getKey() {
        return this.mKey;
    }

    public String getOptimizedDirectory() {
        return this.mBundle.getString("loadTmpFolder");
    }

    public String[] getPluginClass() {
        return this.mBundle.getStringArray("pluginClass");
    }

    public String[] getTargetPackage() {
        return this.mBundle.getStringArray("targetPackage");
    }

    public String getUniqueID() {
        return this.mBundle.getString("uniqueID");
    }

    public int getVersion() {
        return (int) this.mBundle.getDouble("version");
    }

    public final int hashCode() {
        return getKey().hashCode();
    }

    public final String toString() {
        return "BRPluginConfig:" + this.mKey;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mKey);
        parcel.writeBundle(this.mBundle);
    }
}
