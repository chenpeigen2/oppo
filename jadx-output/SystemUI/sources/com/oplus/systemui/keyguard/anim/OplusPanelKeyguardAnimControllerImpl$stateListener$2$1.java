package com.oplus.systemui.keyguard.anim;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPanelKeyguardAnimControllerImpl$stateListener$2$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePostChange() {
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
        int state = ((StatusBarStateControllerImpl) oplusPanelKeyguardAnimControllerImpl.statusBarStateControllerImpl.get()).getState();
        KgdLogUtil.i("OplusPanelKeyguardAnimControllerImpl", "onStateChanged newState=" + state);
        ((StateFlowImpl) oplusPanelKeyguardAnimControllerImpl.getShadeState()).setValue(Integer.valueOf(state));
    }
}
