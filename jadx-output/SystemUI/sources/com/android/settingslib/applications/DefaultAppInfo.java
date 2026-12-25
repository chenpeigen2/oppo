package com.android.settingslib.applications;

import android.app.AppGlobals;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import com.android.settingslib.widget.CandidateInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DefaultAppInfo extends CandidateInfo {
    public ComponentName componentName;
    public PackageManager mPm;
    public int userId;

    private ComponentInfo getComponentInfo() {
        int i = this.userId;
        try {
            ActivityInfo activityInfo = AppGlobals.getPackageManager().getActivityInfo(this.componentName, 0L, i);
            return activityInfo == null ? AppGlobals.getPackageManager().getServiceInfo(this.componentName, 0L, i) : activityInfo;
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.android.settingslib.widget.CandidateInfo
    public String getKey() {
        ComponentName componentName = this.componentName;
        if (componentName != null) {
            return componentName.flattenToString();
        }
        return null;
    }

    public String getSummary() {
        return null;
    }
}
