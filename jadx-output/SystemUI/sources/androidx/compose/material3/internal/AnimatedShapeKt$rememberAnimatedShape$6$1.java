package androidx.compose.material3.internal;

import androidx.compose.foundation.shape.CornerBasedShape;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AnimatedShapeKt$rememberAnimatedShape$6$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ AnimatedCornerBasedShapeState $state;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CornerBasedShape $newTarget;
        final /* synthetic */ AnimatedCornerBasedShapeState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnimatedCornerBasedShapeState animatedCornerBasedShapeState, CornerBasedShape cornerBasedShape, Continuation continuation) {
            super(2, continuation);
            this.$state = animatedCornerBasedShapeState;
            this.$newTarget = cornerBasedShape;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$state, this.$newTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnimatedCornerBasedShapeState animatedCornerBasedShapeState = this.$state;
                CornerBasedShape cornerBasedShape = this.$newTarget;
                this.label = 1;
                if (animatedCornerBasedShapeState.animateToShape(cornerBasedShape, this) == coroutine_suspended) {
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
    public AnimatedShapeKt$rememberAnimatedShape$6$1(Channel channel, AnimatedCornerBasedShapeState animatedCornerBasedShapeState, Continuation continuation) {
        super(2, continuation);
        this.$channel = channel;
        this.$state = animatedCornerBasedShapeState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AnimatedShapeKt$rememberAnimatedShape$6$1 animatedShapeKt$rememberAnimatedShape$6$1 = new AnimatedShapeKt$rememberAnimatedShape$6$1(this.$channel, this.$state, continuation);
        animatedShapeKt$rememberAnimatedShape$6$1.L$0 = obj;
        return animatedShapeKt$rememberAnimatedShape$6$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedShapeKt$rememberAnimatedShape$6$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0038 -> B:12:0x003b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L18
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3b
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r2
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            kotlinx.coroutines.channels.Channel r1 = r7.$channel
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()
            r4 = r8
        L2c:
            r7.L$0 = r4
            r7.L$1 = r1
            r7.label = r3
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            java.lang.Object r8 = r1.hasNext(r7)
            if (r8 != r0) goto L3b
            return r0
        L3b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L67
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            java.lang.Object r8 = r1.next()
            androidx.compose.foundation.shape.CornerBasedShape r8 = (androidx.compose.foundation.shape.CornerBasedShape) r8
            kotlinx.coroutines.channels.Channel r5 = r7.$channel
            java.lang.Object r5 = r5.mo11132tryReceivePtdJZtk()
            java.lang.Object r5 = kotlinx.coroutines.channels.ChannelResult.m11141getOrNullimpl(r5)
            androidx.compose.foundation.shape.CornerBasedShape r5 = (androidx.compose.foundation.shape.CornerBasedShape) r5
            if (r5 != 0) goto L5a
            goto L5b
        L5a:
            r8 = r5
        L5b:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1$1 r5 = new androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1$1
            androidx.compose.material3.internal.AnimatedCornerBasedShapeState r6 = r7.$state
            r5.<init>(r6, r8, r2)
            r8 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r4, r2, r2, r5, r8)
            goto L2c
        L67:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
