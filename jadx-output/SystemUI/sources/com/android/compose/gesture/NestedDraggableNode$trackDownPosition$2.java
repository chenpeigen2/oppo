package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableNode$trackDownPosition$2 extends RestrictedSuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NestedDraggableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$trackDownPosition$2(NestedDraggableNode nestedDraggableNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nestedDraggableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NestedDraggableNode$trackDownPosition$2 nestedDraggableNode$trackDownPosition$2 = new NestedDraggableNode$trackDownPosition$2(this.this$0, continuation);
        nestedDraggableNode$trackDownPosition$2.L$0 = obj;
        return nestedDraggableNode$trackDownPosition$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NestedDraggableNode$trackDownPosition$2) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r10 != r1) goto L23;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006f -> B:23:0x0072). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 != r4) goto L1e
            java.lang.Object r2 = r9.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L1b
            goto L72
        L1b:
            r10 = move-exception
            goto Ld8
        L1e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L24:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L1b
            goto L36
        L28:
            kotlin.ResultKt.throwOnFailure(r10)
            r9.L$0 = r0     // Catch: java.lang.Throwable -> L1b
            r9.label = r5     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r3, r9, r4)     // Catch: java.lang.Throwable -> L1b
            if (r10 != r1) goto L36
            goto L71
        L36:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.lang.Throwable -> L1b
            com.android.compose.gesture.NestedDraggableNode r2 = r9.this$0     // Catch: java.lang.Throwable -> L1b
            long r5 = r10.m3776getPositionF1C5BW0()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m2828boximpl(r5)     // Catch: java.lang.Throwable -> L1b
            com.android.compose.gesture.NestedDraggableNode.access$setLastFirstDown$p(r2, r3)     // Catch: java.lang.Throwable -> L1b
            com.android.compose.gesture.NestedDraggableNode r2 = r9.this$0     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r2 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r2)     // Catch: java.lang.Throwable -> L1b
            long r5 = r10.m3773getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerId r3 = androidx.compose.ui.input.pointer.PointerId.m3763boximpl(r5)     // Catch: java.lang.Throwable -> L1b
            int r5 = r10.m3779getTypeT8wyACA()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerType r5 = androidx.compose.ui.input.pointer.PointerType.m3796boximpl(r5)     // Catch: java.lang.Throwable -> L1b
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L1b
            r2 = r10
        L5f:
            r9.L$0 = r0     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> L1b
            r9.L$1 = r10     // Catch: java.lang.Throwable -> L1b
            r9.label = r4     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Main     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r10 = r0.awaitPointerEvent(r10, r9)     // Catch: java.lang.Throwable -> L1b
            if (r10 != r1) goto L72
        L71:
            return r1
        L72:
            androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10     // Catch: java.lang.Throwable -> L1b
            java.util.List r10 = r10.getChanges()     // Catch: java.lang.Throwable -> L1b
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L1b
            com.android.compose.gesture.NestedDraggableNode r3 = r9.this$0     // Catch: java.lang.Throwable -> L1b
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> L1b
        L80:
            boolean r5 = r10.hasNext()     // Catch: java.lang.Throwable -> L1b
            if (r5 == 0) goto Lc0
            java.lang.Object r5 = r10.next()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5     // Catch: java.lang.Throwable -> L1b
            boolean r6 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r5)     // Catch: java.lang.Throwable -> L1b
            if (r6 == 0) goto Laa
            java.util.LinkedHashMap r6 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r3)     // Catch: java.lang.Throwable -> L1b
            long r7 = r5.m3773getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerId r7 = androidx.compose.ui.input.pointer.PointerId.m3763boximpl(r7)     // Catch: java.lang.Throwable -> L1b
            int r5 = r5.m3779getTypeT8wyACA()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerType r5 = androidx.compose.ui.input.pointer.PointerType.m3796boximpl(r5)     // Catch: java.lang.Throwable -> L1b
            r6.put(r7, r5)     // Catch: java.lang.Throwable -> L1b
            goto L80
        Laa:
            boolean r6 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r5)     // Catch: java.lang.Throwable -> L1b
            if (r6 == 0) goto L80
            java.util.LinkedHashMap r6 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r3)     // Catch: java.lang.Throwable -> L1b
            long r7 = r5.m3773getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> L1b
            androidx.compose.ui.input.pointer.PointerId r5 = androidx.compose.ui.input.pointer.PointerId.m3763boximpl(r7)     // Catch: java.lang.Throwable -> L1b
            r6.remove(r5)     // Catch: java.lang.Throwable -> L1b
            goto L80
        Lc0:
            com.android.compose.gesture.NestedDraggableNode r10 = r9.this$0     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r10 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r10)     // Catch: java.lang.Throwable -> L1b
            int r10 = r10.size()     // Catch: java.lang.Throwable -> L1b
            if (r10 > 0) goto L5f
            com.android.compose.gesture.NestedDraggableNode r9 = r9.this$0
            java.util.LinkedHashMap r9 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r9)
            r9.clear()
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Ld8:
            com.android.compose.gesture.NestedDraggableNode r9 = r9.this$0
            java.util.LinkedHashMap r9 = com.android.compose.gesture.NestedDraggableNode.access$getPointersDown$p(r9)
            r9.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode$trackDownPosition$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
