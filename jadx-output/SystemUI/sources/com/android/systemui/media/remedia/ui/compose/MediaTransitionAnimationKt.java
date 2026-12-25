package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaTransitionAnimationKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.ui.compose.MediaTransitionAnimationKt$synchronizeMediaState$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $expansion;
        final /* synthetic */ SceneKey $from;
        final /* synthetic */ MutableSceneTransitionLayoutState $state;
        final /* synthetic */ SceneKey $to;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.remedia.ui.compose.MediaTransitionAnimationKt$synchronizeMediaState$2$2, reason: invalid class name and collision with other inner class name */
        final class C03222 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $animationScope;
            final /* synthetic */ Ref$ObjectRef<ExpansionTransition> $currentTransition;
            final /* synthetic */ SceneKey $from;
            final /* synthetic */ MutableSceneTransitionLayoutState $state;
            final /* synthetic */ SceneKey $to;
            /* synthetic */ float F$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03222(SceneKey sceneKey, SceneKey sceneKey2, Ref$ObjectRef ref$ObjectRef, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.$from = sceneKey;
                this.$to = sceneKey2;
                this.$currentTransition = ref$ObjectRef;
                this.$state = mutableSceneTransitionLayoutState;
                this.$animationScope = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03222 c03222 = new C03222(this.$from, this.$to, this.$currentTransition, this.$state, this.$animationScope, continuation);
                c03222.F$0 = ((Number) obj).floatValue();
                return c03222;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03222) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v8, types: [T, com.android.compose.animation.scene.content.state.TransitionState$Transition, com.android.systemui.media.remedia.ui.compose.ExpansionTransition] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                float f = this.F$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (f == 0.0f) {
                    MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$state;
                    Ref$ObjectRef<ExpansionTransition> ref$ObjectRef = this.$currentTransition;
                    mutableSceneTransitionLayoutState.snapTo(this.$from, mutableSceneTransitionLayoutState.getTransitionState().getCurrentOverlays());
                    ref$ObjectRef.element = null;
                } else if (f == 1.0f) {
                    MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState2 = this.$state;
                    Ref$ObjectRef<ExpansionTransition> ref$ObjectRef2 = this.$currentTransition;
                    mutableSceneTransitionLayoutState2.snapTo(this.$to, mutableSceneTransitionLayoutState2.getTransitionState().getCurrentOverlays());
                    ref$ObjectRef2.element = null;
                } else {
                    ExpansionTransition expansionTransition = this.$currentTransition.element;
                    if (expansionTransition != null) {
                        expansionTransition.setProgress(f);
                        return Unit.INSTANCE;
                    }
                    ?? expansionTransition2 = new ExpansionTransition(f, this.$from, this.$to);
                    this.$currentTransition.element = expansionTransition2;
                    this.$state.startTransitionImmediately(this.$animationScope, expansionTransition2, true);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, Function0 function0, SceneKey sceneKey, SceneKey sceneKey2, Continuation continuation) {
            super(2, continuation);
            this.$expansion = function0;
            this.$from = sceneKey;
            this.$to = sceneKey2;
            this.$state = mutableSceneTransitionLayoutState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$state, this.$expansion, this.$from, this.$to, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                Function0 function0 = this.$expansion;
                MediaTransitionAnimationKt$synchronizeMediaState$2$$ExternalSyntheticLambda0 mediaTransitionAnimationKt$synchronizeMediaState$2$$ExternalSyntheticLambda0 = new MediaTransitionAnimationKt$synchronizeMediaState$2$$ExternalSyntheticLambda0();
                mediaTransitionAnimationKt$synchronizeMediaState$2$$ExternalSyntheticLambda0.f$0 = function0;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(mediaTransitionAnimationKt$synchronizeMediaState$2$$ExternalSyntheticLambda0);
                C03222 c03222 = new C03222(this.$from, this.$to, ref$ObjectRefM, this.$state, coroutineScope, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$2 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.label = 1;
                if (FlowKt.collectLatest(flowSnapshotFlow, c03222, this) == coroutine_suspended) {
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

    public static final Object synchronizeMediaState(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, Function0 function0, SceneKey sceneKey, SceneKey sceneKey2, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(mutableSceneTransitionLayoutState, function0, sceneKey, sceneKey2, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
