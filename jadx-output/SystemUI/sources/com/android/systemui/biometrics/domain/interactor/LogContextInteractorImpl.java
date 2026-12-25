package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.IBiometricContextListener;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogContextInteractorImpl implements LogContextInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ContextRepositoryImpl";
    private final CoroutineScope applicationScope;
    private final Lazy displayState$delegate;
    private final Flow foldState;
    private final Flow isAod;
    private final Flow isAwake;
    private final Flow isHardwareIgnoringTouches;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IBiometricContextListener $listener;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$1, reason: invalid class name and collision with other inner class name */
        final class C00861 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00861(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00861 c00861 = new C00861(this.$listener, continuation);
                c00861.I$0 = ((Number) obj).intValue();
                return c00861;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00861) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onFoldChanged(i);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
                anonymousClass2.L$0 = (Throwable) obj2;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Log.w(LogContextInteractorImpl.TAG, "failed to notify new fold state", th);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$3, reason: invalid class name */
        /* loaded from: classes.dex */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$listener, continuation);
                anonymousClass3.I$0 = ((Number) obj).intValue();
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onDisplayStateChanged(i);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
                anonymousClass4.L$0 = (Throwable) obj2;
                return anonymousClass4.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Log.w(LogContextInteractorImpl.TAG, "failed to notify new display state", th);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$listener, continuation);
                anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass5;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass5) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onHardwareIgnoreTouchesChanged(z);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(3, (Continuation) obj3);
                anonymousClass6.L$0 = (Throwable) obj2;
                return anonymousClass6.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Log.w(LogContextInteractorImpl.TAG, "failed to notify new set ignore state", th);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$7, reason: invalid class name */
        public final class AnonymousClass7 implements IBinder.DeathRecipient {
            public /* synthetic */ CoroutineScope $$this$launch;

            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                CoroutineScopeKt.cancel(this.$$this$launch, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
            super(2, continuation);
            this.$listener = iBiometricContextListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = LogContextInteractorImpl.this.new AnonymousClass1(this.$listener, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RemoteException {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FlowKt.launchIn(FlowKt.m11148catch(FlowKt.onEach(LogContextInteractorImpl.this.getFoldState(), new C00861(this.$listener, null)), new AnonymousClass2(3, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.m11148catch(FlowKt.onEach(FlowKt.distinctUntilChanged(LogContextInteractorImpl.this.getDisplayState()), new AnonymousClass3(this.$listener, null)), new AnonymousClass4(3, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.m11148catch(FlowKt.onEach(FlowKt.distinctUntilChanged(LogContextInteractorImpl.this.isHardwareIgnoringTouches()), new AnonymousClass5(this.$listener, null)), new AnonymousClass6(3, null)), coroutineScope);
            IBinder iBinderAsBinder = this.$listener.asBinder();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.$$this$launch = coroutineScope;
            VarHandle.storeStoreFence();
            iBinderAsBinder.linkToDeath(anonymousClass7, 0);
            return Unit.INSTANCE;
        }
    }

    public LogContextInteractorImpl(CoroutineScope coroutineScope, DeviceStateRepository deviceStateRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, dagger.Lazy lazy) {
        this.applicationScope = coroutineScope;
        LogContextInteractorImpl$$ExternalSyntheticLambda0 logContextInteractorImpl$$ExternalSyntheticLambda0 = new LogContextInteractorImpl$$ExternalSyntheticLambda0();
        logContextInteractorImpl$$ExternalSyntheticLambda0.f$1 = keyguardTransitionInteractor;
        logContextInteractorImpl$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        this.displayState$delegate = LazyKt__LazyJVMKt.lazy(logContextInteractorImpl$$ExternalSyntheticLambda0);
        StateFlow shouldHandleTouches = udfpsOverlayInteractor.getShouldHandleTouches();
        LogContextInteractorImpl$special$$inlined$map$1 logContextInteractorImpl$special$$inlined$map$1 = new LogContextInteractorImpl$special$$inlined$map$1(0);
        logContextInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = shouldHandleTouches;
        VarHandle.storeStoreFence();
        this.isHardwareIgnoringTouches = logContextInteractorImpl$special$$inlined$map$1;
        Flow displayState = getDisplayState();
        LogContextInteractorImpl$special$$inlined$map$2 logContextInteractorImpl$special$$inlined$map$2 = new LogContextInteractorImpl$special$$inlined$map$2(0);
        logContextInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = displayState;
        VarHandle.storeStoreFence();
        this.isAod = FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$2);
        Flow displayState2 = getDisplayState();
        LogContextInteractorImpl$special$$inlined$map$2 logContextInteractorImpl$special$$inlined$map$22 = new LogContextInteractorImpl$special$$inlined$map$2(1);
        logContextInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = displayState2;
        VarHandle.storeStoreFence();
        this.isAwake = FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$22);
        StateFlow state = deviceStateRepository.getState();
        LogContextInteractorImpl$special$$inlined$map$1 logContextInteractorImpl$special$$inlined$map$12 = new LogContextInteractorImpl$special$$inlined$map$1(1);
        logContextInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = state;
        VarHandle.storeStoreFence();
        this.foldState = FlowKt.shareIn(FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$12), coroutineScope, SharingStarted.Companion.getEagerly(), 1);
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Job addBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(iBiometricContextListener, null), 7);
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Flow getDisplayState() {
        return (Flow) this.displayState$delegate.getValue();
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Flow getFoldState() {
        return this.foldState;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Flow isAod() {
        return this.isAod;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Flow isAwake() {
        return this.isAwake;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.LogContextInteractor
    public Flow isHardwareIgnoringTouches() {
        return this.isHardwareIgnoringTouches;
    }
}
