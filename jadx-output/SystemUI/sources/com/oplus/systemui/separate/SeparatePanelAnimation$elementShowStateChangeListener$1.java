package com.oplus.systemui.separate;

import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeparatePanelAnimation$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ SeparatePanelAnimation this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onFirstElementShowingChanged() {
        SeparatePanelAnimation separatePanelAnimation = this.this$0;
        PanelAnimationEx panelAnimationEx = separatePanelAnimation.panelAnimationEx;
        if (panelAnimationEx.isFirstElementShowing()) {
            return;
        }
        separatePanelAnimation.lastFirstElementShowing = panelAnimationEx.isFirstElementShowing();
        separatePanelAnimation.lastTrackingMoveDistance = Float.NaN;
    }
}
