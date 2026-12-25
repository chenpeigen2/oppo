package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardDismissTransitionInteractor {
    public static final long HIDDEN_NOT_GONE_DEBOUNCE;
    private final FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor;
    private final FromAodTransitionInteractor fromAodTransitionInteractor;
    private final FromDozingTransitionInteractor fromDozingTransitionInteractor;
    private final FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor;
    private final FromOccludedTransitionInteractor fromOccludedTransitionInteractor;
    private final FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final PowerInteractor powerInteractor;
    private final KeyguardTransitionRepository repository;
    private final CoroutineScope scope;
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(KeyguardDismissTransitionInteractor.class).getSimpleName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02131 implements FlowCollector {
            public /* synthetic */ KeyguardDismissTransitionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor = this.this$0;
                if (zBooleanValue || !KeyguardDismissTransitionInteractor.access$shouldTransitionHiddenKeyguardToGone(keyguardDismissTransitionInteractor)) {
                    return Unit.INSTANCE;
                }
                KeyguardState to = keyguardDismissTransitionInteractor.repository.getCurrentTransitionInfo().getTo();
                ValueAnimator valueAnimatorAccess$animatorToGone = KeyguardDismissTransitionInteractor.access$animatorToGone(keyguardDismissTransitionInteractor, to);
                if (valueAnimatorAccess$animatorToGone == null) {
                    return Unit.INSTANCE;
                }
                if (keyguardDismissTransitionInteractor.repository.getCurrentTransitionInfo().getTo() != to || !KeyguardDismissTransitionInteractor.access$shouldTransitionHiddenKeyguardToGone(keyguardDismissTransitionInteractor)) {
                    return Unit.INSTANCE;
                }
                Log.i(KeyguardDismissTransitionInteractor.TAG, "keyguard hidden but transition still " + to + ", transition to GONE");
                Object objStartTransition = keyguardDismissTransitionInteractor.repository.startTransition(new TransitionInfo("KeyguardDismissTransitionInteractor(hidden but not GONE)", to, KeyguardState.GONE, valueAnimatorAccess$animatorToGone, TransitionModeOnCanceled.LAST_VALUE), continuation);
                return objStartTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransition : Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardDismissTransitionInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowM11149debounceHG0u8IE = FlowKt.m11149debounceHG0u8IE(KeyguardDismissTransitionInteractor.this.keyguardInteractor.isKeyguardShowing(), KeyguardDismissTransitionInteractor.HIDDEN_NOT_GONE_DEBOUNCE);
                KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor = KeyguardDismissTransitionInteractor.this;
                C02131 c02131 = new C02131();
                c02131.this$0 = keyguardDismissTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowM11149debounceHG0u8IE.collect(c02131, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13971 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onAlreadyGone;
        final /* synthetic */ String $reason;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13971(String str, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$reason = str;
            this.$onAlreadyGone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardDismissTransitionInteractor.this.new C13971(this.$reason, this.$onAlreadyGone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13971) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardState to = KeyguardDismissTransitionInteractor.this.repository.getCurrentTransitionInfo().getTo();
                int iOrdinal = to.ordinal();
                TransitionInteractor transitionInteractor = iOrdinal != 1 ? iOrdinal != 10 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? null : KeyguardDismissTransitionInteractor.this.fromLockscreenTransitionInteractor : KeyguardDismissTransitionInteractor.this.fromPrimaryBouncerTransitionInteractor : KeyguardDismissTransitionInteractor.this.fromAlternateBouncerTransitionInteractor : KeyguardDismissTransitionInteractor.this.fromAodTransitionInteractor : KeyguardDismissTransitionInteractor.this.fromOccludedTransitionInteractor : KeyguardDismissTransitionInteractor.this.fromDozingTransitionInteractor;
                ValueAnimator defaultAnimatorForTransitionsToState = transitionInteractor != null ? transitionInteractor.getDefaultAnimatorForTransitionsToState(KeyguardState.GONE) : null;
                KeyguardState keyguardState = KeyguardState.GONE;
                if (to == keyguardState || defaultAnimatorForTransitionsToState == null) {
                    Log.i(KeyguardDismissTransitionInteractor.TAG, "Can't transition to GONE from " + to + "; ignoring startDismissKeyguardTransition.");
                    Function0 function0 = this.$onAlreadyGone;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    KeyguardTransitionRepository keyguardTransitionRepository = KeyguardDismissTransitionInteractor.this.repository;
                    TransitionInfo transitionInfo = new TransitionInfo("KeyguardDismissTransitionInteractor".concat(!StringsKt__StringsKt.isBlank(this.$reason) ? Bundler$$ExternalSyntheticOutline0.m("(", this.$reason, ")") : ""), to, keyguardState, defaultAnimatorForTransitionsToState, TransitionModeOnCanceled.LAST_VALUE);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(to);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(defaultAnimatorForTransitionsToState);
                    this.label = 1;
                    if (keyguardTransitionRepository.startTransition(transitionInfo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    static {
        Duration.Companion companion = Duration.Companion;
        HIDDEN_NOT_GONE_DEBOUNCE = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
    }

    public KeyguardDismissTransitionInteractor(CoroutineScope coroutineScope, KeyguardTransitionRepository keyguardTransitionRepository, FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, FromAodTransitionInteractor fromAodTransitionInteractor, FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor, FromDozingTransitionInteractor fromDozingTransitionInteractor, FromOccludedTransitionInteractor fromOccludedTransitionInteractor, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.repository = keyguardTransitionRepository;
        this.fromLockscreenTransitionInteractor = fromLockscreenTransitionInteractor;
        this.fromPrimaryBouncerTransitionInteractor = fromPrimaryBouncerTransitionInteractor;
        this.fromAodTransitionInteractor = fromAodTransitionInteractor;
        this.fromAlternateBouncerTransitionInteractor = fromAlternateBouncerTransitionInteractor;
        this.fromDozingTransitionInteractor = fromDozingTransitionInteractor;
        this.fromOccludedTransitionInteractor = fromOccludedTransitionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.powerInteractor = powerInteractor;
    }

    public static final ValueAnimator access$animatorToGone(KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, KeyguardState keyguardState) {
        keyguardDismissTransitionInteractor.getClass();
        int iOrdinal = keyguardState.ordinal();
        TransitionInteractor transitionInteractor = iOrdinal != 1 ? iOrdinal != 10 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? null : keyguardDismissTransitionInteractor.fromLockscreenTransitionInteractor : keyguardDismissTransitionInteractor.fromPrimaryBouncerTransitionInteractor : keyguardDismissTransitionInteractor.fromAlternateBouncerTransitionInteractor : keyguardDismissTransitionInteractor.fromAodTransitionInteractor : keyguardDismissTransitionInteractor.fromOccludedTransitionInteractor : keyguardDismissTransitionInteractor.fromDozingTransitionInteractor;
        if (transitionInteractor != null) {
            return transitionInteractor.getDefaultAnimatorForTransitionsToState(KeyguardState.GONE);
        }
        return null;
    }

    public static final boolean access$shouldTransitionHiddenKeyguardToGone(KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor) {
        return (((Boolean) keyguardDismissTransitionInteractor.keyguardInteractor.isKeyguardShowing().getValue()).booleanValue() || ((Boolean) keyguardDismissTransitionInteractor.keyguardInteractor.isKeyguardOccluded().getValue()).booleanValue() || !((WakefulnessModel) keyguardDismissTransitionInteractor.powerInteractor.getDetailedWakefulness().getValue()).isAwake() || keyguardDismissTransitionInteractor.repository.getCurrentTransitionInfo().getTo() == KeyguardState.GONE) ? false : true;
    }

    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }

    public final void startDismissKeyguardTransition(String str, Function0 function0) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("#startDismissKeyguardTransition(reason=", str, ")", TAG);
        BuildersKt.launch$default(this.scope, null, null, new C13971(str, function0, null), 3);
    }

    public final void startDismissKeyguardTransition(String str) {
        startDismissKeyguardTransition(str, null);
    }
}
