package com.oplus.systemui.qs;

import android.util.Log;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ OplusQSContainerImplController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        OplusQSContainerImplController oplusQSContainerImplController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSContainerImplController-->onElementShowingChanged");
        }
        if (oplusQSContainerImplController.mPanelAnimationEx.isElementShowing()) {
            oplusQSContainerImplController.updatePanelExpansion(oplusQSContainerImplController.mPanelExpandedFraction, true);
        }
    }
}
