package com.android.systemui.keyguard.data.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTransitionListener;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel;
import com.android.systemui.keyguard.shared.model.CameraLaunchType;
import com.android.systemui.keyguard.shared.model.DismissAction;
import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import com.android.systemui.keyguard.shared.model.KeyguardDone;
import com.android.systemui.keyguard.shared.model.LockAfterDelayTimerState;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardRepositoryImpl implements KeyguardRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardRepositoryImpl";
    private final MutableStateFlow _animateBottomAreaDozingTransitions;
    private final MutableStateFlow _aodIsShow;
    private final MutableStateFlow _biometricUnlockState;
    private final MutableStateFlow _canIgnoreAuthAndReturnToGone;
    private final MutableStateFlow _dismissAction;
    private final MutableStateFlow _dozeTimeTick;
    private final MutableStateFlow _isAodAvailable;
    private final MutableStateFlow _isDozing;
    private final MutableStateFlow _isKeyguardEnabled;
    private final MutableStateFlow _isQuickSettingsVisible;
    private final MutableStateFlow _keyguardAlpha;
    private final MutableSharedFlow _keyguardDone;
    private final MutableStateFlow _lastDozeTapToWakePosition;
    private final MutableStateFlow ambientIndicationVisible;
    private final StateFlow animateBottomAreaDozingTransitions;
    private final StateFlow aodIsShow;
    private final Context applicationContext;
    private final AuthController authController;
    private final StateFlow biometricUnlockState;
    private final StateFlow canIgnoreAuthAndReturnToGone;
    private final StateFlow dismissAction;
    private final StateFlow dozeTimeTick;
    private final DozeTransitionListener dozeTransitionListener;
    private final StateFlow dozeTransitionModel;
    private final DreamOverlayCallbackController dreamOverlayCallbackController;
    private final Flow faceSensorLocation;
    private final Flow fingerprintSensorLocation;
    private final MutableStateFlow hasTrust;
    private final StateFlow isAodAvailable;
    private final StateFlow isDozing;
    private final MutableStateFlow isDreaming;
    private final Flow isDreamingWithOverlay;
    private final Flow isEncryptedOrLockdown;
    private final MutableStateFlow isKeyguardDismissible;
    private final StateFlow isKeyguardEnabled;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow isKeyguardGoingAway;
    private final MutableStateFlow isKeyguardOccluded;
    private final MutableStateFlow isKeyguardShowing;
    private final Flow isQuickSettingsVisible;
    private final StateFlow keyguardAlpha;
    private final SharedFlow keyguardDone;
    private final MutableSharedFlow keyguardDoneAnimationsFinished;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final StateFlow lastDozeTapToWakePosition;
    private final MutableStateFlow lastRootViewTapPosition;
    private final MutableStateFlow lockAfterDelayState;
    private final CoroutineDispatcher mainDispatcher;
    private final MutableStateFlow onCameraLaunchDetected;
    private final MutableStateFlow panelAlpha;
    private final CoroutineScope scope;
    private final MutableStateFlow showDismissibleKeyguard;
    private final StateFlow statusBarState;
    private final SystemClock systemClock;
    private final MutableStateFlow topClippingBounds;
    private final UserTracker userTracker;
    private final MutableStateFlow zoomOut;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02081 implements FlowCollector {
            public static final C02081 INSTANCE = new C02081();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardRepositoryImpl.this.new AnonymousClass1(continuation);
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
                MutableStateFlow mutableStateFlowIsKeyguardShowing = KeyguardRepositoryImpl.this.isKeyguardShowing();
                this.label = 1;
                if (mutableStateFlowIsKeyguardShowing.collect(C02081.INSTANCE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$isDreamingWithOverlay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13841 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C13841(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13841 c13841 = KeyguardRepositoryImpl.this.new C13841(continuation);
            c13841.L$0 = obj;
            return c13841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13841) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1 keyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1 = new KeyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1();
                keyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                KeyguardRepositoryImpl.this.dreamOverlayCallbackController.addCallback((DreamOverlayCallbackController.Callback) keyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(KeyguardRepositoryImpl.this.dreamOverlayCallbackController.isDreaming), KeyguardRepositoryImpl.TAG, "initial isDreamingWithOverlay");
                KeyguardRepositoryImpl keyguardRepositoryImpl = KeyguardRepositoryImpl.this;
                KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(3);
                keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$0 = keyguardRepositoryImpl;
                keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(keyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$isEncryptedOrLockdown$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13851 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C13851(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13851 c13851 = KeyguardRepositoryImpl.this.new C13851(continuation);
            c13851.L$0 = obj;
            return c13851;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13851) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1 keyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1 = new KeyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1();
                keyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                KeyguardRepositoryImpl.this.keyguardUpdateMonitor.registerCallback(keyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1);
                KeyguardRepositoryImpl keyguardRepositoryImpl = KeyguardRepositoryImpl.this;
                KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(4);
                keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$0 = keyguardRepositoryImpl;
                keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(keyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$isEncryptedOrLockdown$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = KeyguardRepositoryImpl.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Integer numBoxInt = Boxing.boxInt(KeyguardRepositoryImpl.this.userTracker.getUserId());
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(numBoxInt, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$isEncryptedOrLockdown$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = KeyguardRepositoryImpl.this.new AnonymousClass4(continuation);
            anonymousClass4.I$0 = ((Number) obj).intValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(KeyguardRepositoryImpl.this.keyguardUpdateMonitor.isEncryptedOrLockdown(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public static Unit $r8$lambda$uHNo9_t_Ri8gLvRNZKt15RIRMUs(KeyguardRepositoryImpl keyguardRepositoryImpl, KeyguardRepositoryImpl$callback$1 keyguardRepositoryImpl$callback$1) {
        ((KeyguardStateControllerImpl) keyguardRepositoryImpl.keyguardStateController).removeCallback(keyguardRepositoryImpl$callback$1);
        return Unit.INSTANCE;
    }

    public KeyguardRepositoryImpl(StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, DozeTransitionListener dozeTransitionListener, AuthController authController, DreamOverlayCallbackController dreamOverlayCallbackController, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, SystemClock systemClock, FacePropertyRepository facePropertyRepository, UserTracker userTracker, LockPatternUtils lockPatternUtils) {
        this.keyguardStateController = keyguardStateController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.dozeTransitionListener = dozeTransitionListener;
        this.authController = authController;
        this.dreamOverlayCallbackController = dreamOverlayCallbackController;
        this.mainDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.applicationContext = context;
        this.systemClock = systemClock;
        this.userTracker = userTracker;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DismissAction.None.INSTANCE);
        this._dismissAction = MutableStateFlow;
        this.dismissAction = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._keyguardDone = mutableSharedFlowMutableSharedFlow$default;
        this.keyguardDone = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.keyguardDoneAnimationsFinished = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._animateBottomAreaDozingTransitions = MutableStateFlow2;
        this.animateBottomAreaDozingTransitions = FlowKt.asStateFlow(MutableStateFlow2);
        Float fValueOf = Float.valueOf(1.0f);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(fValueOf);
        this._keyguardAlpha = MutableStateFlow3;
        this.keyguardAlpha = FlowKt.asStateFlow(MutableStateFlow3);
        this.onCameraLaunchDetected = StateFlowKt.MutableStateFlow(new CameraLaunchSourceModel((CameraLaunchType) null, false, 7));
        this.lockAfterDelayState = StateFlowKt.MutableStateFlow(LockAfterDelayTimerState.INACTIVE);
        this.panelAlpha = StateFlowKt.MutableStateFlow(fValueOf);
        this.zoomOut = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this.topClippingBounds = StateFlowKt.MutableStateFlow(null);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        this.isKeyguardShowing = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl.mShowing));
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isAodAvailable = MutableStateFlow4;
        this.isAodAvailable = FlowKt.asStateFlow(MutableStateFlow4);
        this.isKeyguardOccluded = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl.mOccluded));
        this.isKeyguardDismissible = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateController.isUnlocked()));
        KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) keyguardStateController;
        this.hasTrust = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl2.mCanDismissLockScreen));
        this.isKeyguardGoingAway = SharedFlowKt.MutableSharedFlow$default(0, 3, BufferOverflow.DROP_OLDEST, 1);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._isKeyguardEnabled = MutableStateFlow5;
        this.isKeyguardEnabled = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._canIgnoreAuthAndReturnToGone = MutableStateFlow6;
        this.canIgnoreAuthAndReturnToGone = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(Boolean.valueOf(statusBarStateController.isDozing()));
        this._isDozing = MutableStateFlow7;
        this.isDozing = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._aodIsShow = MutableStateFlow8;
        this.aodIsShow = FlowKt.asStateFlow(MutableStateFlow8);
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(0L);
        this._dozeTimeTick = MutableStateFlow9;
        this.dozeTimeTick = FlowKt.asStateFlow(MutableStateFlow9);
        this.showDismissibleKeyguard = StateFlowKt.MutableStateFlow(0L);
        MutableStateFlow MutableStateFlow10 = StateFlowKt.MutableStateFlow(null);
        this._lastDozeTapToWakePosition = MutableStateFlow10;
        this.lastDozeTapToWakePosition = FlowKt.asStateFlow(MutableStateFlow10);
        this.lastRootViewTapPosition = StateFlowKt.MutableStateFlow(null);
        this.ambientIndicationVisible = StateFlowKt.MutableStateFlow(bool);
        this.isDreamingWithOverlay = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C13841(null)));
        this.isDreaming = StateFlowKt.MutableStateFlow(bool);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$dozeTransitionModel$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.dozeTransitionModel = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, companion.getEagerly(), new DozeTransitionModel(dozeMachineStateToModel(dozeTransitionListener.getOldState()), dozeMachineStateToModel(dozeTransitionListener.getNewState())));
        Flow flowConflatedCallbackFlow2 = FlowConflatedKt.conflatedCallbackFlow(new C13851(null));
        KeyguardRepositoryImpl$special$$inlined$filter$1 keyguardRepositoryImpl$special$$inlined$filter$1 = new KeyguardRepositoryImpl$special$$inlined$filter$1();
        keyguardRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow2;
        keyguardRepositoryImpl$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isEncryptedOrLockdown = FlowKt.flowOn(FlowKt.mapLatest(FlowKt.onStart(keyguardRepositoryImpl$special$$inlined$filter$1, new AnonymousClass3(null)), new AnonymousClass4(null)), coroutineDispatcher);
        this.statusBarState = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$statusBarState$1(statusBarStateController, this, null)), coroutineScope, companion.getEagerly(), statusBarStateIntToObject(statusBarStateController.getState()));
        MutableStateFlow MutableStateFlow11 = StateFlowKt.MutableStateFlow(new BiometricUnlockModel(BiometricUnlockMode.NONE, null));
        this._biometricUnlockState = MutableStateFlow11;
        this.biometricUnlockState = FlowKt.asStateFlow(MutableStateFlow11);
        this.fingerprintSensorLocation = FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$fingerprintSensorLocation$1(this, null));
        this.faceSensorLocation = facePropertyRepository.getSensorLocation();
        MutableStateFlow MutableStateFlow12 = StateFlowKt.MutableStateFlow(bool);
        this._isQuickSettingsVisible = MutableStateFlow12;
        this.isQuickSettingsVisible = FlowKt.asStateFlow(MutableStateFlow12);
        KeyguardRepositoryImpl$callback$1 keyguardRepositoryImpl$callback$1 = new KeyguardRepositoryImpl$callback$1();
        keyguardRepositoryImpl$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardStateControllerImpl2.addCallback((KeyguardStateController.Callback) keyguardRepositoryImpl$callback$1);
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        KeyguardRepositoryImpl$$ExternalSyntheticLambda0 keyguardRepositoryImpl$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$$ExternalSyntheticLambda0();
        keyguardRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        keyguardRepositoryImpl$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$callback$1;
        VarHandle.storeStoreFence();
        jobLaunchTraced$default.invokeOnCompletion(keyguardRepositoryImpl$$ExternalSyntheticLambda0);
    }

    public static DozeStateModel dozeMachineStateToModel(DozeMachine.State state) {
        switch (state.ordinal()) {
            case 0:
                return DozeStateModel.UNINITIALIZED;
            case 1:
                return DozeStateModel.INITIALIZED;
            case 2:
                return DozeStateModel.DOZE;
            case 3:
                return DozeStateModel.DOZE_SUSPEND_TRIGGERS;
            case 4:
                return DozeStateModel.DOZE_AOD;
            case 5:
                return DozeStateModel.DOZE_REQUEST_PULSE;
            case 6:
                return DozeStateModel.DOZE_PULSING;
            case 7:
                return DozeStateModel.DOZE_PULSING_BRIGHT;
            case 8:
                return DozeStateModel.DOZE_PULSING_WITHOUT_UI;
            case 9:
                return DozeStateModel.DOZE_PULSING_AUTH_UI;
            case 10:
                return DozeStateModel.DOZE_PULSE_DONE;
            case 11:
                return DozeStateModel.FINISH;
            case 12:
                return DozeStateModel.DOZE_AOD_PAUSED;
            case 13:
                return DozeStateModel.DOZE_AOD_PAUSING;
            case 14:
                return DozeStateModel.DOZE_AOD_DOCKED;
            case 15:
                return DozeStateModel.DOZE_AOD_MINMODE;
            default:
                Path$$ExternalSyntheticBUOutline0.m("Invalid DozeMachine.State: state");
                return null;
        }
    }

    public static StatusBarState statusBarStateIntToObject(int i) {
        if (i == 0) {
            return StatusBarState.SHADE;
        }
        if (i == 1) {
            return StatusBarState.KEYGUARD;
        }
        if (i == 2) {
            return StatusBarState.SHADE_LOCKED;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid StatusBarState value: "));
        return null;
    }

    public final void dozeTimeTick() {
        MutableStateFlow mutableStateFlow = this._dozeTimeTick;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableStateFlow.setValue(Long.valueOf(android.os.SystemClock.uptimeMillis()));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getAmbientIndicationVisible() {
        return this.ambientIndicationVisible;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getAnimateBottomAreaDozingTransitions() {
        return this.animateBottomAreaDozingTransitions;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getAodIsShow() {
        return this.aodIsShow;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getBiometricUnlockState() {
        return this.biometricUnlockState;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getCanIgnoreAuthAndReturnToGone() {
        return this.canIgnoreAuthAndReturnToGone;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getDismissAction() {
        return this.dismissAction;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getDozeTransitionModel() {
        return this.dozeTransitionModel;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Flow getFaceSensorLocation() {
        return this.faceSensorLocation;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Flow getFingerprintSensorLocation() {
        return this.fingerprintSensorLocation;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getKeyguardAlpha() {
        return this.keyguardAlpha;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getLastDozeTapToWakePosition() {
        return this.lastDozeTapToWakePosition;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getLastRootViewTapPosition() {
        return this.lastRootViewTapPosition;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getLockAfterDelayState() {
        return this.lockAfterDelayState;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getOnCameraLaunchDetected() {
        return this.onCameraLaunchDetected;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getPanelAlpha() {
        return this.panelAlpha;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getShowDismissibleKeyguard() {
        return this.showDismissibleKeyguard;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getStatusBarState() {
        return this.statusBarState;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getTopClippingBounds() {
        return this.topClippingBounds;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow isAodAvailable() {
        return this.isAodAvailable;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow isDozing() {
        return this.isDozing;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow isDreaming() {
        return this.isDreaming;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Flow isDreamingWithOverlay() {
        return this.isDreamingWithOverlay;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Flow isEncryptedOrLockdown() {
        return this.isEncryptedOrLockdown;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow isKeyguardEnabled() {
        return this.isKeyguardEnabled;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableSharedFlow isKeyguardGoingAway() {
        return this.isKeyguardGoingAway;
    }

    /* renamed from: isKeyguardShowing, reason: collision with other method in class */
    public final boolean m5959isKeyguardShowing() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Flow isQuickSettingsVisible() {
        return this.isQuickSettingsVisible;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setAnimateDozingTransitions(boolean z) {
        this._animateBottomAreaDozingTransitions.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setAodAvailable(boolean z) {
        this._isAodAvailable.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setAodIsShow(boolean z) {
        this._aodIsShow.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setBiometricUnlockState(BiometricUnlockMode biometricUnlockMode, BiometricUnlockSource biometricUnlockSource) {
        this._biometricUnlockState.setValue(new BiometricUnlockModel(biometricUnlockMode, biometricUnlockSource));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setCanIgnoreAuthAndReturnToGone(boolean z) {
        this._canIgnoreAuthAndReturnToGone.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public DismissAction setDismissAction(DismissAction dismissAction) {
        Object value;
        DismissAction dismissAction2;
        MutableStateFlow mutableStateFlow = this._dismissAction;
        do {
            value = mutableStateFlow.getValue();
            dismissAction2 = (DismissAction) value;
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, dismissAction));
        return dismissAction2;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setDreaming(boolean z) {
        isDreaming().setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setIsDozing(boolean z) {
        this._isDozing.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setKeyguardAlpha(float f) {
        this._keyguardAlpha.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public Object setKeyguardDone(KeyguardDone keyguardDone, Continuation continuation) {
        Object objEmit = this._keyguardDone.emit(keyguardDone, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setKeyguardEnabled(boolean z) {
        this._isKeyguardEnabled.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setLastDozeTapToWakePosition(Point point) {
        this._lastDozeTapToWakePosition.setValue(point);
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setPanelAlpha(float f) {
        getPanelAlpha().setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setQuickSettingsVisible(boolean z) {
        this._isQuickSettingsVisible.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public void setZoomOut(float f) {
        getZoomOut().setValue(Float.valueOf(f));
    }

    public final void showDismissibleKeyguard() {
        MutableStateFlow showDismissibleKeyguard = getShowDismissibleKeyguard();
        ((SystemClockImpl) this.systemClock).getClass();
        showDismissibleKeyguard.setValue(Long.valueOf(android.os.SystemClock.uptimeMillis()));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public StateFlow getDozeTimeTick() {
        return this.dozeTimeTick;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getHasTrust() {
        return this.hasTrust;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public SharedFlow getKeyguardDone() {
        return this.keyguardDone;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableSharedFlow getKeyguardDoneAnimationsFinished() {
        return this.keyguardDoneAnimationsFinished;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow getZoomOut() {
        return this.zoomOut;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow isKeyguardDismissible() {
        return this.isKeyguardDismissible;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow isKeyguardOccluded() {
        return this.isKeyguardOccluded;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardRepository
    public MutableStateFlow isKeyguardShowing() {
        return this.isKeyguardShowing;
    }
}
