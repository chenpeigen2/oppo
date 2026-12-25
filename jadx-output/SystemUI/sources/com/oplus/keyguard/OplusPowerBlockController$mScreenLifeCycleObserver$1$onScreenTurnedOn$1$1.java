package com.oplus.keyguard;

import android.view.ViewTreeObserver;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ ViewTreeObserver $it;
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (!this.this$0.mFpAuthInScreenOff) {
            SystemUIThreadUtil.getMainHandler().removeCallbacks(this.this$0.mBlockTimeOut);
        }
        this.$it.removeOnGlobalLayoutListener(this);
        OplusPowerBlockController oplusPowerBlockController = this.this$0;
        oplusPowerBlockController.mInOccluding = false;
        oplusPowerBlockController.updatePowerBlock("GlobalLayout");
    }
}
