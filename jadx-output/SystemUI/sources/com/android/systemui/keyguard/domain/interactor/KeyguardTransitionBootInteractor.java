package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTransitionBootInteractor {
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final OnBootTransitionInteractor onBootTransitionInteractor;
    private final KeyguardTransitionRepository repository;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionBootInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (KeyguardTransitionBootInteractor.this.getInternalTransitionInteractor().currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getFrom() != KeyguardState.OFF) {
                    Boxing.boxInt(Log.e("KeyguardTransitionBootInteractor", "We've already transitioned to a state other than OFF. We'll respect that transition, but this should not happen."));
                } else {
                    KeyguardState keyguardState = ((Boolean) KeyguardTransitionBootInteractor.this.getKeyguardInteractor().primaryBouncerShowing.getValue()).booleanValue() ? KeyguardState.PRIMARY_BOUNCER : (KeyguardTransitionBootInteractor.this.getOnBootTransitionInteractor().showLockscreenOnBoot() && ((Boolean) KeyguardTransitionBootInteractor.this.getKeyguardInteractor().isKeyguardShowing().getValue()).booleanValue()) ? KeyguardState.LOCKSCREEN : KeyguardState.GONE;
                    KeyguardTransitionRepository repository = KeyguardTransitionBootInteractor.this.getRepository();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(keyguardState);
                    this.label = 2;
                    if (repository.emitInitialStepsFromOff(keyguardState, false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public KeyguardTransitionBootInteractor(CoroutineScope coroutineScope, DeviceEntryInteractor deviceEntryInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, OnBootTransitionInteractor onBootTransitionInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionRepository keyguardTransitionRepository) {
        this.scope = coroutineScope;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.onBootTransitionInteractor = onBootTransitionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.repository = keyguardTransitionRepository;
    }

    public final DeviceEntryInteractor getDeviceEntryInteractor() {
        return this.deviceEntryInteractor;
    }

    public final DeviceProvisioningInteractor getDeviceProvisioningInteractor() {
        return this.deviceProvisioningInteractor;
    }

    public final InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    public final KeyguardInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }

    public final KeyguardTransitionInteractor getKeyguardTransitionInteractor() {
        return this.keyguardTransitionInteractor;
    }

    public final OnBootTransitionInteractor getOnBootTransitionInteractor() {
        return this.onBootTransitionInteractor;
    }

    public final KeyguardTransitionRepository getRepository() {
        return this.repository;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
