package com.oplus.systemui.qs.slider.detail.tile.brightness;

import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DarkModeDetailTile$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ DarkModeDetailTile this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        DarkModeDetailTile darkModeDetailTile = this.this$0;
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) darkModeDetailTile.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS();
        boolean z = ((KeyguardRepositoryImpl) darkModeDetailTile.keyguardRepository).m5959isKeyguardShowing() && !((Boolean) darkModeDetailTile.keyguardRepository.isKeyguardOccluded().getValue()).booleanValue();
        LogUtil.i$default(LogUtil.TAG_QS, darkModeDetailTile.getTag(), PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onUiModeChanged: isSeparate:", ", isOnlyKeyguardShowing", zEnableSeparateNotificationAndQS, z), null, 8);
        if (zEnableSeparateNotificationAndQS) {
            OplusSeparateQSManager.collapseQSPanel$default(darkModeDetailTile.separateQSManager, false, true, false, null, 12);
        } else if (z) {
            darkModeDetailTile.notificationPanelController.hideQsWithoutAnimateInKeyguard();
        } else {
            darkModeDetailTile.notificationPanelController.collapseNotifPanelWithoutAnimate();
        }
    }
}
