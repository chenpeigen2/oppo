package com.android.keyguard;

import android.view.accessibility.AccessibilityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusLegacyLockIconViewController$$ExternalSyntheticLambda5 implements AccessibilityManager.AccessibilityStateChangeListener {
    public /* synthetic */ OplusLegacyLockIconViewController f$0;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.f$0;
        int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
        oplusLegacyLockIconViewController.updateAccessibility();
    }
}
