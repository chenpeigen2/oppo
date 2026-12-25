package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.gesture.SwipeStatusBarAwayGestureHandler;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OngoingCallStatusBarInteractor implements SystemUIDisplaySubcomponent.LifecycleListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OngoingCall";
    private final MutableStateFlow _isChipSwipedAway;
    public final int displayId;
    private final StateFlow isChipSwipedAway;
    private final Flow isGestureListeningEnabled;
    private final Flow isStatusBarRequiredForOngoingCall;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final CoroutineContext mainCoroutineContext;
    private final OngoingCallInteractor ongoingCallInteractor;
    private final CoroutineScope scope;
    private final StatusBarModePerDisplayRepository statusBarModeRepository;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;
    private final SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$isGestureListeningEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = OngoingCallStatusBarInteractor.this.new AnonymousClass1((Continuation) obj4);
            anonymousClass1.L$0 = (OngoingCallModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = OngoingCallStatusBarInteractor.this;
            Companion companion = OngoingCallStatusBarInteractor.Companion;
            ongoingCallStatusBarInteractor.getClass();
            return Boxing.boxBoolean((ongoingCallModel instanceof OngoingCallModel.InCall) && !((OngoingCallModel.InCall) ongoingCallModel).isAppVisible && !z2 && z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$isStatusBarRequiredForOngoingCall$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16521 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C16521(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            C16521 c16521 = OngoingCallStatusBarInteractor.this.new C16521((Continuation) obj4);
            c16521.L$0 = (OngoingCallModel) obj;
            c16521.Z$0 = zBooleanValue;
            c16521.Z$1 = zBooleanValue2;
            return c16521.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = OngoingCallStatusBarInteractor.this;
            Companion companion = OngoingCallStatusBarInteractor.Companion;
            ongoingCallStatusBarInteractor.getClass();
            return Boxing.boxBoolean((!(ongoingCallModel instanceof OngoingCallModel.InCall) || ((OngoingCallModel.InCall) ongoingCallModel).isAppVisible || z) ? false : true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16531 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C05041 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ OngoingCallStatusBarInteractor this$0;

            public /* synthetic */ C05041(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0._isChipSwipedAway.setValue(Boxing.boxBoolean(false));
                        break;
                    case 1:
                        this.this$0.setStatusBarRequiredForOngoingCall(((Boolean) obj).booleanValue());
                        break;
                    default:
                        OngoingCallStatusBarInteractor.access$updateGestureListening(this.this$0, ((Boolean) obj).booleanValue());
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public C16531(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OngoingCallStatusBarInteractor.this.new C16531(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow ongoingCallState = OngoingCallStatusBarInteractor.this.ongoingCallInteractor.getOngoingCallState();
                OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = OngoingCallStatusBarInteractor.this;
                C05041 c05041 = new C05041(0);
                c05041.this$0 = ongoingCallStatusBarInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                OngoingCallStatusBarInteractor$start$1$invokeSuspend$$inlined$filterIsInstance$1$2 ongoingCallStatusBarInteractor$start$1$invokeSuspend$$inlined$filterIsInstance$1$2 = new OngoingCallStatusBarInteractor$start$1$invokeSuspend$$inlined$filterIsInstance$1$2();
                ongoingCallStatusBarInteractor$start$1$invokeSuspend$$inlined$filterIsInstance$1$2.$this_unsafeFlow = c05041;
                VarHandle.storeStoreFence();
                Object objCollect = ongoingCallState.collect(ongoingCallStatusBarInteractor$start$1$invokeSuspend$$inlined$filterIsInstance$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$start$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OngoingCallStatusBarInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowIsStatusBarRequiredForOngoingCall = OngoingCallStatusBarInteractor.this.isStatusBarRequiredForOngoingCall();
                OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = OngoingCallStatusBarInteractor.this;
                C16531.C05041 c05041 = new C16531.C05041(i2);
                c05041.this$0 = ongoingCallStatusBarInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsStatusBarRequiredForOngoingCall.collect(c05041, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor$start$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OngoingCallStatusBarInteractor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowIsGestureListeningEnabled = OngoingCallStatusBarInteractor.this.isGestureListeningEnabled();
                OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = OngoingCallStatusBarInteractor.this;
                C16531.C05041 c05041 = new C16531.C05041(2);
                c05041.this$0 = ongoingCallStatusBarInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsGestureListeningEnabled.collect(c05041, this) == coroutine_suspended) {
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

    public OngoingCallStatusBarInteractor(int i, CoroutineScope coroutineScope, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarWindowControllerStore statusBarWindowControllerStore, SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler, OngoingCallInteractor ongoingCallInteractor, KeyguardInteractor keyguardInteractor, LogBuffer logBuffer, CoroutineContext coroutineContext) {
        this.displayId = i;
        this.scope = coroutineScope;
        this.statusBarModeRepository = statusBarModePerDisplayRepository;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.swipeStatusBarAwayGestureHandler = swipeStatusBarAwayGestureHandler;
        this.ongoingCallInteractor = ongoingCallInteractor;
        this.logBuffer = logBuffer;
        this.mainCoroutineContext = coroutineContext;
        this.logger = new Logger(logBuffer, TAG);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isChipSwipedAway = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.isChipSwipedAway = stateFlowAsStateFlow;
        this.isStatusBarRequiredForOngoingCall = FlowKt.combine(ongoingCallInteractor.getOngoingCallState(), stateFlowAsStateFlow, keyguardInteractor.isDreamingWithOverlay(), new C16521(null));
        this.isGestureListeningEnabled = FlowKt.combine(ongoingCallInteractor.getOngoingCallState(), statusBarModePerDisplayRepository.isInFullscreenMode(), stateFlowAsStateFlow, new AnonymousClass1(null));
    }

    public static final void access$updateGestureListening(OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor, boolean z) {
        SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler = ongoingCallStatusBarInteractor.swipeStatusBarAwayGestureHandler;
        if (!z) {
            swipeStatusBarAwayGestureHandler.removeOnGestureDetectedCallback(TAG);
            return;
        }
        String str = TAG;
        OngoingCallStatusBarInteractor$$ExternalSyntheticLambda0 ongoingCallStatusBarInteractor$$ExternalSyntheticLambda0 = new OngoingCallStatusBarInteractor$$ExternalSyntheticLambda0();
        ongoingCallStatusBarInteractor$$ExternalSyntheticLambda0.f$0 = ongoingCallStatusBarInteractor;
        VarHandle.storeStoreFence();
        swipeStatusBarAwayGestureHandler.addOnGestureDetectedCallback(str, ongoingCallStatusBarInteractor$$ExternalSyntheticLambda0);
    }

    public static /* synthetic */ void isGestureListeningEnabled$annotations() {
    }

    public static /* synthetic */ void isStatusBarRequiredForOngoingCall$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarRequiredForOngoingCall(boolean z) {
        this.statusBarModeRepository.setOngoingProcessRequiresStatusBarVisible(z);
        StatusBarWindowControllerStore statusBarWindowControllerStore = this.statusBarWindowControllerStore;
        int i = this.displayId;
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) statusBarWindowControllerStore.forDisplay(i);
        if (statusBarWindowController != null) {
            ((StatusBarWindowControllerImpl) statusBarWindowController).setOngoingProcessRequiresStatusBarVisible(z, ActionsConstraints$$ExternalSyntheticOutline0.m(i, "OngoingCallStatusBarInteractor[displayId=", "]"));
        }
    }

    public final StateFlow isChipSwipedAway() {
        return this.isChipSwipedAway;
    }

    public final Flow isGestureListeningEnabled() {
        return this.isGestureListeningEnabled;
    }

    public final Flow isStatusBarRequiredForOngoingCall() {
        return this.isStatusBarRequiredForOngoingCall;
    }

    public final void onStatusBarSwiped() {
        Logger.d$default(this.logger, "Status bar chip swiped away", null, 2, null);
        this._isChipSwipedAway.setValue(Boolean.TRUE);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void start() {
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new C16531(null), 2);
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new AnonymousClass2(null), 2);
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new AnonymousClass3(null), 2);
    }
}
