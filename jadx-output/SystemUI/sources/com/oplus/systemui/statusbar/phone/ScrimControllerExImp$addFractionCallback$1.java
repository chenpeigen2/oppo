package com.oplus.systemui.statusbar.phone;

import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimState;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScrimControllerExImp$addFractionCallback$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ ScrimControllerExImp this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onBlurFractionChange(float f) {
        ScrimControllerExImp scrimControllerExImp = this.this$0;
        ScrimControllerExImp.Companion companion = ScrimControllerExImp.Companion;
        ScrimView notificationsScrim = scrimControllerExImp.getScrimController().getNotificationsScrim();
        if (notificationsScrim != null) {
            notificationsScrim.invalidate();
        }
        ScrimController scrimController = scrimControllerExImp.getScrimController();
        if (scrimController.mExpansionAffectsAlpha || scrimController.getState() != ScrimState.KEYGUARD) {
            scrimControllerExImp.getScrimController().applyAndDispatchState();
        }
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
    }
}
