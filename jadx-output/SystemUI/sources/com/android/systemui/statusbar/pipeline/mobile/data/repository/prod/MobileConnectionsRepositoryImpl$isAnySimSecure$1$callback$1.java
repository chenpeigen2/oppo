package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MobileConnectionsRepositoryImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, int i2, int i3) {
        MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = this.this$0;
        mobileConnectionsRepositoryImpl.logger.logOnSimStateChanged();
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(mobileConnectionsRepositoryImpl.getIsAnySimSecure()));
    }
}
