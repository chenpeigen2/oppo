package com.android.systemui.communal.posturing.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PosturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PosturingRepositoryImpl f$0;
    public /* synthetic */ PosturingRepositoryImpl$positionState$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PosturingRepositoryImpl posturingRepositoryImpl = this.f$0;
        posturingRepositoryImpl.sensorManager.unregisterListener(this.f$1);
        posturingRepositoryImpl.algorithm.reset();
        return Unit.INSTANCE;
    }
}
