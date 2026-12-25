package com.oplus.systemui.statusbar.pipeline.wifi.data;

import com.oplus.systemui.utils.OplusThemeController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWifiRepositoryImpl$wifiThemeAdapterState$1$themeListener$1 implements OplusThemeController.ThemeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusWifiRepositoryImpl this$0;

    @Override // com.oplus.systemui.utils.OplusThemeController.ThemeListener
    public final void onThemeChanged() {
        OplusWifiRepositoryImpl oplusWifiRepositoryImpl = this.this$0;
        WifiThemeAdapterState wifiThemeAdapterStateCalculateAdapterState = oplusWifiRepositoryImpl.calculateAdapterState(oplusWifiRepositoryImpl.oplusThemeController.isThirdTheme);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusWifiRepositoryImpl", "onThemeChanged state:" + wifiThemeAdapterStateCalculateAdapterState, null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(wifiThemeAdapterStateCalculateAdapterState);
    }
}
