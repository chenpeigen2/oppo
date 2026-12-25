package com.android.systemui.navigationbar.gestural.domain;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class GestureInteractor$topActivityBlocked$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        GestureInteractor$topActivityBlocked$1 gestureInteractor$topActivityBlocked$1 = new GestureInteractor$topActivityBlocked$1(4, (Continuation) obj4);
        gestureInteractor$topActivityBlocked$1.L$0 = (TaskInfo) obj;
        gestureInteractor$topActivityBlocked$1.L$1 = (Set) obj2;
        gestureInteractor$topActivityBlocked$1.L$2 = (Set) obj3;
        return gestureInteractor$topActivityBlocked$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            com.android.systemui.navigationbar.gestural.domain.TaskInfo r0 = (com.android.systemui.navigationbar.gestural.domain.TaskInfo) r0
            java.lang.Object r1 = r3.L$1
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Object r2 = r3.L$2
            java.util.Set r2 = (java.util.Set) r2
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r3.label
            if (r3 != 0) goto L4c
            kotlin.ResultKt.throwOnFailure(r4)
            if (r0 == 0) goto L46
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r3 = kotlin.collections.SetsKt___SetsKt.plus(r1, r2)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L2e
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L2e
            goto L46
        L2e:
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L46
            java.lang.Object r4 = r3.next()
            com.android.systemui.navigationbar.gestural.domain.TaskMatcher r4 = (com.android.systemui.navigationbar.gestural.domain.TaskMatcher) r4
            boolean r4 = r4.matches(r0)
            if (r4 == 0) goto L32
            r3 = 1
            goto L47
        L46:
            r3 = 0
        L47:
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r3
        L4c:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r3)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$topActivityBlocked$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
