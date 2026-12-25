package com.oplus.systemui.qs.tiles;

import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DarkModeTile$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ DarkModeTile this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        DarkModeTile darkModeTile = this.this$0;
        QSTileImpl.H h = darkModeTile.mHandler;
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) darkModeTile.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS();
        boolean z = ((KeyguardRepositoryImpl) darkModeTile.keyguardRepository).m5959isKeyguardShowing() && !((Boolean) darkModeTile.keyguardRepository.isKeyguardOccluded().getValue()).booleanValue();
        LogUtil.i$default(LogUtil.TAG_QS, darkModeTile.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onUiModeChanged: isSeparate-", "; isOnlyKeyguardShowing-", zEnableSeparateNotificationAndQS, z), null, 8);
        if (zEnableSeparateNotificationAndQS) {
            OplusSeparateQSManager.collapseQSPanel$default(darkModeTile.separateQSManager, false, true, false, null, 12);
        } else if (z) {
            darkModeTile.notifiPanelController.hideQsWithoutAnimateInKeyguard();
        } else {
            darkModeTile.notifiPanelController.collapseNotifPanelWithoutAnimate();
        }
        h.removeCallbacks(darkModeTile.refreshRunnable);
        h.postDelayed(darkModeTile.refreshRunnable, 200L);
    }
}
