package com.android.systemui.shade.domain.interactor;

import android.graphics.Rect;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import com.android.systemui.shade.data.repository.ShadeConfigRepository;
import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeInteractorLegacyImpl implements BaseShadeInteractor {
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
    private final StateFlow qsExpansion;
    private final ShadeRepository repository;
    private final CoroutineScope scope;
    private final StateFlow separateQsExpansion;
    private final StateFlow shadeExpansion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorLegacyImpl$isAnyExpanded$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorLegacyImpl$isUserInteractingWithShade$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C15961 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C15961 c15961 = new C15961(4, (Continuation) obj4);
            c15961.Z$0 = zBooleanValue;
            c15961.Z$1 = zBooleanValue2;
            c15961.Z$2 = zBooleanValue3;
            return c15961.invokeSuspend(Unit.INSTANCE);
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

    public ShadeInteractorLegacyImpl(CoroutineScope coroutineScope, KeyguardRepository keyguardRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeRepository shadeRepository, ShadeConfigRepository shadeConfigRepository) {
        this.scope = coroutineScope;
        this.repository = shadeRepository;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(shadeRepository.getLockscreenShadeExpansion(), keyguardRepository.getStatusBarState(), shadeRepository.getLegacyShadeExpansion(), shadeRepository.getQsExpansion(), shadeConfigRepository.getLegacyUseSplitShade(), new ShadeInteractorLegacyImpl$shadeExpansion$1(null)));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.shadeExpansion = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, companion.getEagerly(), Float.valueOf(0.0f));
        Boolean bool = Boolean.FALSE;
        this.isNotificationsExpanded = StateFlowKt.MutableStateFlow(bool);
        this.qsExpansion = shadeRepository.getQsExpansion();
        this.isQsExpanded = shadeRepository.getLegacyIsQsExpanded();
        this.isSeparateQsExpanded = shadeRepository.getLegacyExpandedOrAwaitingInputTransferForQS();
        this.separateQsExpansion = shadeRepository.getSeparateQsExpansion();
        this.isQsBypassingShade = shadeRepository.getLegacyExpandImmediate();
        this.isQsFullscreen = shadeRepository.getLegacyQsFullscreen();
        this.anyExpansion = ShadeInteractorKt.createAnyExpansionFlow(coroutineScope, getShadeExpansion(), getQsExpansion());
        this.isAnyExpanded = FlowKt.stateIn(FlowKt.combine(shadeRepository.getLegacyExpandedOrAwaitingInputTransferForQS(), shadeRepository.getLegacyExpandedOrAwaitingInputTransfer(), new AnonymousClass1(3, null)), coroutineScope, companion.getEagerly(), bool);
        StateFlow anyExpansion = getAnyExpansion();
        ShadeInteractorLegacyImpl$special$$inlined$map$1 shadeInteractorLegacyImpl$special$$inlined$map$1 = new ShadeInteractorLegacyImpl$special$$inlined$map$1();
        shadeInteractorLegacyImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        this.isAnyExpansionGreaterThanZero = FlowKt.stateIn(shadeInteractorLegacyImpl$special$$inlined$map$1, coroutineScope, companion.getEagerly(), bool);
        this.isUserInteractingWithShade = FlowKt.combine(FlowKt.flow(new ShadeInteractorLegacyImpl$userInteractingFlow$1(shadeRepository.getLegacyShadeTracking(), shadeRepository.getLegacyShadeExpansion(), null)), shadeRepository.getLegacyLockscreenShadeTracking(), shadeRepository.getQsShadeTracking(), new C15961(4, null));
        this.isUserInteractingWithQs = FlowKt.flow(new ShadeInteractorLegacyImpl$userInteractingFlow$1(shadeRepository.getLegacyQsTracking(), shadeRepository.getQsExpansion(), null));
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void addShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseEitherShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("collapseEitherShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseNotificationsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("collapseNotificationShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z) {
        throw new UnsupportedOperationException("collapseQuickSettingsShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandNotificationsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("expandNotificationShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void expandQuickSettingsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("expandQuickSettingsShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getAnyExpansion() {
        return this.anyExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public StateFlow getQsExpansion() {
        return this.qsExpansion;
    }

    public final CoroutineScope getScope() {
        return this.scope;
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
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void setShadeOverlayBounds(Rect rect) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleNotificationsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("toggleNotificationShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public void toggleQuickSettingsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("toggleQuickSettingsShade() is not supported in legacy shade");
    }
}
