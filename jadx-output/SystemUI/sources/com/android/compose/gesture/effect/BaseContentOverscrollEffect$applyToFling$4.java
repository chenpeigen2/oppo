package com.android.compose.gesture.effect;

import com.android.compose.ui.util.SpaceVectorConverter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class BaseContentOverscrollEffect$applyToFling$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $performFling;
    final /* synthetic */ SpaceVectorConverter $this_applyToFling;
    final /* synthetic */ long $velocity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseContentOverscrollEffect this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.effect.BaseContentOverscrollEffect$applyToFling$4$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $performFling;
        final /* synthetic */ SpaceVectorConverter $this_applyToFling;
        final /* synthetic */ long $velocity;
        long J$0;
        long J$1;
        int label;
        final /* synthetic */ BaseContentOverscrollEffect this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, long j, BaseContentOverscrollEffect baseContentOverscrollEffect, SpaceVectorConverter spaceVectorConverter, Continuation continuation) {
            super(2, continuation);
            this.$performFling = function2;
            this.$velocity = j;
            this.this$0 = baseContentOverscrollEffect;
            this.$this_applyToFling = spaceVectorConverter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r7, r8, r9, r10, null, r14, 8) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r15)
                goto L80
            L12:
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
                r14 = 0
                return r14
            L19:
                kotlin.ResultKt.throwOnFailure(r15)
                goto L31
            L1d:
                kotlin.ResultKt.throwOnFailure(r15)
                kotlin.jvm.functions.Function2 r15 = r14.$performFling
                long r4 = r14.$velocity
                androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m4600boximpl(r4)
                r14.label = r3
                java.lang.Object r15 = r15.invoke(r1, r14)
                if (r15 != r0) goto L31
                goto L7f
            L31:
                androidx.compose.ui.unit.Velocity r15 = (androidx.compose.ui.unit.Velocity) r15
                long r3 = r15.packedValue
                long r5 = r14.$velocity
                long r5 = androidx.compose.ui.unit.Velocity.m4604minusAH228Gc(r5, r3)
                com.android.compose.gesture.effect.BaseContentOverscrollEffect r15 = r14.this$0
                androidx.compose.animation.core.Animatable r7 = com.android.compose.gesture.effect.BaseContentOverscrollEffect.access$getAnimatable$p(r15)
                r15 = 0
                java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
                com.android.compose.gesture.effect.BaseContentOverscrollEffect r15 = r14.this$0
                androidx.compose.animation.core.AnimationSpec r15 = com.android.compose.gesture.effect.BaseContentOverscrollEffect.access$getAnimationSpec$p(r15)
                r1 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                boolean r9 = r15 instanceof androidx.compose.animation.core.SpringSpec
                if (r9 == 0) goto L64
                androidx.compose.animation.core.SpringSpec r15 = (androidx.compose.animation.core.SpringSpec) r15
                float r9 = r15.getStiffness()
                float r15 = r15.getDampingRatio()
                androidx.compose.animation.core.SpringSpec r15 = androidx.compose.animation.core.AnimationSpecKt.spring(r15, r9, r1)
            L64:
                r9 = r15
                com.android.compose.ui.util.SpaceVectorConverter r15 = r14.$this_applyToFling
                float r15 = r15.mo4866toFloatTH1AsA0$1(r5)
                java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
                r14.J$0 = r3
                r14.J$1 = r5
                r14.label = r2
                r11 = 0
                r13 = 8
                r12 = r14
                java.lang.Object r14 = androidx.compose.animation.core.Animatable.animateTo$default(r7, r8, r9, r10, r11, r12, r13)
                if (r14 != r0) goto L80
            L7f:
                return r0
            L80:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.effect.BaseContentOverscrollEffect$applyToFling$4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseContentOverscrollEffect$applyToFling$4(Function2 function2, long j, BaseContentOverscrollEffect baseContentOverscrollEffect, SpaceVectorConverter spaceVectorConverter, Continuation continuation) {
        super(2, continuation);
        this.$performFling = function2;
        this.$velocity = j;
        this.this$0 = baseContentOverscrollEffect;
        this.$this_applyToFling = spaceVectorConverter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BaseContentOverscrollEffect$applyToFling$4 baseContentOverscrollEffect$applyToFling$4 = new BaseContentOverscrollEffect$applyToFling$4(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, continuation);
        baseContentOverscrollEffect$applyToFling$4.L$0 = obj;
        return baseContentOverscrollEffect$applyToFling$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseContentOverscrollEffect$applyToFling$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, null), 3);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
