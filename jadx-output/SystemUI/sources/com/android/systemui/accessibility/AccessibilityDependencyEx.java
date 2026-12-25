package com.android.systemui.accessibility;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AccessibilityDependencyEx {
    private final Lazy oplusMagnificationSettingsEx$delegate = LazyKt__LazyJVMKt.lazy(new AccessibilityDependencyEx$$ExternalSyntheticLambda0());

    public AccessibilityDependencyEx(Context context) {
    }

    public OplusMagnificationSettingsEx getOplusMagnificationSettingsEx() {
        return (OplusMagnificationSettingsEx) this.oplusMagnificationSettingsEx$delegate.getValue();
    }
}
