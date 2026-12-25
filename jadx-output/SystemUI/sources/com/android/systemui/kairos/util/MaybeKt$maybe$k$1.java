package com.android.systemui.kairos.util;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MaybeKt$maybe$k$1 implements Continuation {
    public /* synthetic */ Ref$ObjectRef $maybeResult;
    public EmptyCoroutineContext context;

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.context;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.$maybeResult;
        Object objM10817constructorimpl = !(obj instanceof Result.Failure) ? Result.m10817constructorimpl(new Maybe(MaybeKt.maybeOf(obj))) : Result.m10817constructorimpl(obj);
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = new Maybe(MaybeKt.maybeOf());
        }
        ref$ObjectRef.element = ((Maybe) objM10817constructorimpl).m5871unboximpl();
    }
}
