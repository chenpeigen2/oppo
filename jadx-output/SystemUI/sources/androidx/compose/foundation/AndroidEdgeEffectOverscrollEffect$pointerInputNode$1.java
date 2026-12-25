package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidEdgeEffectOverscrollEffect$pointerInputNode$1 implements PointerInputEventHandler {
    public /* synthetic */ AndroidEdgeEffectOverscrollEffect this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AndroidEdgeEffectOverscrollEffect this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Continuation continuation) {
            super(2, continuation);
            this.this$0 = androidEdgeEffectOverscrollEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
        
            if (r13 == r0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        
            if (r13 != r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:17:0x0057). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L1d
                if (r1 != r2) goto L17
                java.lang.Object r1 = r12.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r13)
                goto L57
            L17:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r3
            L1d:
                java.lang.Object r1 = r12.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r13)
                goto L38
            L25:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                r1 = r13
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                r12.L$0 = r1
                r12.label = r4
                java.lang.Object r13 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r1, r3, r12, r2)
                if (r13 != r0) goto L38
                goto L56
            L38:
                androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r4 = r12.this$0
                long r5 = r13.m3773getIdJ3iCeTQ()
                r4.pointerId = r5
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r4 = r12.this$0
                long r5 = r13.m3776getPositionF1C5BW0()
                r4.pointerPosition = r5
            L4a:
                r12.L$0 = r1
                r12.label = r2
                androidx.compose.ui.input.pointer.PointerEventPass r13 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r13 = r1.awaitPointerEvent(r13, r12)
                if (r13 != r0) goto L57
            L56:
                return r0
            L57:
                androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
                java.util.List r13 = r13.getChanges()
                java.util.ArrayList r4 = new java.util.ArrayList
                int r5 = r13.size()
                r4.<init>(r5)
                r5 = r13
                java.util.Collection r5 = (java.util.Collection) r5
                int r5 = r5.size()
                r6 = 0
                r7 = r6
            L6f:
                if (r7 >= r5) goto L84
                java.lang.Object r8 = r13.get(r7)
                r9 = r8
                androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                boolean r9 = r9.getPressed()
                if (r9 == 0) goto L81
                r4.add(r8)
            L81:
                int r7 = r7 + 1
                goto L6f
            L84:
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r13 = r12.this$0
                int r5 = r4.size()
            L8a:
                if (r6 >= r5) goto La3
                java.lang.Object r7 = r4.get(r6)
                r8 = r7
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                long r8 = r8.m3773getIdJ3iCeTQ()
                long r10 = r13.pointerId
                boolean r8 = androidx.compose.ui.input.pointer.PointerId.m3765equalsimpl0(r8, r10)
                if (r8 == 0) goto La0
                goto La4
            La0:
                int r6 = r6 + 1
                goto L8a
            La3:
                r7 = r3
            La4:
                androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                if (r7 != 0) goto Laf
                java.lang.Object r13 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r4)
                r7 = r13
                androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            Laf:
                if (r7 == 0) goto Lc1
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r13 = r12.this$0
                long r5 = r7.m3773getIdJ3iCeTQ()
                r13.pointerId = r5
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r13 = r12.this$0
                long r5 = r7.m3776getPositionF1C5BW0()
                r13.pointerPosition = r5
            Lc1:
                boolean r13 = r4.isEmpty()
                if (r13 == 0) goto L4a
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r12 = r12.this$0
                r0 = -1
                r12.pointerId = r0
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(this.this$0, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }
}
