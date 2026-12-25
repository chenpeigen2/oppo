package com.android.systemui.bouncer.ui.composable;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinInputRow$playClearAllAnimation$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PinInputEntry $entry;
    final /* synthetic */ int $index;
    int label;
    final /* synthetic */ PinInputRow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinInputRow$playClearAllAnimation$2$1$1(PinInputRow pinInputRow, int i, PinInputEntry pinInputEntry, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pinInputRow;
        this.$index = i;
        this.$entry = pinInputEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PinInputRow$playClearAllAnimation$2$1$1(this.this$0, this.$index, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinInputRow$playClearAllAnimation$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r7.animateClearAllCollapse(r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L39
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.bouncer.ui.composable.PinInputRow r7 = r6.this$0
            com.android.systemui.bouncer.ui.composable.ShapeAnimations r7 = r7.getShapeAnimations()
            long r4 = r7.m5509getDismissStaggerDelayUwyO8pc()
            int r7 = r6.$index
            long r4 = kotlin.time.Duration.m11095timesUwyO8pc(r7, r4)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r4, r6)
            if (r7 != r0) goto L39
            goto L43
        L39:
            com.android.systemui.bouncer.ui.composable.PinInputEntry r7 = r6.$entry
            r6.label = r2
            java.lang.Object r6 = r7.animateClearAllCollapse(r6)
            if (r6 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputRow$playClearAllAnimation$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
