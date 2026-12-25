package com.oplus.backup.sdk.host;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BRPluginServiceInfo {
    public String mClassName;
    public Intent mIntent;
    public Bundle mMetaData;
    public String mOriginalID;
    public String mPackageName;
    public Bundle mParams;
    public String mParentID;
    public int mPriority;
    public int mThreadID;
    public int mUIGroup;
    public String mUniqueID;
    public int mVersion;

    public static String getString(Bundle bundle, String str) {
        String strValueOf;
        try {
            strValueOf = String.valueOf(bundle.getInt(str));
        } catch (Exception unused) {
            strValueOf = null;
        }
        if (strValueOf != null) {
            return strValueOf;
        }
        try {
            return bundle.getString(str);
        } catch (Exception unused2) {
            return strValueOf;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BRPluginServiceInfo) && hashCode() == ((BRPluginServiceInfo) obj).hashCode();
    }

    public String getClassName() {
        return this.mClassName;
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public Bundle getMetaData() {
        return this.mMetaData;
    }

    public String getOriginalID() {
        return this.mOriginalID;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public Bundle getParams() {
        return this.mParams;
    }

    public String getParentID() {
        return this.mParentID;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public int getThreadID() {
        return this.mThreadID;
    }

    public int getUIGroup() {
        return this.mUIGroup;
    }

    public String getUniqueID() {
        return this.mUniqueID;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public final int hashCode() {
        String str = this.mUniqueID;
        if (str != null) {
            return str.hashCode();
        }
        return -1;
    }

    public void setCmccUse(boolean z) {
    }

    public void setMetaData(Bundle bundle) {
        this.mMetaData = bundle;
        if (bundle != null) {
            this.mUniqueID = getString(bundle, "uniqueID");
            this.mThreadID = bundle.getInt("threadID", -1);
            this.mOriginalID = getString(bundle, "originalID");
            bundle.getBoolean("singleThread", false);
            bundle.getBoolean("isThirdSupport", false);
            bundle.getBoolean("isCmccUse", false);
            bundle.getBoolean("isOverseaUse", false);
            this.mUIGroup = bundle.getInt("uiGroup", -1);
            this.mPriority = bundle.getInt(AFConstants.EXTRA_PRIORITY, -1);
            this.mVersion = bundle.getInt("version", 0);
            String string = getString(bundle, "parentID");
            this.mParentID = string;
            if (TextUtils.isEmpty(string) || "0".equals(this.mParentID)) {
                this.mParentID = getString(bundle, "groupID");
            }
        }
    }

    public void setOriginalID(String str) {
        this.mOriginalID = str;
    }

    public void setOverseaUse(boolean z) {
    }

    public void setParams(Bundle bundle) {
        this.mParams = bundle;
    }

    public void setParentID(String str) {
        this.mParentID = str;
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    public void setSingleThread(boolean z) {
    }

    public void setThirdSupport(boolean z) {
    }

    public void setThreadID(int i) {
        this.mThreadID = i;
    }

    public void setUIGroup(int i) {
        this.mUIGroup = i;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public final String toString() {
        return "[BRPluginServiceInfo:" + getUniqueID() + ", " + getOriginalID() + ", " + getThreadID() + ", " + getVersion() + ", " + getParentID() + "]";
    }
}
