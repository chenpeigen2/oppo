package com.android.systemui.shade.domain.interactor;

import android.graphics.Rect;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import com.android.systemui.statusbar.PulseExpansionHandlerExt;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeInteractorImpl implements ShadeInteractor, BaseShadeInteractor {
    private final BaseShadeInteractor baseShadeInteractor;
    private final StateFlow isAnyFullyCollapsed;
    private final StateFlow isAnyFullyExpanded;
    private final Flow isExpandToQsEnabled;
    private final Flow isOplusQsEnabled;
    private final StateFlow isQsEnabled;
    private final StateFlow isShadeAnyExpanded;
    private final StateFlow isShadeEnabled;
    private final Flow isShadeFullyCollapsed;
    private final Flow isShadeFullyExpanded;
    private final Flow isShadeTouchable;
    private final StateFlow isUserInteracting;
    private final Lazy oplusQuickSettingsEx$delegate = LazyKt__LazyJVMKt.lazy(new ShadeInteractorImpl$$ExternalSyntheticLambda0());
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorImpl$isShadeTouchable$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        final /* synthetic */ DozeParameters $dozeParams;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DozeParameters dozeParameters, Continuation continuation) {
            super(4, continuation);
            this.$dozeParams = dozeParameters;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$dozeParams, (Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            anonymousClass2.Z$2 = zBooleanValue3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z2) {
                z3 = this.$dozeParams.mControlScreenOffAnimation;
            } else if (!z) {
                z3 = true;
            }
            return Boxing.boxBoolean(z3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorImpl$isUserInteracting$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || z2 || z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ShadeInteractorImpl(CoroutineScope coroutineScope, DeviceProvisioningInteractor deviceProvisioningInteractor, DozeParameters dozeParameters, KeyguardRepository keyguardRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, UserSetupRepository userSetupRepository, UserSwitcherInteractor userSwitcherInteractor, BaseShadeInteractor baseShadeInteractor, PulseExpansionHandlerExt pulseExpansionHandlerExt, SuperPowerSaveRepository superPowerSaveRepository, WellBeingAssistantRepository wellBeingAssistantRepository, SceneInteractor sceneInteractor, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        this.scope = coroutineScope;
        this.baseShadeInteractor = baseShadeInteractor;
        StateFlow disableFlags = shadeStatusBarComponentsInteractor.getDisableFlags();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$1 = new ShadeInteractorImpl$special$$inlined$map$1(0);
        shadeInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = disableFlags;
        VarHandle.storeStoreFence();
        Flow flowFlowName = FlowExtKt.flowName(shadeInteractorImpl$special$$inlined$map$1, "isShadeEnabled");
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isShadeEnabled = FlowKt.stateIn(flowFlowName, coroutineScope, eagerly, bool);
        StateFlow disableFlags2 = shadeStatusBarComponentsInteractor.getDisableFlags();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$12 = new ShadeInteractorImpl$special$$inlined$map$1(1);
        shadeInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = disableFlags2;
        VarHandle.storeStoreFence();
        this.isQsEnabled = FlowKt.stateIn(FlowExtKt.flowName(shadeInteractorImpl$special$$inlined$map$12, "isQsEnabled"), coroutineScope, companion.getEagerly(), bool);
        StateFlow anyExpansion = getAnyExpansion();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$13 = new ShadeInteractorImpl$special$$inlined$map$1(2);
        shadeInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        this.isAnyFullyExpanded = FlowKt.stateIn(FlowExtKt.flowName(FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$13), "isAnyFullyExpanded"), coroutineScope, companion.getEagerly(), bool);
        StateFlow shadeExpansion = baseShadeInteractor.getShadeExpansion();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$14 = new ShadeInteractorImpl$special$$inlined$map$1(3);
        shadeInteractorImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        this.isShadeFullyExpanded = FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$14);
        StateFlow anyExpansion2 = getAnyExpansion();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$15 = new ShadeInteractorImpl$special$$inlined$map$1(4);
        shadeInteractorImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = anyExpansion2;
        VarHandle.storeStoreFence();
        this.isAnyFullyCollapsed = FlowKt.stateIn(FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$15), coroutineScope, companion.getEagerly(), Boolean.TRUE);
        StateFlow shadeExpansion2 = baseShadeInteractor.getShadeExpansion();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$16 = new ShadeInteractorImpl$special$$inlined$map$1(5);
        shadeInteractorImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = shadeExpansion2;
        VarHandle.storeStoreFence();
        this.isShadeAnyExpanded = FlowKt.stateIn(FlowExtKt.flowName(shadeInteractorImpl$special$$inlined$map$16, "isShadeAnyExpanded"), coroutineScope, companion.getEagerly(), bool);
        StateFlow shadeExpansion3 = baseShadeInteractor.getShadeExpansion();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$17 = new ShadeInteractorImpl$special$$inlined$map$1(6);
        shadeInteractorImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = shadeExpansion3;
        VarHandle.storeStoreFence();
        this.isShadeFullyCollapsed = FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$17);
        this.isUserInteracting = FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(isUserInteractingWithShade(), isUserInteractingWithQs(), sceneInteractor.isRemoteUserInteractionOngoing(), new AnonymousClass1(4, null)), "isUserInteracting"), coroutineScope, companion.getEagerly(), bool);
        Flow flowIsAsleep = powerInteractor.isAsleep();
        Edge.StateToState stateToStateCreate$default = Edge.Companion.create$default(Edge.Companion, null, KeyguardState.AOD, 1);
        KeyguardTransitionInteractor.Companion companion2 = KeyguardTransitionInteractor.Companion;
        Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(stateToStateCreate$default, null);
        StateFlow dozeTransitionModel = keyguardRepository.getDozeTransitionModel();
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$18 = new ShadeInteractorImpl$special$$inlined$map$1(7);
        shadeInteractorImpl$special$$inlined$map$18.$this_unsafeTransform$inlined = dozeTransitionModel;
        VarHandle.storeStoreFence();
        this.isShadeTouchable = FlowKt.combine(flowIsAsleep, flowIsInTransition, shadeInteractorImpl$special$$inlined$map$18, new AnonymousClass2(dozeParameters, null));
        Flow flowCombine = FlowKt.combine(keyguardRepository.getStatusBarState(), superPowerSaveRepository.getSuperPowerSaveModeDeprecated(), wellBeingAssistantRepository.getWellBeingAssistantMode(), getOplusQuickSettingsEx().getSeparateNtfAndQSFlow(), keyguardRepository.isKeyguardShowing(), new ShadeInteractorImpl$isOplusQsEnabled$1(keyguardRepository, pulseExpansionHandlerExt, null));
        this.isOplusQsEnabled = flowCombine;
        Flow[] flowArr = {shadeStatusBarComponentsInteractor.getDisableFlags(), isShadeEnabled(), keyguardRepository.isDozing(), userSetupRepository.isUserSetUp(), deviceProvisioningInteractor.isDeviceProvisioned(), flowCombine};
        ShadeInteractorImpl$special$$inlined$combine$1 shadeInteractorImpl$special$$inlined$combine$1 = new ShadeInteractorImpl$special$$inlined$combine$1();
        shadeInteractorImpl$special$$inlined$combine$1.$flows$inlined = flowArr;
        shadeInteractorImpl$special$$inlined$combine$1.$userSwitcherInteractor$inlined = userSwitcherInteractor;
        VarHandle.storeStoreFence();
        this.isExpandToQsEnabled = shadeInteractorImpl$special$$inlined$combine$1;
    }

    private final OplusQuickSettingsEx getOplusQuickSettingsEx() {
        return (OplusQuickSettingsEx) this.oplusQuickSettingsEx$delegate.getValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void addShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        this.baseShadeInteractor.addShadeOverlayBoundsListener(shadeOverlayBoundsListener);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseEitherShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.collapseEitherShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseNotificationsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.collapseNotificationsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z) {
        this.baseShadeInteractor.collapseQuickSettingsShade(str, transitionKey, z);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandNotificationsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.expandNotificationsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandQuickSettingsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.expandQuickSettingsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getAnyExpansion() {
        return this.baseShadeInteractor.getAnyExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getQsExpansion() {
        return this.baseShadeInteractor.getQsExpansion();
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getSeparateQsExpansion() {
        return this.baseShadeInteractor.getSeparateQsExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getShadeExpansion() {
        return this.baseShadeInteractor.getShadeExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isAnyExpanded() {
        return this.baseShadeInteractor.isAnyExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isAnyExpansionGreaterThanZero() {
        return this.baseShadeInteractor.isAnyExpansionGreaterThanZero();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isAnyFullyCollapsed() {
        return this.isAnyFullyCollapsed;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isAnyFullyExpanded() {
        return this.isAnyFullyExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public Flow isExpandToQsEnabled() {
        return this.isExpandToQsEnabled;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isNotificationsExpanded() {
        return this.baseShadeInteractor.isNotificationsExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isQsBypassingShade() {
        return this.baseShadeInteractor.isQsBypassingShade();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isQsEnabled() {
        return this.isQsEnabled;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isQsExpanded() {
        return this.baseShadeInteractor.isQsExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isQsFullscreen() {
        return this.baseShadeInteractor.isQsFullscreen();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow isSeparateQsExpanded() {
        return this.baseShadeInteractor.isSeparateQsExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isShadeAnyExpanded() {
        return this.isShadeAnyExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isShadeEnabled() {
        return this.isShadeEnabled;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public Flow isShadeFullyCollapsed() {
        return this.isShadeFullyCollapsed;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public Flow isShadeFullyExpanded() {
        return this.isShadeFullyExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public Flow isShadeTouchable() {
        return this.isShadeTouchable;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor
    public StateFlow isUserInteracting() {
        return this.isUserInteracting;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isUserInteractingWithQs() {
        return this.baseShadeInteractor.isUserInteractingWithQs();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public Flow isUserInteractingWithShade() {
        return this.baseShadeInteractor.isUserInteractingWithShade();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void removeShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        this.baseShadeInteractor.removeShadeOverlayBoundsListener(shadeOverlayBoundsListener);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void setShadeOverlayBounds(Rect rect) {
        this.baseShadeInteractor.setShadeOverlayBounds(rect);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleNotificationsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.toggleNotificationsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeInteractor, com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleQuickSettingsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.toggleQuickSettingsShade(str, transitionKey);
    }
}
