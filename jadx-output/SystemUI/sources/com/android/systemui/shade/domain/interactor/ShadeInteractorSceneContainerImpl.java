package com.android.systemui.shade.domain.interactor;

import android.graphics.Rect;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.keyguard.shared.model.KeyguardTransitionKeys;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeInteractorSceneContainerImpl implements BaseShadeInteractor {
    private final StateFlow anyExpansion;
    private final StateFlow isAnyExpanded;
    private final StateFlow isAnyExpansionGreaterThanZero;
    private final StateFlow isNotificationsExpanded;
    private final Flow isQsBypassingShade;
    private final StateFlow isQsExpanded;
    private final Flow isQsFullscreen;
    private final StateFlow isSeparateQsExpanded;
    private final Flow isUserInteractingWithQs;
    private final Flow isUserInteractingWithShade;
    private final Set<OverlayKey> notificationsMutuallyExclusiveOverlays;
    private final StateFlow qsExpansion;
    private final Set<OverlayKey> qsMutuallyExclusiveOverlays;
    private final SceneInteractor sceneInteractor;
    private final CoroutineScope scope;
    private final StateFlow separateQsExpansion;
    private final StateFlow shadeExpansion;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ShadeRepository shadeRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorSceneContainerImpl$sceneBasedExpansion$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SceneInteractor $sceneInteractor;
        /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1, reason: invalid class name and collision with other inner class name */
        final class C04381 extends SuspendLambda implements Function2 {
            final /* synthetic */ SceneKey $resolvedSceneKey;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04381(SceneKey sceneKey, Continuation continuation) {
                super(2, continuation);
                this.$resolvedSceneKey = sceneKey;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04381 c04381 = new C04381(this.$resolvedSceneKey, continuation);
                c04381.L$0 = obj;
                return c04381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04381) create((ObservableTransitionState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    return FlowKt.flowOf(Boxing.boxFloat(Intrinsics.areEqual(((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene(), this.$resolvedSceneKey) ? 1.0f : 0.0f));
                }
                if (observableTransitionState instanceof ObservableTransitionState.Transition.OverlayTransition) {
                    return FlowKt.flowOf(Boxing.boxFloat(Intrinsics.areEqual(((ObservableTransitionState.Transition.OverlayTransition) observableTransitionState).getCurrentScene(), this.$resolvedSceneKey) ? 1.0f : 0.0f));
                }
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition.ChangeScene)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                SceneKey sceneKey = this.$resolvedSceneKey;
                ObservableTransitionState.Transition.ChangeScene changeScene = (ObservableTransitionState.Transition.ChangeScene) observableTransitionState;
                if (Intrinsics.areEqual(sceneKey, changeScene.getToContent())) {
                    return changeScene.getProgress();
                }
                if (!Intrinsics.areEqual(sceneKey, changeScene.getFromContent())) {
                    return FlowKt.flowOf(Boxing.boxFloat(0.0f));
                }
                if (Intrinsics.areEqual(changeScene.getKey(), TransitionKeys.INSTANCE.getToAlwaysOnDisplay()) || Intrinsics.areEqual(changeScene.getKey(), KeyguardTransitionKeys.INSTANCE.getWithAnimationOverLockscreen())) {
                    return FlowKt.flowOf(Boxing.boxFloat(1.0f));
                }
                Flow progress = changeScene.getProgress();
                ShadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1$invokeSuspend$$inlined$map$1 shadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1$invokeSuspend$$inlined$map$1 = new ShadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1$invokeSuspend$$inlined$map$1();
                shadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = progress;
                VarHandle.storeStoreFence();
                return shadeInteractorSceneContainerImpl$sceneBasedExpansion$1$1$invokeSuspend$$inlined$map$1;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SceneInteractor sceneInteractor, Continuation continuation) {
            super(2, continuation);
            this.$sceneInteractor = sceneInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sceneInteractor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SceneKey) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SceneKey sceneKey = (SceneKey) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(this.$sceneInteractor.getTransitionStateFlow(), new C04381(sceneKey, null)));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorSceneContainerImpl$sceneBasedInteracting$1, reason: invalid class name and case insensitive filesystem */
    final class C15971 extends SuspendLambda implements Function2 {
        final /* synthetic */ SceneInteractor $sceneInteractor;
        final /* synthetic */ SceneKey $sceneKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15971(SceneInteractor sceneInteractor, SceneKey sceneKey, Continuation continuation) {
            super(2, continuation);
            this.$sceneInteractor = sceneInteractor;
            this.$sceneKey = sceneKey;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15971 c15971 = new C15971(this.$sceneInteractor, this.$sceneKey, continuation);
            c15971.L$0 = obj;
            return c15971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15971) create((ObservableTransitionState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                return FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Flow flowResolveSceneFamily = this.$sceneInteractor.resolveSceneFamily(this.$sceneKey);
            ShadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1 shadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1 = new ShadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1();
            shadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowResolveSceneFamily;
            shadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1.$state$inlined = observableTransitionState;
            VarHandle.storeStoreFence();
            return shadeInteractorSceneContainerImpl$sceneBasedInteracting$1$invokeSuspend$$inlined$map$1;
        }
    }

    public ShadeInteractorSceneContainerImpl(CoroutineScope coroutineScope, ShadeRepository shadeRepository, SceneInteractor sceneInteractor, ShadeModeInteractor shadeModeInteractor) {
        this.scope = coroutineScope;
        this.shadeRepository = shadeRepository;
        this.sceneInteractor = sceneInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        throw new IllegalStateException("New code path not supported when SceneContainerFlag is disabled.".toString());
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void addShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        this.shadeRepository.addShadeBoundsListener(shadeOverlayBoundsListener);
    }

    public final void changeSingleShadeScene(SceneKey sceneKey, String str, TransitionKey transitionKey) {
        TransitionKeys transitionKeys = TransitionKeys.INSTANCE;
        boolean zAreEqual = Intrinsics.areEqual(transitionKey, transitionKeys.getInstant());
        SceneInteractor sceneInteractor = this.sceneInteractor;
        if (zAreEqual) {
            sceneInteractor.snapToScene(sceneKey, str, SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
            return;
        }
        if (transitionKey == null) {
            transitionKey = transitionKeys.getToSplitShade();
            if (!this.shadeModeInteractor.isSplitShade()) {
                transitionKey = null;
            }
        }
        SceneInteractor.changeScene$default(sceneInteractor, sceneKey, str, transitionKey, null, false, null, 56);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseEitherShade(String str, TransitionKey transitionKey) {
        if (((Number) getShadeExpansion().getValue()).floatValue() > 0.0f) {
            collapseNotificationsShade(str, transitionKey);
        }
        if (((Boolean) isQsExpanded().getValue()).booleanValue()) {
            collapseQuickSettingsShade(str, transitionKey, true);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseNotificationsShade(String str, TransitionKey transitionKey) {
        if (this.shadeModeInteractor.isDualShade()) {
            boolean zAreEqual = Intrinsics.areEqual(transitionKey, TransitionKeys.INSTANCE.getInstant());
            SceneInteractor sceneInteractor = this.sceneInteractor;
            if (zAreEqual) {
                sceneInteractor.instantlyHideOverlay(Overlays.NotificationsShade, str);
                return;
            } else {
                sceneInteractor.hideOverlay(Overlays.NotificationsShade, str, transitionKey);
                return;
            }
        }
        if (Intrinsics.areEqual(this.sceneInteractor.getCurrentScene().getValue(), Scenes.Shade)) {
            TransitionKeys transitionKeys = TransitionKeys.INSTANCE;
            boolean zAreEqual2 = Intrinsics.areEqual(transitionKey, transitionKeys.getInstant());
            SceneInteractor sceneInteractor2 = this.sceneInteractor;
            if (zAreEqual2) {
                sceneInteractor2.snapToScene(SceneFamilies.Home, str + " (collapseNotificationsShade)", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
                return;
            }
            SceneKey sceneKey = SceneFamilies.Home;
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, " (collapseNotificationsShade)");
            if (transitionKey == null) {
                transitionKey = transitionKeys.getToSplitShade();
                if (!this.shadeModeInteractor.isSplitShade()) {
                    transitionKey = null;
                }
            }
            SceneInteractor.changeScene$default(sceneInteractor2, sceneKey, strM, transitionKey, null, false, null, 56);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z) {
        if (this.shadeModeInteractor.isDualShade()) {
            boolean zAreEqual = Intrinsics.areEqual(transitionKey, TransitionKeys.INSTANCE.getInstant());
            SceneInteractor sceneInteractor = this.sceneInteractor;
            if (zAreEqual) {
                sceneInteractor.instantlyHideOverlay(Overlays.QuickSettingsShade, str);
                return;
            } else {
                sceneInteractor.hideOverlay(Overlays.QuickSettingsShade, str, transitionKey);
                return;
            }
        }
        SceneKey sceneKey = (SceneKey) this.sceneInteractor.getCurrentScene().getValue();
        if (Intrinsics.areEqual(sceneKey, Scenes.QuickSettings) || Intrinsics.areEqual(sceneKey, Scenes.Shade)) {
            boolean zIsSplitShade = this.shadeModeInteractor.isSplitShade();
            SceneKey sceneKey2 = (z || zIsSplitShade) ? SceneFamilies.Home : Scenes.Shade;
            TransitionKeys transitionKeys = TransitionKeys.INSTANCE;
            boolean zAreEqual2 = Intrinsics.areEqual(transitionKey, transitionKeys.getInstant());
            SceneInteractor sceneInteractor2 = this.sceneInteractor;
            if (zAreEqual2) {
                sceneInteractor2.snapToScene(sceneKey2, str + " (collapseQuickSettingsShade)", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
                return;
            }
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, " (collapseQuickSettingsShade)");
            if (transitionKey == null) {
                transitionKey = transitionKeys.getToSplitShade();
                if (!zIsSplitShade) {
                    transitionKey = null;
                }
            }
            SceneInteractor.changeScene$default(sceneInteractor2, sceneKey2, strM, transitionKey, null, false, null, 56);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandNotificationsShade(String str, TransitionKey transitionKey) {
        if (!this.shadeModeInteractor.isDualShade()) {
            changeSingleShadeScene(Scenes.Shade, str, transitionKey);
            return;
        }
        Iterator<T> it = this.notificationsMutuallyExclusiveOverlays.iterator();
        while (it.hasNext()) {
            this.sceneInteractor.hideOverlay((OverlayKey) it.next(), str, transitionKey);
        }
        this.sceneInteractor.showOverlay(Overlays.NotificationsShade, str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandQuickSettingsShade(String str, TransitionKey transitionKey) {
        if (!this.shadeModeInteractor.isDualShade()) {
            changeSingleShadeScene(this.shadeModeInteractor.isSplitShade() ? Scenes.Shade : Scenes.QuickSettings, str, transitionKey);
            return;
        }
        Iterator<T> it = this.qsMutuallyExclusiveOverlays.iterator();
        while (it.hasNext()) {
            this.sceneInteractor.hideOverlay((OverlayKey) it.next(), str, transitionKey);
        }
        this.sceneInteractor.showOverlay(Overlays.QuickSettingsShade, str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getAnyExpansion() {
        return this.anyExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getQsExpansion() {
        return this.qsExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getSeparateQsExpansion() {
        return this.separateQsExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getShadeExpansion() {
        return this.shadeExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isAnyExpanded() {
        return this.isAnyExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isAnyExpansionGreaterThanZero() {
        return this.isAnyExpansionGreaterThanZero;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isNotificationsExpanded() {
        return this.isNotificationsExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isQsBypassingShade() {
        return this.isQsBypassingShade;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isQsExpanded() {
        return this.isQsExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isQsFullscreen() {
        return this.isQsFullscreen;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isSeparateQsExpanded() {
        return this.isSeparateQsExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isUserInteractingWithQs() {
        return this.isUserInteractingWithQs;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isUserInteractingWithShade() {
        return this.isUserInteractingWithShade;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void removeShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        this.shadeRepository.removeShadeBoundsListener(shadeOverlayBoundsListener);
    }

    public final Flow sceneBasedExpansion(SceneInteractor sceneInteractor, SceneKey sceneKey) {
        return FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(sceneInteractor.resolveSceneFamily(sceneKey), new AnonymousClass1(sceneInteractor, null)));
    }

    public final Flow sceneBasedInteracting(SceneInteractor sceneInteractor, SceneKey sceneKey) {
        return FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(sceneInteractor.getTransitionStateFlow(), new C15971(sceneInteractor, sceneKey, null)));
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void setShadeOverlayBounds(Rect rect) {
        this.shadeRepository.setShadeOverlayBounds(rect);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleNotificationsShade(String str, TransitionKey transitionKey) {
        if (!this.shadeModeInteractor.isDualShade()) {
            Path$$ExternalSyntheticBUOutline0.m$1("toggleNotificationsShade should only be called when dualShade is enabled.");
        } else if (((Boolean) isNotificationsExpanded().getValue()).booleanValue()) {
            collapseNotificationsShade(str, transitionKey);
        } else {
            expandNotificationsShade(str, transitionKey);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleQuickSettingsShade(String str, TransitionKey transitionKey) {
        if (!this.shadeModeInteractor.isDualShade()) {
            Path$$ExternalSyntheticBUOutline0.m$1("toggleQuickSettingsShade should only be called when dualShade is enabled.");
        } else if (((Boolean) isQsExpanded().getValue()).booleanValue()) {
            collapseQuickSettingsShade(str, transitionKey, true);
        } else {
            expandQuickSettingsShade(str, transitionKey);
        }
    }
}
