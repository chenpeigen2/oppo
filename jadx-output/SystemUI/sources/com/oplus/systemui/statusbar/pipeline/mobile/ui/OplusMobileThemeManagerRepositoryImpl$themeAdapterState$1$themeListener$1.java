package com.oplus.systemui.statusbar.pipeline.mobile.ui;

import com.oplus.systemui.utils.OplusThemeController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileThemeManagerRepositoryImpl$themeAdapterState$1$themeListener$1 implements OplusThemeController.ThemeListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ OplusMobileThemeManagerRepositoryImpl this$0;

    @Override // com.oplus.systemui.utils.OplusThemeController.ThemeListener
    public final void onThemeChanged() {
        OplusMobileThemeManagerRepositoryImpl oplusMobileThemeManagerRepositoryImpl = this.this$0;
        MobileThemeAdapterState mobileThemeAdapterStateCalculateAdapterState = oplusMobileThemeManagerRepositoryImpl.calculateAdapterState(oplusMobileThemeManagerRepositoryImpl.oplusThemeController.isThirdTheme);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusMobileThemeManagerRepo", "onThemeChanged state:" + mobileThemeAdapterStateCalculateAdapterState, null, 8);
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(mobileThemeAdapterStateCalculateAdapterState);
    }
}
