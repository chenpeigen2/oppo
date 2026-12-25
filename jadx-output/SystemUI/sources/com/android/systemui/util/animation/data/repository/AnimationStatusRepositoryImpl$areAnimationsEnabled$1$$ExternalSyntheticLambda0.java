package com.android.systemui.util.animation.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AnimationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AnimationStatusRepositoryImpl f$0;
    public /* synthetic */ AnimationStatusRepositoryImpl$areAnimationsEnabled$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnimationStatusRepositoryImpl animationStatusRepositoryImpl = this.f$0;
        animationStatusRepositoryImpl.resolver.unregisterContentObserver(this.f$1);
        return Unit.INSTANCE;
    }
}
