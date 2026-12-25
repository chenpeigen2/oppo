package com.android.systemui.keyguard.domain.interactor.scenetransition;

import com.android.compose.animation.scene.ObservableTransitionState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LockscreenSceneTransitionInteractor$handleTransition$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ObservableTransitionState.Transition $transition;
    int label;
    final /* synthetic */ LockscreenSceneTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ ObservableTransitionState.Transition $transition;
        public /* synthetic */ LockscreenSceneTransitionInteractor this$0;

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
        
            if (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$startTransitionToUndefined(r1, r2) == r9) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        
            if (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$startTransitionFromUndefinedToLockscreenTargetState(r1, r2) == r9) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
        
            if (r1.transitionKtfToFinishedInState(r7, "transition not from LS and currentScene != LS", r2) == r9) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.android.compose.animation.scene.SceneKey r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.compose.animation.scene.ObservableTransitionState$Transition r0 = r7.$transition
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r1 = r7.this$0
                boolean r2 = r9 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1$emit$1
                if (r2 == 0) goto L17
                r2 = r9
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1$emit$1 r2 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1$emit$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1$emit$1 r2 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2$1$emit$1
                r2.<init>(r7, r9)
            L1c:
                java.lang.Object r7 = r2.result
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r2.label
                r4 = 3
                r5 = 2
                r6 = 1
                if (r3 == 0) goto L4e
                if (r3 == r6) goto L46
                if (r3 == r5) goto L3e
                if (r3 != r4) goto L37
                java.lang.Object r8 = r2.L$0
                com.android.compose.animation.scene.SceneKey r8 = (com.android.compose.animation.scene.SceneKey) r8
                kotlin.ResultKt.throwOnFailure(r7)
                goto L9f
            L37:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3e:
                java.lang.Object r8 = r2.L$0
                com.android.compose.animation.scene.SceneKey r8 = (com.android.compose.animation.scene.SceneKey) r8
                kotlin.ResultKt.throwOnFailure(r7)
                goto L85
            L46:
                java.lang.Object r8 = r2.L$0
                com.android.compose.animation.scene.SceneKey r8 = (com.android.compose.animation.scene.SceneKey) r8
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6c
            L4e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.compose.animation.scene.ContentKey r7 = r0.getFromContent()
                com.android.compose.animation.scene.SceneKey r3 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
                if (r7 == 0) goto L70
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r2.L$0 = r7
                r2.label = r6
                java.lang.Object r7 = com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$startTransitionToUndefined(r1, r2)
                if (r7 != r9) goto L6c
                goto L9e
            L6c:
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$collectProgress(r1, r0)
                goto L88
            L70:
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
                if (r7 == 0) goto L8b
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r2.L$0 = r7
                r2.label = r5
                java.lang.Object r7 = com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$startTransitionFromUndefinedToLockscreenTargetState(r1, r2)
                if (r7 != r9) goto L85
                goto L9e
            L85:
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$collectProgress(r1, r0)
            L88:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L8b:
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r2.L$0 = r8
                r2.label = r4
                java.lang.String r8 = "transition not from LS and currentScene != LS"
                java.lang.Object r7 = r1.transitionKtfToFinishedInState(r7, r8, r2)
                if (r7 != r9) goto L9f
            L9e:
                return r9
            L9f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2.AnonymousClass1.emit(com.android.compose.animation.scene.SceneKey, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenSceneTransitionInteractor$handleTransition$2(ObservableTransitionState.Transition transition, LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.$transition = transition;
        this.this$0 = lockscreenSceneTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenSceneTransitionInteractor$handleTransition$2(this.$transition, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenSceneTransitionInteractor$handleTransition$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowCurrentScene = this.$transition.currentScene();
            ObservableTransitionState.Transition transition = this.$transition;
            LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$transition = transition;
            anonymousClass1.this$0 = lockscreenSceneTransitionInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowCurrentScene.collect(anonymousClass1, this) == coroutine_suspended) {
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
