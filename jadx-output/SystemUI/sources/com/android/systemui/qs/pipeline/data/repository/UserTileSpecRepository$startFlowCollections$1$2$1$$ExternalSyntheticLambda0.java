package com.android.systemui.qs.pipeline.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class UserTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UserTileSpecRepository f$0;
    public /* synthetic */ UserTileSpecRepository$startFlowCollections$1$2$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserTileSpecRepository userTileSpecRepository = this.f$0;
        userTileSpecRepository.secureSettings.unregisterContentObserverSync(this.f$1);
        return Unit.INSTANCE;
    }
}
