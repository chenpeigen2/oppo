package com.oplus.systemui.notification.blur;

import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationTiltShiftBlurController$blurFractionListener$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ OplusNotificationTiltShiftBlurController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onBlurFractionChange(float f) {
        OplusNotificationTiltShiftBlurController.access$onRowCollapseHideAlpha(this.this$0, f);
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
    }
}
