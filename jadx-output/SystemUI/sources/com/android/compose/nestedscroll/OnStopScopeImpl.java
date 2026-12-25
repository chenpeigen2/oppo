package com.android.compose.nestedscroll;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OnStopScopeImpl implements OnStopScope {
    private final ScrollController controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnStopScopeImpl.this.flingToScroll(0.0f, null, this);
        }
    }

    public OnStopScopeImpl(ScrollController scrollController) {
        this.controller = scrollController;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.compose.nestedscroll.OnStopScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flingToScroll(float r5, androidx.compose.foundation.gestures.FlingBehavior r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.compose.nestedscroll.OnStopScopeImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$1 r0 = (com.android.compose.nestedscroll.OnStopScopeImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$1 r0 = new com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            float r5 = r0.F$0
            java.lang.Object r4 = r0.L$1
            androidx.compose.foundation.gestures.FlingBehavior r4 = (androidx.compose.foundation.gestures.FlingBehavior) r4
            java.lang.Object r4 = r0.L$0
            androidx.compose.foundation.gestures.FlingBehavior r4 = (androidx.compose.foundation.gestures.FlingBehavior) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L33:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$2$remainingVelocity$1 r7 = new com.android.compose.nestedscroll.OnStopScopeImpl$flingToScroll$2$remainingVelocity$1
            r7.<init>()
            r7.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r4
            r0.F$0 = r5
            r4 = 0
            r0.I$0 = r4
            r0.label = r3
            java.lang.Object r7 = r6.performFling(r7, r5, r0)
            if (r7 != r1) goto L61
            return r1
        L61:
            java.lang.Number r7 = (java.lang.Number) r7
            float r4 = r7.floatValue()
            float r5 = r5 - r4
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.nestedscroll.OnStopScopeImpl.flingToScroll(float, androidx.compose.foundation.gestures.FlingBehavior, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
