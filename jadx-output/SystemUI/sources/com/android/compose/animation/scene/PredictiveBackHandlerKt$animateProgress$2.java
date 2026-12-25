package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class PredictiveBackHandlerKt$animateProgress$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ SwipeAnimation $animation;
    final /* synthetic */ CoroutineScope $animationScope;
    final /* synthetic */ AnimationSpec $cancelSpec;
    final /* synthetic */ AnimationSpec $commitSpec;
    final /* synthetic */ Flow $progress;
    final /* synthetic */ MutableSceneTransitionLayoutStateImpl $state;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SwipeAnimation $animation;
        final /* synthetic */ Job $collectionJob;
        final /* synthetic */ MutableSceneTransitionLayoutStateImpl $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SwipeAnimation swipeAnimation, Job job, Continuation continuation) {
            super(2, continuation);
            this.$state = mutableSceneTransitionLayoutStateImpl;
            this.$animation = swipeAnimation;
            this.$collectionJob = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$state, this.$animation, this.$collectionJob, continuation);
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
                MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.$state;
                SwipeAnimation swipeAnimation = this.$animation;
                Job job = this.$collectionJob;
                this.label = 1;
                if (PredictiveBackHandlerKt.access$startTransition(mutableSceneTransitionLayoutStateImpl, swipeAnimation, job, this) == coroutine_suspended) {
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
    public PredictiveBackHandlerKt$animateProgress$2(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SwipeAnimation swipeAnimation, Flow flow, AnimationSpec animationSpec, AnimationSpec animationSpec2, Continuation continuation) {
        super(2, continuation);
        this.$animationScope = coroutineScope;
        this.$state = mutableSceneTransitionLayoutStateImpl;
        this.$animation = swipeAnimation;
        this.$progress = flow;
        this.$commitSpec = animationSpec;
        this.$cancelSpec = animationSpec2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PredictiveBackHandlerKt$animateProgress$2 predictiveBackHandlerKt$animateProgress$2 = new PredictiveBackHandlerKt$animateProgress$2(this.$animationScope, this.$state, this.$animation, this.$progress, this.$commitSpec, this.$cancelSpec, continuation);
        predictiveBackHandlerKt$animateProgress$2.L$0 = obj;
        return predictiveBackHandlerKt$animateProgress$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PredictiveBackHandlerKt$animateProgress$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job jobLaunch$default;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job jobLaunch$default2 = BuildersKt.launch$default(coroutineScope, null, null, new PredictiveBackHandlerKt$animateProgress$2$collectionJob$1(this.$progress, this.$animation, this.$commitSpec, this.$cancelSpec, this.$state, null), 3);
            CoroutineScope coroutineScope2 = this.$animationScope;
            if (coroutineScope2 != null && (jobLaunch$default = BuildersKt.launch$default(coroutineScope2, null, null, new AnonymousClass1(this.$state, this.$animation, jobLaunch$default2, null), 3)) != null) {
                return jobLaunch$default;
            }
            MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.$state;
            SwipeAnimation swipeAnimation = this.$animation;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(jobLaunch$default2);
            this.label = 1;
            if (PredictiveBackHandlerKt.access$startTransition(mutableSceneTransitionLayoutStateImpl, swipeAnimation, jobLaunch$default2, this) == coroutine_suspended) {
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
