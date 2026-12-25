package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardTransitionKeys;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.KeyguardScenesKt;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Lazy $sceneInteractor;
    final /* synthetic */ KeyguardWakeDirectlyToGoneInteractor $wakeToGoneInteractor;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WindowManagerLockscreenVisibilityInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WindowManagerLockscreenVisibilityInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = windowManagerLockscreenVisibilityInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ObservableTransitionState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (observableTransitionState instanceof ObservableTransitionState.Idle) {
                ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
                if (Intrinsics.areEqual(idle.getCurrentScene(), Scenes.Dream)) {
                    WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor = this.this$0;
                    return FlowKt.combine(((DeviceEntryInteractor) windowManagerLockscreenVisibilityInteractor.deviceEntryInteractor.get()).isUnlocked(), ((SceneBackInteractor) windowManagerLockscreenVisibilityInteractor.sceneBackInteractor.get()).getBackStack(), new WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1("Idle", null));
                }
                if (KeyguardScenesKt.isKeyguardScene(idle.getCurrentScene())) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "Idle on keyguard scene"));
                }
                if (idle.getCurrentOverlays().contains(Overlays.Bouncer)) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "Idle w/ bouncer showing"));
                }
                if (!WindowManagerLockscreenVisibilityInteractor.shadeScenes.contains(idle.getCurrentScene())) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(false), "Idle on non-keyguard scene"));
                }
                Flow flowAccess$isDeviceNotEntered = WindowManagerLockscreenVisibilityInteractor.access$isDeviceNotEntered(this.this$0);
                WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3(1);
                windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowAccess$isDeviceNotEntered;
                VarHandle.storeStoreFence();
                return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3;
            }
            if (!(observableTransitionState instanceof ObservableTransitionState.Transition.ChangeScene)) {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition.OverlayTransition)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ObservableTransitionState.Transition.OverlayTransition overlayTransition = (ObservableTransitionState.Transition.OverlayTransition) observableTransitionState;
                if (Intrinsics.areEqual(overlayTransition.getCurrentScene(), Scenes.Dream)) {
                    WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor2 = this.this$0;
                    return FlowKt.combine(((DeviceEntryInteractor) windowManagerLockscreenVisibilityInteractor2.deviceEntryInteractor.get()).isUnlocked(), ((SceneBackInteractor) windowManagerLockscreenVisibilityInteractor2.sceneBackInteractor.get()).getBackStack(), new WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1("Overlay", null));
                }
                if (KeyguardScenesKt.isKeyguardScene(overlayTransition.getCurrentScene())) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "keyguard underneath overlays"));
                }
                ContentKey fromContent = overlayTransition.getFromContent();
                OverlayKey overlayKey = Overlays.Bouncer;
                if (Intrinsics.areEqual(fromContent, overlayKey)) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "animating away bouncer"));
                }
                if (Intrinsics.areEqual(overlayTransition.getToContent(), overlayKey)) {
                    return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "animating in bouncer"));
                }
                Flow currentOverlays = overlayTransition.getCurrentOverlays();
                WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$32 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3(3);
                windowManagerLockscreenVisibilityInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = currentOverlays;
                VarHandle.storeStoreFence();
                return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$32;
            }
            ObservableTransitionState.Transition.ChangeScene changeScene = (ObservableTransitionState.Transition.ChangeScene) observableTransitionState;
            if (Intrinsics.areEqual(changeScene.getFromScene(), Scenes.Dream) && Intrinsics.areEqual(changeScene.getToScene(), Scenes.Gone)) {
                return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(false), "ChangeScene from dream to gone"));
            }
            if (KeyguardScenesKt.isKeyguardScene(changeScene.getFromScene())) {
                return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "ChangeScene *from* keyguard scene"));
            }
            if (changeScene.getCurrentOverlays().contains(Overlays.Bouncer)) {
                return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(true), "ChangeScene while bouncer showing"));
            }
            SceneKey fromScene = changeScene.getFromScene();
            SceneKey sceneKey = Scenes.Gone;
            if (Intrinsics.areEqual(fromScene, sceneKey) && Intrinsics.areEqual(changeScene.getToScene(), Scenes.Lockscreen)) {
                return this.this$0.goneToLockscreenLsVisibility;
            }
            if (Intrinsics.areEqual(changeScene.getFromScene(), Scenes.Shade) && Intrinsics.areEqual(changeScene.getToScene(), sceneKey)) {
                return FlowKt.flowOf(TuplesKt.to(Boxing.boxBoolean(Intrinsics.areEqual(changeScene.getKey(), KeyguardTransitionKeys.INSTANCE.getWithAnimationOverLockscreen())), "shade to gone with animation"));
            }
            Flow flowAccess$isDeviceNotEntered2 = WindowManagerLockscreenVisibilityInteractor.access$isDeviceNotEntered(this.this$0);
            WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$33 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3(2);
            windowManagerLockscreenVisibilityInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = flowAccess$isDeviceNotEntered2;
            VarHandle.storeStoreFence();
            return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$33;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair((Pair) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(Lazy lazy, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, Continuation continuation) {
        super(2, continuation);
        this.$sceneInteractor = lazy;
        this.$wakeToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.this$0 = windowManagerLockscreenVisibilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(this.$sceneInteractor, this.$wakeToGoneInteractor, this.this$0, continuation);
        windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1.Z$0 = ((Boolean) obj).booleanValue();
        return windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            Flow flowCombine = FlowKt.combine(LatestConflatedKt.flatMapLatestConflated(((SceneInteractor) this.$sceneInteractor.get()).getTransitionStateFlow(), new AnonymousClass1(this.this$0, null)), this.$wakeToGoneInteractor.getCanWakeDirectlyToGone(), AnonymousClass4.INSTANCE);
            WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3(4);
            windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowCombine;
            VarHandle.storeStoreFence();
            return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3;
        }
        StateFlow stateFlowIsUnlocked = ((DeviceEntryInteractor) this.this$0.deviceEntryInteractor.get()).isUnlocked();
        WindowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1(1);
        windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsUnlocked;
        VarHandle.storeStoreFence();
        return windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1;
    }
}
