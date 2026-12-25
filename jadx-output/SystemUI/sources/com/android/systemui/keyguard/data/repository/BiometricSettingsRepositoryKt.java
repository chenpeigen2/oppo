package com.android.systemui.keyguard.data.repository;

import android.app.admin.DevicePolicyManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BiometricSettingsRepositoryKt {
    private static final String TAG = "BiometricsRepositoryImpl";

    public static final boolean isNotActive(DevicePolicyManager devicePolicyManager, int i, int i2) {
        return (devicePolicyManager.getKeyguardDisabledFeatures(null, i) & i2) == 0;
    }
}
