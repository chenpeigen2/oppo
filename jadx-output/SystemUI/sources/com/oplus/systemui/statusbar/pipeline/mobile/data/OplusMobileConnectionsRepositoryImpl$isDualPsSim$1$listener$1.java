package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.observer.DualSimStateObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        DualSimStateObserver.Companion companion = DualSimStateObserver.Companion;
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusMobileConnectionsRepository", KeyguardLogger$$ExternalSyntheticOutline0.m(" isDualSimOpen onchange:", companion.getInstance().isDualSimOpen()), null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(companion.getInstance().isDualSimOpen()));
    }
}
