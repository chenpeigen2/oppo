package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.android.systemui.broadcast.BroadcastDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusMobileConnectionsRepositoryImpl$simState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BroadcastDispatcher f$0;
    public /* synthetic */ OplusMobileConnectionsRepositoryImpl$simState$1$receiver$1 f$1;
    public /* synthetic */ OplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BroadcastDispatcher broadcastDispatcher = this.f$0;
        OplusMobileConnectionsRepositoryImpl$simState$1$receiver$1 oplusMobileConnectionsRepositoryImpl$simState$1$receiver$1 = this.f$1;
        OplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1 oplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1 = this.f$2;
        broadcastDispatcher.unregisterReceiver(oplusMobileConnectionsRepositoryImpl$simState$1$receiver$1);
        broadcastDispatcher.unregisterReceiver(oplusMobileConnectionsRepositoryImpl$simState$1$serviceStateReceiver$1);
        return Unit.INSTANCE;
    }
}
