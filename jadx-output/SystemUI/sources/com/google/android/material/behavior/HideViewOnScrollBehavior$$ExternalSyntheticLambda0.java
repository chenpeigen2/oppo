package com.google.android.material.behavior;

import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HideViewOnScrollBehavior$$ExternalSyntheticLambda0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ HideViewOnScrollBehavior f$0;
    public /* synthetic */ View f$1;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        HideViewOnScrollBehavior hideViewOnScrollBehavior = this.f$0;
        View view = this.f$1;
        if (hideViewOnScrollBehavior.disableOnTouchExploration && z && hideViewOnScrollBehavior.currentState == 1) {
            hideViewOnScrollBehavior.slideIn(view);
        }
    }
}
