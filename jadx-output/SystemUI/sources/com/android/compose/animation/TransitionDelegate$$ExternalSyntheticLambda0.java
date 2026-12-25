package com.android.compose.animation;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransitionDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionDelegate f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransitionDelegate transitionDelegate = this.f$0;
        TransitionDelegate$transitionSource$2$1 transitionDelegate$transitionSource$2$1 = new TransitionDelegate$transitionSource$2$1();
        transitionDelegate$transitionSource$2$1.this$0 = transitionDelegate;
        transitionDelegate$transitionSource$2$1.isSourceVisible = true;
        transitionDelegate$transitionSource$2$1.onSourceVisibilityChanged = new TransitionDelegate$transitionSource$2$1$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        return transitionDelegate$transitionSource$2$1;
    }
}
