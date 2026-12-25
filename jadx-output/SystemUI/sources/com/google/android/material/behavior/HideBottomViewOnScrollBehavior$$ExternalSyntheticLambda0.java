package com.google.android.material.behavior;

import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HideBottomViewOnScrollBehavior$$ExternalSyntheticLambda0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ HideBottomViewOnScrollBehavior f$0;
    public /* synthetic */ View f$1;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = this.f$0;
        View view = this.f$1;
        if (z && hideBottomViewOnScrollBehavior.currentState == 1) {
            hideBottomViewOnScrollBehavior.slideUp(view);
        }
    }
}
