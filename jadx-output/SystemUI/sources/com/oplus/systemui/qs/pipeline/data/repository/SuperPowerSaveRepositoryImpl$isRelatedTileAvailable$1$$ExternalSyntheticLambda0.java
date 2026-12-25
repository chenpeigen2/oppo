package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SuperPowerSaveRepositoryImpl$isRelatedTileAvailable$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SuperPowerSaveRepositoryImpl$isRelatedTileAvailable$1$superPowerReadyReceiver$1 f$0;
    public /* synthetic */ BroadcastDispatcher f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SuperPowerSaveRepositoryImpl$isRelatedTileAvailable$1$superPowerReadyReceiver$1 superPowerSaveRepositoryImpl$isRelatedTileAvailable$1$superPowerReadyReceiver$1 = this.f$0;
        BroadcastDispatcher broadcastDispatcher = this.f$1;
        LogUtil.i$default(LogUtil.TAG_QS, "SuperPowerSaveRepositoryImpl", "unregisterReceiver:  " + superPowerSaveRepositoryImpl$isRelatedTileAvailable$1$superPowerReadyReceiver$1, null, 8);
        broadcastDispatcher.unregisterReceiver(superPowerSaveRepositoryImpl$isRelatedTileAvailable$1$superPowerReadyReceiver$1);
        return Unit.INSTANCE;
    }
}
