package com.android.systemui.keyguard.domain.interactor.scenetransition;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.LockscreenSceneTransitionRepository;
import com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.UUID;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenSceneTransitionInteractor implements CoreStartable {
    private final CoroutineScope applicationScope;
    private UUID currentTransitionId;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final PowerInteractor powerInteractor;
    private Job progressJob;
    private final LockscreenSceneTransitionRepository repository;
    private final SceneInteractor sceneInteractor;
    private Job transitionCurrentSceneJob;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockscreenSceneTransitionInteractor.this.finishCurrentTransition(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startAndFinishTransitionTo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C14131(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockscreenSceneTransitionInteractor.this.startAndFinishTransitionTo(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14141(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockscreenSceneTransitionInteractor.this.startTransition(null, this);
        }
    }

    public LockscreenSceneTransitionInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, CoroutineScope coroutineScope, SceneInteractor sceneInteractor, LockscreenSceneTransitionRepository lockscreenSceneTransitionRepository, PowerInteractor powerInteractor) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.applicationScope = coroutineScope;
        this.sceneInteractor = sceneInteractor;
        this.repository = lockscreenSceneTransitionRepository;
        this.powerInteractor = powerInteractor;
    }

    public static final void access$collectProgress(LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, ObservableTransitionState.Transition transition) {
        Job job = lockscreenSceneTransitionInteractor.progressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        lockscreenSceneTransitionInteractor.progressJob = BuildersKt.launch$default(lockscreenSceneTransitionInteractor.applicationScope, null, null, new LockscreenSceneTransitionInteractor$collectProgress$1(transition, lockscreenSceneTransitionInteractor, null), 3);
    }

    public static final Object access$handleIdle(LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, ObservableTransitionState observableTransitionState, ObservableTransitionState.Idle idle, Continuation continuation) {
        KeyguardState from;
        Object objFinishCurrentTransition;
        Object objStartAndFinishTransitionTo;
        Job job = lockscreenSceneTransitionInteractor.transitionCurrentSceneJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        if (!(observableTransitionState instanceof ObservableTransitionState.Idle)) {
            if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
            boolean z = false;
            boolean z2 = (Intrinsics.areEqual(idle.getCurrentScene(), transition.getToContent()) && !CollectionsKt___CollectionsKt.contains(idle.getCurrentOverlays(), transition.getFromContent())) || CollectionsKt___CollectionsKt.contains(idle.getCurrentOverlays(), transition.getToContent());
            SceneKey currentScene = idle.getCurrentScene();
            SceneKey sceneKey = Scenes.Lockscreen;
            if (Intrinsics.areEqual(currentScene, sceneKey) && idle.getCurrentOverlays().isEmpty() && lockscreenSceneTransitionInteractor.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo() != KeyguardState.UNDEFINED) {
                z = true;
            }
            if ((lockscreenSceneTransitionInteractor.currentTransitionId != null && z2) || z) {
                Object objFinishCurrentTransition2 = lockscreenSceneTransitionInteractor.finishCurrentTransition(continuation);
                return objFinishCurrentTransition2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishCurrentTransition2 : Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(idle.getCurrentScene(), sceneKey) && idle.getCurrentOverlays().isEmpty()) {
                from = (KeyguardState) lockscreenSceneTransitionInteractor.repository.getNextLockscreenTargetState().getValue();
                if (from == null) {
                    from = ((TransitionStep) lockscreenSceneTransitionInteractor.transitionInteractor.getStartedKeyguardTransitionStep().getValue()).getFrom();
                }
            } else {
                from = KeyguardState.UNDEFINED;
            }
            if (lockscreenSceneTransitionInteractor.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo() == from) {
                return (lockscreenSceneTransitionInteractor.currentTransitionId == null || (objFinishCurrentTransition = lockscreenSceneTransitionInteractor.finishCurrentTransition(continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objFinishCurrentTransition;
            }
            Object objStartAndFinishTransitionTo2 = lockscreenSceneTransitionInteractor.startAndFinishTransitionTo(from, "Idle after non-KTF relevant transition", continuation);
            return objStartAndFinishTransitionTo2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAndFinishTransitionTo2 : Unit.INSTANCE;
        }
        ObservableTransitionState.Idle idle2 = (ObservableTransitionState.Idle) observableTransitionState;
        SceneKey currentScene2 = idle.getCurrentScene();
        SceneKey sceneKey2 = Scenes.Lockscreen;
        String str = "";
        if (Intrinsics.areEqual(currentScene2, sceneKey2) && (!Intrinsics.areEqual(idle2.getCurrentScene(), sceneKey2) || (!idle2.getCurrentOverlays().isEmpty() && idle.getCurrentOverlays().isEmpty()))) {
            KeyguardState nextLockscreenTargetState = lockscreenSceneTransitionInteractor.getNextLockscreenTargetState();
            if (!idle.getCurrentOverlays().isEmpty()) {
                str = " Overlays: " + idle.getCurrentOverlays();
            }
            objStartAndFinishTransitionTo = lockscreenSceneTransitionInteractor.startAndFinishTransitionTo(nextLockscreenTargetState, "snap to Idle on LS".concat(str), continuation);
            if (objStartAndFinishTransitionTo != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objStartAndFinishTransitionTo = Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(idle.getCurrentScene(), sceneKey2) && idle.getCurrentOverlays().isEmpty()) {
            objStartAndFinishTransitionTo = Unit.INSTANCE;
        } else {
            KeyguardState keyguardState = KeyguardState.UNDEFINED;
            SceneKey currentScene3 = idle.getCurrentScene();
            if (!idle.getCurrentOverlays().isEmpty()) {
                str = " Overlays: " + idle.getCurrentOverlays();
            }
            objStartAndFinishTransitionTo = lockscreenSceneTransitionInteractor.startAndFinishTransitionTo(keyguardState, "snap to Idle on " + currentScene3 + str, continuation);
            if (objStartAndFinishTransitionTo != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objStartAndFinishTransitionTo = Unit.INSTANCE;
            }
        }
        return objStartAndFinishTransitionTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAndFinishTransitionTo : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleTransition(com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r6, com.android.compose.animation.scene.ObservableTransitionState r7, com.android.compose.animation.scene.ObservableTransitionState.Transition r8, kotlin.coroutines.Continuation r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L37
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.android.compose.animation.scene.ObservableTransitionState$Transition r8 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r8
            java.lang.Object r7 = r0.L$0
            com.android.compose.animation.scene.ObservableTransitionState r7 = (com.android.compose.animation.scene.ObservableTransitionState) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto Ld5
        L37:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.Job r9 = r6.transitionCurrentSceneJob
            if (r9 == 0) goto L49
            kotlinx.coroutines.Job$Key r2 = kotlinx.coroutines.Job.Key
            r9.cancel(r3)
        L49:
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r9
            r0.L$1 = r8
            r0.label = r4
            boolean r9 = r7 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r9 == 0) goto L79
            r2 = r7
            com.android.compose.animation.scene.ObservableTransitionState$Transition r2 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r2
            com.android.compose.animation.scene.ContentKey r4 = r2.getFromContent()
            com.android.compose.animation.scene.ContentKey r5 = r8.getFromContent()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L79
            com.android.compose.animation.scene.ContentKey r2 = r2.getToContent()
            com.android.compose.animation.scene.ContentKey r4 = r8.getToContent()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto L79
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto Ld2
        L79:
            com.android.compose.animation.scene.ContentKey r2 = r8.getFromContent()
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto Ld0
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r2 = r6.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r2 = r2.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = r2.getTo()
            com.android.systemui.keyguard.shared.model.KeyguardState r5 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
            if (r2 != r5) goto Ld0
            java.util.UUID r2 = r6.currentTransitionId
            if (r2 != 0) goto Laf
            if (r9 == 0) goto Ld0
            com.android.compose.animation.scene.ObservableTransitionState$Transition r7 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r7
            com.android.compose.animation.scene.ContentKey r9 = r7.getFromContent()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r4)
            if (r9 != 0) goto Ld0
            com.android.compose.animation.scene.ContentKey r7 = r7.getToContent()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r7 != 0) goto Ld0
        Laf:
            com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r7 = r6.transitionInteractor
            kotlinx.coroutines.flow.StateFlow r7 = r7.getStartedKeyguardTransitionStep()
            java.lang.Object r7 = r7.getValue()
            com.android.systemui.keyguard.shared.model.TransitionStep r7 = (com.android.systemui.keyguard.shared.model.TransitionStep) r7
            com.android.systemui.keyguard.shared.model.KeyguardState r7 = r7.getFrom()
            java.lang.String r9 = "snap from Transition -> Transition, reset KTF"
            java.lang.Object r7 = r6.transitionKtfToFinishedInState(r7, r9, r0)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r9) goto Lcd
            goto Ld2
        Lcd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto Ld2
        Ld0:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        Ld2:
            if (r7 != r1) goto Ld5
            return r1
        Ld5:
            kotlinx.coroutines.CoroutineScope r7 = r6.applicationScope
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2 r9 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$handleTransition$2
            r9.<init>(r8, r6, r3)
            r8 = 3
            kotlinx.coroutines.Job r7 = kotlinx.coroutines.BuildersKt.launch$default(r7, r3, r3, r9, r8)
            r6.transitionCurrentSceneJob = r7
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$handleTransition(com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor, com.android.compose.animation.scene.ObservableTransitionState, com.android.compose.animation.scene.ObservableTransitionState$Transition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (r11.startTransition(r5, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$startTransitionFromUndefinedToLockscreenTargetState(com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransitionFromUndefinedToLockscreenTargetState$1
            if (r0 == 0) goto L16
            r0 = r12
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransitionFromUndefinedToLockscreenTargetState$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransitionFromUndefinedToLockscreenTargetState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransitionFromUndefinedToLockscreenTargetState$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransitionFromUndefinedToLockscreenTargetState$1
            r0.<init>(r11, r12)
        L1b:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r11 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r11 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7d
        L34:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5b
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r12 = r11.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r12 = r12.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r12 = r12.getTo()
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
            if (r12 == r2) goto L5b
            r0.label = r5
            java.lang.String r12 = "startTransitionFromUndefined, but not UNDEFINED"
            java.lang.Object r12 = r11.transitionKtfToFinishedInState(r2, r12, r0)
            if (r12 != r1) goto L5b
            goto L7c
        L5b:
            com.android.systemui.keyguard.shared.model.TransitionInfo r5 = new com.android.systemui.keyguard.shared.model.TransitionInfo
            com.android.systemui.keyguard.shared.model.KeyguardState r7 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
            com.android.systemui.keyguard.shared.model.KeyguardState r8 = r11.getNextLockscreenTargetState()
            r9 = 0
            com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r10 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.RESET
            java.lang.String r6 = "LockscreenSceneTransitionInteractor (startTransitionFromUndefinedToLockscreenTargetState)"
            r5.<init>(r6, r7, r8, r9, r10)
            r11.setNextLockscreenTargetState(r3)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r12
            r0.label = r4
            java.lang.Object r11 = r11.startTransition(r5, r0)
            if (r11 != r1) goto L7d
        L7c:
            return r1
        L7d:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$startTransitionFromUndefinedToLockscreenTargetState(com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$startTransitionToUndefined(LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, Continuation continuation) {
        KeyguardState to = lockscreenSceneTransitionInteractor.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo();
        KeyguardState keyguardState = KeyguardState.UNDEFINED;
        if (to == keyguardState) {
            return Unit.INSTANCE;
        }
        TransitionInfo transitionInfo = new TransitionInfo("LockscreenSceneTransitionInteractor (startTransitionToUndefined)", to, keyguardState, null, TransitionModeOnCanceled.RESET);
        lockscreenSceneTransitionInteractor.setNextLockscreenTargetState(null);
        Object objStartTransition = lockscreenSceneTransitionInteractor.startTransition(transitionInfo, (ContinuationImpl) continuation);
        return objStartTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransition : Unit.INSTANCE;
    }

    public static final Object access$updateProgress(LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, float f, Continuation continuation) {
        Object objUpdateTransition;
        UUID uuid = lockscreenSceneTransitionInteractor.currentTransitionId;
        return (uuid != null && (objUpdateTransition = lockscreenSceneTransitionInteractor.internalTransitionInteractor.updateTransition(uuid, RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f), TransitionState.RUNNING, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateTransition : Unit.INSTANCE;
    }

    private final KeyguardState getNextLockscreenTargetState() {
        KeyguardState keyguardState = (KeyguardState) this.repository.getNextLockscreenTargetState().getValue();
        return keyguardState == null ? KeyguardState.LOCKSCREEN : keyguardState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishCurrentTransition(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r6 = r5.internalTransitionInteractor
            java.util.UUID r2 = r5.currentTransitionId
            r2.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r4 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            r0.label = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r6 = r6.updateTransition(r2, r3, r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r5.resetTransitionData$1()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.finishCurrentTransition(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void resetTransitionData$1() {
        Job job = this.progressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.progressJob = null;
        this.currentTransitionId = null;
    }

    public final void setNextLockscreenTargetState(KeyguardState keyguardState) {
        this.repository.getNextLockscreenTargetState().setValue(keyguardState);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.applicationScope, null, null, new LockscreenSceneTransitionInteractor$listenForSceneTransitionProgress$1(this, null), 3);
        BuildersKt.launch$default(this.applicationScope, null, null, new LockscreenSceneTransitionInteractor$listenForWakefulness$1(this, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cd, code lost:
    
        if (r13.updateTransition(r15, 1.0f, r2, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startAndFinishTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C14131
            if (r0 == 0) goto L13
            r0 = r15
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startAndFinishTransitionTo$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C14131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startAndFinishTransitionTo$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startAndFinishTransitionTo$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L40
            if (r2 != r4) goto L3a
            java.lang.Object r13 = r0.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r13 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r13
            java.lang.Object r13 = r0.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r13 = r0.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r13 = (com.android.systemui.keyguard.shared.model.KeyguardState) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto Ld0
        L3a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L40:
            java.lang.Object r13 = r0.L$3
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r13 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor) r13
            java.lang.Object r14 = r0.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r14 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r14
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r5 = (com.android.systemui.keyguard.shared.model.KeyguardState) r5
            kotlin.ResultKt.throwOnFailure(r15)
            r6 = r14
            r14 = r2
            goto La4
        L56:
            kotlin.ResultKt.throwOnFailure(r15)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r15 = r12.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r15 = r15.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r15 = r15.getTo()
            if (r15 != r13) goto L68
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L68:
            com.android.systemui.keyguard.shared.model.TransitionInfo r6 = new com.android.systemui.keyguard.shared.model.TransitionInfo
            java.lang.String r15 = "LockscreenSceneTransitionInteractor ("
            java.lang.String r2 = ")"
            java.lang.String r7 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r15, r14, r2)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r15 = r12.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r15 = r15.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r8 = r15.getTo()
            r10 = 0
            com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r11 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
            r9 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r13 = r12.internalTransitionInteractor
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r0.L$1 = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r15
            r0.L$3 = r12
            r0.label = r5
            java.lang.Object r15 = r13.startTransition(r6, r0)
            if (r15 != r1) goto La2
            goto Lcf
        La2:
            r13 = r12
            r5 = r9
        La4:
            java.util.UUID r15 = (java.util.UUID) r15
            r13.currentTransitionId = r15
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r13 = r12.internalTransitionInteractor
            java.util.UUID r15 = r12.currentTransitionId
            r15.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r2 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r0.L$1 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r14
            r0.L$3 = r3
            r0.label = r4
            r14 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r13 = r13.updateTransition(r15, r14, r2, r0)
            if (r13 != r1) goto Ld0
        Lcf:
            return r1
        Ld0:
            r12.resetTransitionData$1()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.startAndFinishTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C14141
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C14141) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$1
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r4 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor) r4
            java.lang.Object r5 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r5 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L55
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.UUID r6 = r4.currentTransitionId
            if (r6 == 0) goto L42
            r4.resetTransitionData$1()
        L42:
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r6 = r4.internalTransitionInteractor
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r2
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r6 = r6.startTransition(r5, r0)
            if (r6 != r1) goto L55
            return r1
        L55:
            java.util.UUID r6 = (java.util.UUID) r6
            r4.currentTransitionId = r6
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object transitionKtfToFinishedInState(KeyguardState keyguardState, String str, ContinuationImpl continuationImpl) {
        TransitionStep transitionStep = (TransitionStep) this.transitionInteractor.getTransitionState().getValue();
        if (transitionStep.isFinishedIn(keyguardState)) {
            resetTransitionData$1();
            return Unit.INSTANCE;
        }
        if (TransitionStep.isTransitioning$default(transitionStep, keyguardState, 1)) {
            Object objFinishCurrentTransition = finishCurrentTransition(continuationImpl);
            return objFinishCurrentTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishCurrentTransition : Unit.INSTANCE;
        }
        Object objStartAndFinishTransitionTo = startAndFinishTransitionTo(keyguardState, str, continuationImpl);
        return objStartAndFinishTransitionTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAndFinishTransitionTo : Unit.INSTANCE;
    }
}
