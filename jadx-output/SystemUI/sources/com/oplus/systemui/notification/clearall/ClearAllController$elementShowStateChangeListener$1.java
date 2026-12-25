package com.oplus.systemui.notification.clearall;

import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplusos.systemui.common.rendercache.RenderBooster;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClearAllController$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ ClearAllController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "ClearAllController", "onElementShowingChanged", null, 8);
        this.this$0.updateVisibility(true);
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onFirstElementShowingChanged() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "ClearAllController", "onFirstElementShowingChanged", null, 8);
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onShadeShowingChanged(int i, boolean z) {
        RenderBooster renderBoosterEnsureRenderBooster$default;
        RenderBooster renderBoosterEnsureRenderBooster$default2;
        ClearAllController clearAllController = this.this$0;
        if (z && i == 0) {
            if (clearAllController.clearAll != null && !ScrimUtil.isBAnimLevel(false) && !GaussBlurUtils.isGaussBlurDisabled()) {
                ScrimControllerEx.Companion.getClass();
                if (!ScrimControllerEx.isThirdTheme) {
                    OplusClearAllButton oplusClearAllButton = clearAllController.clearAll;
                    if (oplusClearAllButton == null || (renderBoosterEnsureRenderBooster$default2 = RenderBooster.Companion.ensureRenderBooster$default(RenderBooster.Companion, oplusClearAllButton, null, 3)) == null) {
                        return;
                    }
                    RenderBooster.requestBooster$default(renderBoosterEnsureRenderBooster$default2, 9, false, 6);
                    return;
                }
            }
            OplusClearAllButton oplusClearAllButton2 = clearAllController.clearAll;
            if (oplusClearAllButton2 == null || (renderBoosterEnsureRenderBooster$default = RenderBooster.Companion.ensureRenderBooster$default(RenderBooster.Companion, oplusClearAllButton2, null, 3)) == null) {
                return;
            }
            RenderBooster.requestBooster$default(renderBoosterEnsureRenderBooster$default, 1, false, 6);
        }
    }
}
