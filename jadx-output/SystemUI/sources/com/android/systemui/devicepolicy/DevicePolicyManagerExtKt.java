package com.android.systemui.devicepolicy;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DevicePolicyManagerExtKt {
    public static final boolean areKeyguardShortcutsDisabled(DevicePolicyManager devicePolicyManager, ComponentName componentName, int i) {
        int keyguardDisabledFeatures = devicePolicyManager.getKeyguardDisabledFeatures(componentName, i);
        return (keyguardDisabledFeatures & 512) == 512 || (keyguardDisabledFeatures & Integer.MAX_VALUE) == Integer.MAX_VALUE;
    }
}
