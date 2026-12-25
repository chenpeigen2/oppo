package com.android.systemui.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SysUiStateKt {
    private static final String TAG = "SysUIState";

    public static final boolean flagWithOptionalOverrides(long j, boolean z, int i, SceneContainerPlugin sceneContainerPlugin) {
        Boolean boolFlagValueOverride = sceneContainerPlugin != null ? sceneContainerPlugin.flagValueOverride(j, i) : null;
        return (boolFlagValueOverride == null || Boolean.valueOf(z).equals(boolFlagValueOverride)) ? z : boolFlagValueOverride.booleanValue();
    }
}
