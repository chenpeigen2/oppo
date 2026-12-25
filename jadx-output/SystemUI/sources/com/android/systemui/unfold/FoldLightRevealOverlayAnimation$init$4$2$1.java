package com.android.systemui.unfold;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isFolded;
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
            super(1, continuation);
            this.this$0 = foldLightRevealOverlayAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0131 A[Catch: all -> 0x0147, TRY_LEAVE, TryCatch #0 {all -> 0x0147, blocks: (B:30:0x00e7, B:33:0x011a, B:36:0x0131), top: B:52:0x00e7 }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        int label;
        final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
            super(1, continuation);
            this.this$0 = foldLightRevealOverlayAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = this.this$0;
                this.label = 1;
                if (FoldLightRevealOverlayAnimation.access$waitForGoToSleep(foldLightRevealOverlayAnimation, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$init$4$2$1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
        this.$isFolded = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$init$4$2$1(this.this$0, this.$isFolded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldLightRevealOverlayAnimation$init$4$2$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (com.android.systemui.util.kotlin.SuspendKt.race(r6, r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2f
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            kotlinx.coroutines.flow.Flow r6 = com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$getAreAnimationEnabled(r6)
            r5.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r6, r5)
            if (r6 != r0) goto L2f
            goto L57
        L2f:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5b
            boolean r6 = r5.$isFolded
            if (r6 != 0) goto L3c
            goto L5b
        L3c:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1 r6 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            r3 = 0
            r6.<init>(r1, r3)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$2 r1 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$2
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r4 = r5.this$0
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function1[] r6 = new kotlin.jvm.functions.Function1[]{r6, r1}
            r5.label = r2
            java.lang.Object r5 = com.android.systemui.util.kotlin.SuspendKt.race(r6, r5)
            if (r5 != r0) goto L58
        L57:
            return r0
        L58:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L5b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
