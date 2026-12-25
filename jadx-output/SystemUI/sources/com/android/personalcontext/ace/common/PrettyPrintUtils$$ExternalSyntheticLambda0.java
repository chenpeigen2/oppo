package com.android.personalcontext.ace.common;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextHint;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PrettyPrintUtils$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        IPublishedContextHint iPublishedContextHint = (IPublishedContextHint) obj;
        Object contextHint = iPublishedContextHint.getContextHint();
        Object objInvoke = function1.invoke(contextHint);
        if (objInvoke != null) {
            contextHint = objInvoke;
        }
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(RenderTokenUtils.INSTANCE.hasRendererToken(iPublishedContextHint) ? "!" : "", contextHint.getClass().getSimpleName(), objInvoke != null ? "*" : "");
    }
}
