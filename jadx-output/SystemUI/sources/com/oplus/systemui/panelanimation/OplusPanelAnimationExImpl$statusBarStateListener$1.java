package com.oplus.systemui.panelanimation;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPanelAnimationExImpl$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusPanelAnimationExImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        super.onStateChanged(i);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "PanelAnimationEx", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onStateChanged newState "), null, 8);
        OplusPanelAnimationExImpl oplusPanelAnimationExImpl = this.this$0;
        oplusPanelAnimationExImpl.updateElementShowing(oplusPanelAnimationExImpl.getPanelExpandFraction().getRawFraction(), 0.0f);
    }
}
