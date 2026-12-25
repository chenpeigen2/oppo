package com.oplus.systemui.qs.pipeline.data.event;

import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CustomizeModifyQsTilesEvent$modifyTilesSignal$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusDevicepolicyManager f$0;
    public /* synthetic */ CustomizeModifyQsTilesEvent$modifyTilesSignal$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterOplusDevicePolicyObserver(this.f$1);
        return Unit.INSTANCE;
    }
}
