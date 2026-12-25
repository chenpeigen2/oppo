package com.android.systemui.util.kotlin;

import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PackageManagerExtKt {
    public static final boolean isComponentActuallyEnabled(PackageManager packageManager, ComponentInfo componentInfo) {
        Assert.isNotMainThread();
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentInfo.getComponentName());
        return componentEnabledSetting != 0 ? componentEnabledSetting == 1 : componentInfo.isEnabled();
    }
}
