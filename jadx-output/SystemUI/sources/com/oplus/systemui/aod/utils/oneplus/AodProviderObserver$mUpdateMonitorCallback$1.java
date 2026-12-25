package com.oplus.systemui.aod.utils.oneplus;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.utils.oneplus.AodProviderObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodProviderObserver$mUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ AodProviderObserver this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        AodProviderObserver aodProviderObserver = this.this$0;
        AodProviderObserver.Companion companion = AodProviderObserver.Companion;
        if (aodProviderObserver.isCanvasAodPkgInstalled()) {
            aodProviderObserver.registerCanvasAodObserver();
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, AodProviderObserver.Companion.getTAG(), "onUserUnlocked: not installed", null, 8);
        }
    }
}
