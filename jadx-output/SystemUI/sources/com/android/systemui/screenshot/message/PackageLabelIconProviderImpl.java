package com.android.systemui.screenshot.message;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PackageLabelIconProviderImpl implements PackageLabelIconProvider {
    private final PackageManager packageManager;

    public PackageLabelIconProviderImpl(PackageManager packageManager) {
        this.packageManager = packageManager;
    }

    @Override // com.android.systemui.screenshot.message.PackageLabelIconProvider
    public Object getPackageLabelIcon(ComponentName componentName, UserHandle userHandle, Continuation continuation) throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo = this.packageManager.getActivityInfo(componentName, PackageManager.ComponentInfoFlags.of(0L));
        return new LabeledIcon(activityInfo.loadLabel(this.packageManager), this.packageManager.getUserBadgedIcon(this.packageManager.getActivityIcon(componentName), userHandle));
    }
}
