package com.android.systemui.keyguard.domain.interactor;

import android.annotation.SuppressLint;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardShowWhileAwakeInteractor {
    private final CoroutineScope backgroundScope;
    private final Flow inLockdown;
    private final Flow keyguardReenabled;
    private final Flow showWhileAwakeEvents;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow switchedToSecureUserDuringGoingAway;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$onSwitchedToSecureUserWhileKeyguardGoingAway$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardShowWhileAwakeInteractor.this.new AnonymousClass1(continuation);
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
                MutableSharedFlow switchedToSecureUserDuringGoingAway = KeyguardShowWhileAwakeInteractor.this.getSwitchedToSecureUserDuringGoingAway();
                ShowWhileAwakeReason showWhileAwakeReason = ShowWhileAwakeReason.SWITCHED_TO_SECURE_USER_WHILE_GOING_AWAY;
                this.label = 1;
                if (switchedToSecureUserDuringGoingAway.emit(showWhileAwakeReason, this) == coroutine_suspended) {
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

    public KeyguardShowWhileAwakeInteractor(CoroutineScope coroutineScope, BiometricSettingsRepository biometricSettingsRepository, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor) {
        this.backgroundScope = coroutineScope;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(biometricSettingsRepository.isCurrentUserInLockdown());
        int i = 0;
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$1 keyguardShowWhileAwakeInteractor$special$$inlined$filter$1 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$1(i);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$1 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(i);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.inLockdown = keyguardShowWhileAwakeInteractor$special$$inlined$map$1;
        StateFlow stateFlowIsKeyguardEnabled = keyguardEnabledInteractor.isKeyguardEnabled();
        int i2 = 1;
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$12 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(i2);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowIsKeyguardEnabled;
        VarHandle.storeStoreFence();
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(keyguardShowWhileAwakeInteractor$special$$inlined$map$12, keyguardEnabledInteractor.getShowKeyguardWhenReenabled());
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$1 keyguardShowWhileAwakeInteractor$special$$inlined$filter$12 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$1(i2);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$13 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(2);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.keyguardReenabled = keyguardShowWhileAwakeInteractor$special$$inlined$map$13;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.switchedToSecureUserDuringGoingAway = mutableSharedFlowMutableSharedFlow$default;
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4 keyguardShowWhileAwakeInteractor$special$$inlined$filter$4 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4(i);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$4.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$1;
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$4.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$14 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(3);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$filter$4;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$15 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(4);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        MutableSharedFlow showNowEvents = keyguardServiceShowLockscreenInteractor.getShowNowEvents();
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4 keyguardShowWhileAwakeInteractor$special$$inlined$filter$42 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4(i2);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$42.$this_unsafeTransform$inlined = showNowEvents;
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$42.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        this.showWhileAwakeEvents = FlowKt.merge(keyguardShowWhileAwakeInteractor$special$$inlined$map$14, keyguardShowWhileAwakeInteractor$special$$inlined$map$15, keyguardShowWhileAwakeInteractor$special$$inlined$filter$42, mutableSharedFlowMutableSharedFlow$default);
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final Flow getShowWhileAwakeEvents() {
        return this.showWhileAwakeEvents;
    }

    public final MutableSharedFlow getSwitchedToSecureUserDuringGoingAway() {
        return this.switchedToSecureUserDuringGoingAway;
    }

    public final void onSwitchedToSecureUserWhileKeyguardGoingAway() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
