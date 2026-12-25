package com.android.systemui.topwindoweffects.data.repository;

import android.R;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.Bundle;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferences;
import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SqueezeEffectRepositoryImpl implements SqueezeEffectRepository, InvocationEffectSetUiHintsHandler, InvocationEffectEnabler {
    public static final Companion Companion = new Companion();
    public static final String SET_INVOCATION_EFFECT_PARAMETERS_ACTION = "set_invocation_effect_parameters";
    private static final String TAG = "SqueezeEffectRepository";
    private final MutableStateFlow _gestureProgress;
    private final MutableStateFlow _isPowerButtonLongPressed;
    private final ActivityManager activityManager;
    private final Context context;
    private final StateFlow gestureProgress;
    private final GlobalSettings globalSettings;
    private final InputManager inputManager;
    private final Flow isEffectEnabled;
    public boolean isPowerButtonDownAndPowerKeySingleGestureActive;
    private final StateFlow isPowerButtonLongPressed;

    @SuppressLint({"MissingPermission"})
    private final Flow isPowerButtonPressedAsSingleGesture;
    private final Flow lockTaskMode;
    private final InvocationEffectPreferences preferences;
    private final TaskStackChangeListeners taskStackChangeListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getDEFAULT_INITIAL_DELAY_MILLIS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getDEFAULT_INWARD_EFFECT_DURATION_MILLIS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getDEFAULT_LONG_PRESS_POWER_DURATION_MILLIS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getSET_INVOCATION_EFFECT_PARAMETERS_ACTION$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl$isEffectEnabled$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int iIntValue = ((Number) obj2).intValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.I$0 = iIntValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && i == 0);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16911 extends SuspendLambda implements Function2 {
        final /* synthetic */ Executor $executor;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16911(Executor executor, Continuation continuation) {
            super(2, continuation);
            this.$executor = executor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16911 c16911 = SqueezeEffectRepositoryImpl.this.new C16911(this.$executor, continuation);
            c16911.L$0 = obj;
            return c16911;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16911) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl = SqueezeEffectRepositoryImpl.this;
                SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 = new SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1();
                squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1.this$0 = squeezeEffectRepositoryImpl;
                squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(false), SqueezeEffectRepositoryImpl.TAG, "init showInvocationEffect");
                SqueezeEffectRepositoryImpl.this.inputManager.registerKeyGestureEventListener(this.$executor, squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1);
                SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl2 = SqueezeEffectRepositoryImpl.this;
                SqueezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0 squeezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0 = new SqueezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0(i2);
                squeezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0.f$0 = squeezeEffectRepositoryImpl2;
                squeezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0.f$1 = squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, squeezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public SqueezeEffectRepositoryImpl(Context context, GlobalSettings globalSettings, InputManager inputManager, CoroutineContext coroutineContext, Executor executor, InvocationEffectPreferences invocationEffectPreferences, TaskStackChangeListeners taskStackChangeListeners, ActivityManager activityManager) {
        this.context = context;
        this.globalSettings = globalSettings;
        this.inputManager = inputManager;
        this.preferences = invocationEffectPreferences;
        this.taskStackChangeListeners = taskStackChangeListeners;
        this.activityManager = activityManager;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isPowerButtonLongPressed = MutableStateFlow;
        this.isPowerButtonLongPressed = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new SqueezeEffectRepository.GestureProgress(0.0f, SqueezeEffectRepository.GestureStatus.PARTIAL));
        this._gestureProgress = MutableStateFlow2;
        this.gestureProgress = FlowKt.asStateFlow(MutableStateFlow2);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new SqueezeEffectRepositoryImpl$lockTaskMode$1(this, null)), coroutineContext));
        this.lockTaskMode = flowDistinctUntilChanged;
        this.isEffectEnabled = FlowKt.combine(invocationEffectPreferences.isInvocationEffectEnabledByAssistant(), flowDistinctUntilChanged, new AnonymousClass1(3, null));
        this.isPowerButtonPressedAsSingleGesture = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new C16911(executor, null)), coroutineContext));
    }

    public static final void access$updateIsPowerButtonDownAndSingleGestureActive(SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl, KeyGestureEvent keyGestureEvent) {
        boolean z = false;
        squeezeEffectRepositoryImpl._isPowerButtonLongPressed.setValue(Boolean.valueOf(keyGestureEvent.getKeyGestureType() != 5 ? ((Boolean) squeezeEffectRepositoryImpl._isPowerButtonLongPressed.getValue()).booleanValue() && squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive : !(keyGestureEvent.getAction() != 2 || keyGestureEvent.isCancelled())));
        if (!squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive ? !(keyGestureEvent.getKeyGestureType() != 5 || keyGestureEvent.getAction() != 1) : !(keyGestureEvent.getKeyGestureType() == 5 && ((keyGestureEvent.getAction() == 2 && keyGestureEvent.isCancelled()) || (keyGestureEvent.getAction() == 2 && !keyGestureEvent.isCancelled())))) {
            z = true;
        }
        squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive = z;
    }

    private final long getLongPressPowerDurationFromSettings() {
        return this.globalSettings.getInt("power_button_long_press_duration_ms", this.context.getResources().getInteger(R.integer.config_notificationWarnRemoteViewSizeBytes));
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SqueezeEffectRepository:");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  isPowerButtonLongPressed=", this._isPowerButtonLongPressed.getValue(), printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isPowerButtonDownAndPowerKeySingleGestureActive=", this.isPowerButtonDownAndPowerKeySingleGestureActive);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isLockTaskModeNone=", this.activityManager.getLockTaskModeState() == 0);
        printWriter.println("  longPressPowerDurationFromSettings=" + getLongPressPowerDurationFromSettings());
        printWriter.println("  invocationEffectInitialDelayMillis=" + getLppInvocationEffectInitialDelayMillis());
        printWriter.println("  invocationEffectInAnimationDurationMillis=" + getLppInvocationEffectInAnimationDurationMillis());
        printWriter.println("  invocationEffectOutAnimationDurationMillis=" + getInvocationEffectOutAnimationDurationMillis());
        this.preferences.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public long getGestureInvocationEffectInAnimationDurationMillis() {
        return this.preferences.getInwardAnimationPaddingDurationMillis();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public long getInvocationEffectOutAnimationDurationMillis() {
        return this.preferences.getOutwardAnimationDurationMillis();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public long getLppInvocationEffectInAnimationDurationMillis() {
        return (this.preferences.getInwardAnimationPaddingDurationMillis() + getLongPressPowerDurationFromSettings()) - getLppInvocationEffectInitialDelayMillis();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public long getLppInvocationEffectInitialDelayMillis() {
        return Math.max(0L, getLongPressPowerDurationFromSettings() - 500) + 150;
    }

    public final void hideGestureEffect() {
        if (isGestureEffectEnabled()) {
            this._gestureProgress.setValue(new SqueezeEffectRepository.GestureProgress(0.0f, SqueezeEffectRepository.GestureStatus.HIDDEN));
        }
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public Flow isEffectEnabled() {
        return this.isEffectEnabled;
    }

    public final boolean isGestureEffectEnabled() {
        return ((Boolean) this.preferences.isInvocationEffectEnabledByAssistant().getValue()).booleanValue();
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public Flow isPowerButtonPressedAsSingleGesture() {
        return this.isPowerButtonPressedAsSingleGesture;
    }

    public final void onGestureCompletion() {
        if (isGestureEffectEnabled()) {
            this._gestureProgress.setValue(new SqueezeEffectRepository.GestureProgress(0.0f, SqueezeEffectRepository.GestureStatus.COMPLETED));
        }
    }

    public final void onGestureProgress(float f) {
        if (isGestureEffectEnabled()) {
            this._gestureProgress.setValue(new SqueezeEffectRepository.GestureProgress(f, SqueezeEffectRepository.GestureStatus.PARTIAL));
        }
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectEnabler
    public void setEnabled(boolean z) {
        setInvocationEffectPreferences(Boolean.valueOf(z), null, null);
    }

    public final void setInvocationEffectPreferences(Boolean bool, Long l, Long l2) {
        InvocationEffectPreferences invocationEffectPreferences = this.preferences;
        invocationEffectPreferences.setInvocationEffectConfig(new InvocationEffectPreferences.Config(l != null ? l.longValue() : this.preferences.getInwardAnimationPaddingDurationMillis(), l2 != null ? l2.longValue() : this.preferences.getOutwardAnimationDurationMillis(), bool != null ? bool.booleanValue() : ((InvocationEffectPreferencesImpl) invocationEffectPreferences).isInvocationEffectEnabledInPreferences()), !((InvocationEffectPreferencesImpl) this.preferences).isCurrentUserAndAssistantPersisted());
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.InvocationEffectSetUiHintsHandler
    public boolean tryHandleSetUiHints(Bundle bundle) {
        String string = bundle.getString("action");
        if (string == null || string.hashCode() != -976877018 || !string.equals(SET_INVOCATION_EFFECT_PARAMETERS_ACTION)) {
            return false;
        }
        setInvocationEffectPreferences(bundle.containsKey(InvocationEffectPreferencesImpl.IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT) ? Boolean.valueOf(bundle.getBoolean(InvocationEffectPreferencesImpl.IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT, false)) : null, bundle.containsKey(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS) ? Long.valueOf(bundle.getLong(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_IN_DURATION_PADDING_MS, 450L)) : null, bundle.containsKey(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS) ? Long.valueOf(bundle.getLong(InvocationEffectPreferencesImpl.INVOCATION_EFFECT_ANIMATION_OUT_DURATION_MS, 400L)) : null);
        return true;
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public StateFlow getGestureProgress() {
        return this.gestureProgress;
    }

    @Override // com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository
    public StateFlow isPowerButtonLongPressed() {
        return this.isPowerButtonLongPressed;
    }
}
