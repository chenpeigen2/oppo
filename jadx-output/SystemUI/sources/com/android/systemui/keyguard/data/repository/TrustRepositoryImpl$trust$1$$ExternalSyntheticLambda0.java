package com.android.systemui.keyguard.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TrustRepositoryImpl$trust$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TrustRepositoryImpl f$0;
    public /* synthetic */ TrustRepositoryImpl$trust$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TrustRepositoryImpl trustRepositoryImpl = this.f$0;
        TrustRepositoryImpl$trust$1$callback$1 trustRepositoryImpl$trust$1$callback$1 = this.f$1;
        trustRepositoryImpl.logger.trustListenerUnregistered();
        trustRepositoryImpl.trustManager.unregisterTrustListener(trustRepositoryImpl$trust$1$callback$1);
        return Unit.INSTANCE;
    }
}
