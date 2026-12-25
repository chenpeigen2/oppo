package com.android.systemui.bouncer.domain.interactor;

import android.app.compat.CompatChanges;
import android.content.res.Configuration;
import com.android.app.tracing.FlowTracing;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.data.repository.BouncerRepository;
import com.android.systemui.bouncer.shared.model.BouncerInputSide;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.ActiveUnlockInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerInteractor {
    public static final Companion Companion = new Companion();
    private final MutableSharedFlow _onImeHiddenByUser;
    private final MutableSharedFlow _onIncorrectBouncerInput;
    private final ActiveUnlockInteractor activeUnlockInteractor;
    private final CoroutineScope applicationScope;
    private final AuthenticationInteractor authenticationInteractor;
    private final Flow bouncerExpansion;
    private final ConfigurationInteractor configurationInteractor;
    private final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private final Flow dismissDestination;
    private final FalsingInteractor falsingInteractor;
    private final StateFlow hintedPinLength;
    private final StateFlow isAutoConfirmEnabled;
    private final Flow isOneHandedModeSupported;
    private final Flow isPasswordObfuscationRequired;
    private final StateFlow isPatternVisible;
    private final StateFlow isPinEnhancedPrivacyEnabled;
    private final Flow isUserSwitcherVisible;
    private final MutableStateFlow lastRecordedLockscreenTouchPosition;
    private final SharedFlow onImeHiddenByUser;
    private final SharedFlow onIncorrectBouncerInput;
    private final Flow onLockoutStarted;
    private final PowerInteractor powerInteractor;
    private final Flow preferredBouncerInputSide;
    private final BouncerRepository repository;
    private final StateFlow scale;
    private final SessionTracker sessionTracker;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$authenticate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BouncerInteractor.this.authenticate(null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$isOneHandedModeSupported$1, reason: invalid class name and case insensitive filesystem */
    final class C12451 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public C12451(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12451 c12451 = BouncerInteractor.this.new C12451((Continuation) obj4);
            c12451.Z$0 = zBooleanValue;
            c12451.L$0 = (AuthenticationMethodModel) obj2;
            return c12451.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            AuthenticationMethodModel authenticationMethodModel = (AuthenticationMethodModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || (BouncerInteractor.this.repository.isOneHandedBouncerSupportedInConfig() && !(authenticationMethodModel instanceof AuthenticationMethodModel.Password)));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$isPasswordObfuscationRequired$1, reason: invalid class name and case insensitive filesystem */
    final class C12461 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            C12461 c12461 = new C12461(4, (Continuation) obj4);
            c12461.L$0 = (Configuration) obj;
            c12461.Z$0 = zBooleanValue;
            c12461.Z$1 = zBooleanValue2;
            return c12461.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Configuration configuration = (Configuration) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z3 = false;
            if (CompatChanges.isChangeEnabled(417951523L)) {
                if (configuration.keyboard != 1) {
                    z = z2;
                }
                if (!z) {
                    z3 = true;
                }
            }
            return Boxing.boxBoolean(z3);
        }
    }

    public BouncerInteractor(CoroutineScope coroutineScope, BouncerRepository bouncerRepository, AuthenticationInteractor authenticationInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, FalsingInteractor falsingInteractor, PowerInteractor powerInteractor, UiEventLogger uiEventLogger, SessionTracker sessionTracker, SceneInteractor sceneInteractor, SceneBackInteractor sceneBackInteractor, ActiveUnlockInteractor activeUnlockInteractor, ConfigurationInteractor configurationInteractor) {
        this.applicationScope = coroutineScope;
        this.repository = bouncerRepository;
        this.authenticationInteractor = authenticationInteractor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.falsingInteractor = falsingInteractor;
        this.powerInteractor = powerInteractor;
        this.uiEventLogger = uiEventLogger;
        this.sessionTracker = sessionTracker;
        this.activeUnlockInteractor = activeUnlockInteractor;
        this.configurationInteractor = configurationInteractor;
        int i = 0;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._onIncorrectBouncerInput = mutableSharedFlowMutableSharedFlow$default;
        this.onIncorrectBouncerInput = mutableSharedFlowMutableSharedFlow$default;
        this.isAutoConfirmEnabled = authenticationInteractor.isAutoConfirmEnabled();
        this.hintedPinLength = authenticationInteractor.getHintedPinLength();
        this.isPatternVisible = authenticationInteractor.isPatternVisible();
        this.isPinEnhancedPrivacyEnabled = authenticationInteractor.isPinEnhancedPrivacyEnabled();
        StateFlow authenticationMethod = authenticationInteractor.getAuthenticationMethod();
        BouncerInteractor$special$$inlined$map$1 bouncerInteractor$special$$inlined$map$1 = new BouncerInteractor$special$$inlined$map$1(i);
        bouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationMethod;
        bouncerInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isUserSwitcherVisible = bouncerInteractor$special$$inlined$map$1;
        this.isOneHandedModeSupported = FlowKt.combine(bouncerInteractor$special$$inlined$map$1, authenticationInteractor.getAuthenticationMethod(), configurationInteractor.getOnAnyConfigurationChange(), new C12451(null));
        this.isPasswordObfuscationRequired = FlowKt.combine(configurationInteractor.getConfigurationValues(), authenticationInteractor.isShowPasswordsTouchEnabled(), authenticationInteractor.isShowPasswordsPhysicalEnabled(), new C12461(4, null));
        bouncerRepository.isShowAccessibilityButtonOnBouncerEnabledInConfig();
        this.preferredBouncerInputSide = FlowKt.combine(configurationInteractor.getOnAnyConfigurationChange(), bouncerRepository.getPreferredBouncerInputSide(), new BouncerInteractor$preferredBouncerInputSide$1(this, null));
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._onImeHiddenByUser = mutableSharedFlowMutableSharedFlow$default2;
        this.onImeHiddenByUser = mutableSharedFlowMutableSharedFlow$default2;
        Flow onAuthenticationResult = authenticationInteractor.getOnAuthenticationResult();
        int i2 = 1;
        BouncerInteractor$special$$inlined$map$1 bouncerInteractor$special$$inlined$map$12 = new BouncerInteractor$special$$inlined$map$1(i2);
        bouncerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = onAuthenticationResult;
        bouncerInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        BouncerInteractor$special$$inlined$map$2 bouncerInteractor$special$$inlined$map$2 = new BouncerInteractor$special$$inlined$map$2(i);
        bouncerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = bouncerInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.onLockoutStarted = bouncerInteractor$special$$inlined$map$2;
        this.lastRecordedLockscreenTouchPosition = bouncerRepository.getLastRecordedLockscreenTouchPosition();
        this.scale = FlowKt.asStateFlow(bouncerRepository.getScale());
        Flow backScene = sceneBackInteractor.getBackScene();
        BouncerInteractor$special$$inlined$map$2 bouncerInteractor$special$$inlined$map$22 = new BouncerInteractor$special$$inlined$map$2(i2);
        bouncerInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = backScene;
        VarHandle.storeStoreFence();
        this.dismissDestination = bouncerInteractor$special$$inlined$map$22;
        this.bouncerExpansion = FlowTracing.INSTANCE.traceAsCounter(FlowKt.distinctUntilChanged(FlowKt.flowOf((Object[]) new Float[0])), "bouncer_expansion", false, new BouncerInteractor$$ExternalSyntheticLambda0());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object authenticate(java.util.List<? extends java.lang.Object> r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerInteractor.authenticate(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow getBouncerExpansion() {
        return this.bouncerExpansion;
    }

    public final Flow getDismissDestination() {
        return this.dismissDestination;
    }

    public final StateFlow getHintedPinLength() {
        return this.hintedPinLength;
    }

    public final MutableStateFlow getLastRecordedLockscreenTouchPosition() {
        return this.lastRecordedLockscreenTouchPosition;
    }

    public final SharedFlow getOnImeHiddenByUser() {
        return this.onImeHiddenByUser;
    }

    public final SharedFlow getOnIncorrectBouncerInput() {
        return this.onIncorrectBouncerInput;
    }

    public final Flow getOnLockoutStarted() {
        return this.onLockoutStarted;
    }

    public final Flow getPreferredBouncerInputSide() {
        return this.preferredBouncerInputSide;
    }

    public final StateFlow getScale() {
        return this.scale;
    }

    public final StateFlow isAutoConfirmEnabled() {
        return this.isAutoConfirmEnabled;
    }

    public final boolean isFalseBackgroundTap() {
        return this.falsingInteractor.isFalseTap(2);
    }

    public final Flow isOneHandedModeSupported() {
        return this.isOneHandedModeSupported;
    }

    public final Flow isPasswordObfuscationRequired() {
        return this.isPasswordObfuscationRequired;
    }

    public final StateFlow isPatternVisible() {
        return this.isPatternVisible;
    }

    public final StateFlow isPinEnhancedPrivacyEnabled() {
        return this.isPinEnhancedPrivacyEnabled;
    }

    public final Flow isUserSwitcherVisible() {
        return this.isUserSwitcherVisible;
    }

    public final void onDown() {
        this.falsingInteractor.avoidGesture();
    }

    public final void onFalseUserInput() {
        this.falsingInteractor.updateFalseConfidence(new FalsingClassifier.Result(true, 0.7d, "BouncerInteractor", "empty pattern input"));
    }

    public final Object onImeHiddenByUser(Continuation continuation) {
        MutableSharedFlow mutableSharedFlow = this._onImeHiddenByUser;
        Unit unit = Unit.INSTANCE;
        Object objEmit = mutableSharedFlow.emit(unit, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
    }

    public final void onIntentionalUserInput() {
        this.deviceEntryFaceAuthInteractor.onPrimaryBouncerUserInput();
        ((PowerRepositoryImpl) this.powerInteractor.repository).userTouch();
        this.falsingInteractor.updateFalseConfidence(FalsingClassifier.Result.passed(0.6d));
    }

    public final boolean passiveAuthMaySucceedBeforeFullyShowingBouncer() {
        if (Intrinsics.areEqual(this.authenticationInteractor.getAuthenticationMethod().getValue(), AuthenticationMethodModel.Sim.INSTANCE)) {
            return false;
        }
        return this.deviceEntryFaceAuthInteractor.canFaceAuthRun() || ((Boolean) this.activeUnlockInteractor.getCanRunActiveUnlock().getValue()).booleanValue();
    }

    public final void resetScale() {
        this.repository.getScale().setValue(Float.valueOf(1.0f));
    }

    public final void setPreferredBouncerInputSide(BouncerInputSide bouncerInputSide) {
        this.repository.setPreferredBouncerInputSide(bouncerInputSide);
    }
}
