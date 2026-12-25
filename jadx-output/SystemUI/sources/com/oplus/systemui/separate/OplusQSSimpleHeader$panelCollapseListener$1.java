package com.oplus.systemui.separate;

import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSSimpleHeader$panelCollapseListener$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
        if (f == 0.0f) {
            this.this$0.setStatusBarAnimateChangeDisabled(false);
        }
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionEnd(float f, boolean z) {
        if (f == 0.0f) {
            this.this$0.setStatusBarAnimateChangeDisabled(false);
        }
    }
}
