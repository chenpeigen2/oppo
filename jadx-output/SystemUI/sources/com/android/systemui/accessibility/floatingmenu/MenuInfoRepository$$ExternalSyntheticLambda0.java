package com.android.systemui.accessibility.floatingmenu;

import android.view.accessibility.AccessibilityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuInfoRepository$$ExternalSyntheticLambda0 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ MenuInfoRepository f$0;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.f$0.onTargetFeaturesChanged();
    }
}
