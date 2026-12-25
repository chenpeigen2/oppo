package com.android.systemui.securelockdevice.ui.viewmodel;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor;
import com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SecureLockDeviceBiometricAuthContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final String TAG = "SecureLockDeviceBiometricAuthContentViewModel";
    private final MutableStateFlow _canTryAgainNow;
    private final MutableStateFlow _isAuthenticated;
    private final MutableStateFlow _isAuthenticating;
    private final MutableStateFlow _isReadyToDismissBiometricAuth;
    private final MutableStateFlow _showingError;
    private final MutableState actionButton$delegate;
    private final BouncerActionButtonInteractor actionButtonInteractor;
    public long activationTime;
    private final BouncerHapticPlayer bouncerHapticPlayer;
    private final Flow canTryAgainNow;
    private final SystemUIDeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private Job displayErrorJob;
    public final long displayErrorLength;
    private final StateFlow enrolledStrongBiometrics;
    private final Flow faceErrorMessage;
    private final Flow faceFailureMessage;
    private final Flow faceHelpMessage;
    private final Flow faceSuccessStatus;
    private final Flow fingerprintErrorMessage;
    private final Flow fingerprintFailureMessage;
    private final Flow fingerprintHelpMessage;
    private final Flow fingerprintSuccessStatus;
    private final Lazy iconViewModel$delegate;
    private final InteractionJankMonitor interactionJankMonitor;
    private final Flow isAuthenticated;
    private final Flow isAuthenticating;
    private final State isAuthenticationComplete$delegate;
    private final State isReadyToDismissBiometricAuth$delegate;
    private final Flow isRetrySupported;
    private final StateFlow isSecureLockDeviceEnabled;
    private final MutableState isVisible$delegate;
    private final MutableState lastAnimatedFaceAuthSuccessTime$delegate;
    private final StateFlow requiresStrongBiometricAuthForSecureLockDevice;
    private final SecureLockDeviceInteractor secureLockDeviceInteractor;
    private final ReadOnlyProperty shouldListenForBiometricAuth$delegate;
    private final Flow showingError;
    private final AlternateBouncerUdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SecureLockDeviceBiometricAuthContentViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SecureLockDeviceBiometricAuthContentViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04171 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                public /* synthetic */ C04171(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            WithPrev withPrev = (WithPrev) obj;
                            boolean zBooleanValue = ((Boolean) withPrev.previousValue).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) withPrev.newValue).booleanValue();
                            if (!zBooleanValue && zBooleanValue2) {
                                this.this$0.secureLockDeviceInteractor.onBiometricAuthRequested();
                            }
                            break;
                        case 1:
                            SecureLockDeviceBouncerActionButtonModel secureLockDeviceBouncerActionButtonModel = (SecureLockDeviceBouncerActionButtonModel) obj;
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            if (!(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.ConfirmStrongBiometricAuthButtonModel) && !(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.TryAgainButtonModel)) {
                                secureLockDeviceBouncerActionButtonModel = null;
                            }
                            secureLockDeviceBiometricAuthContentViewModel.setActionButton(secureLockDeviceBouncerActionButtonModel);
                            break;
                        case 2:
                            this.this$0.secureLockDeviceInteractor.onBiometricAuthenticatedStateUpdated((PromptAuthState) obj);
                            break;
                        case 3:
                            this.this$0.secureLockDeviceInteractor.onRetryAvailableChanged(((Boolean) obj).booleanValue());
                            break;
                        case 4:
                            this.this$0.secureLockDeviceInteractor.onShowingError(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ((Boolean) obj).getClass();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = this.this$0;
                            secureLockDeviceBiometricAuthContentViewModel2.secureLockDeviceInteractor.onReadyToDismissBiometricAuth();
                            secureLockDeviceBiometricAuthContentViewModel2.setVisible(false);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Flow flowPairwise = FlowKt.pairwise(this.this$0.requiresStrongBiometricAuthForSecureLockDevice, Boxing.boxBoolean(false));
                    SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                    C04171 c04171 = new C04171(0);
                    c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowPairwise.collect(c04171, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C04182 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C04191 extends SuspendLambda implements Function2 {
                    int I$0;
                    int I$1;
                    int I$2;
                    private /* synthetic */ Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04191(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C04191 c04191 = new C04191(this.this$0, continuation);
                        c04191.L$0 = obj;
                        return c04191;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04191) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            BiometricAuthIconViewModel iconViewModel = this.this$0.getIconViewModel();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$2 = SpillingKt.nullOutSpilledVariable("iconViewModel");
                            this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.label = 1;
                            if (iconViewModel.activate(this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$2, reason: invalid class name and collision with other inner class name */
                final class C04202 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04202(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04202(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04202) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow secureLockDeviceActionButton = this.this$0.actionButtonInteractor.getSecureLockDeviceActionButton();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            AnonymousClass1.C04171 c04171 = new AnonymousClass1.C04171(i2);
                            c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (secureLockDeviceActionButton.collect(c04171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$3, reason: invalid class name */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.this$0, continuation);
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
                            Flow flowIsAuthenticated = this.this$0.isAuthenticated();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            AnonymousClass1.C04171 c04171 = new AnonymousClass1.C04171(2);
                            c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowIsAuthenticated.collect(c04171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$4, reason: invalid class name */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow canTryAgainNow = this.this$0.getCanTryAgainNow();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            AnonymousClass1.C04171 c04171 = new AnonymousClass1.C04171(3);
                            c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (canTryAgainNow.collect(c04171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$5, reason: invalid class name */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow showingError = this.this$0.getShowingError();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            AnonymousClass1.C04171 c04171 = new AnonymousClass1.C04171(4);
                            c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (showingError.collect(c04171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6, reason: invalid class name */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.this$0._isReadyToDismissBiometricAuth;
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            AnonymousClass1.C04171 c04171 = new AnonymousClass1.C04171(5);
                            c04171.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2 secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2 = new SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2();
                            secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c04171;
                            VarHandle.storeStoreFence();
                            Object objCollect = mutableStateFlow.collect(secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2, this);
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(CoroutineScope coroutineScope, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$$this$launch = coroutineScope;
                    this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    if (z) {
                        BuildersKt.launch$default(this.$$this$launch, null, null, new C04191(this.this$0, null), 3);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                        Companion companion = SecureLockDeviceBiometricAuthContentViewModel.Companion;
                        secureLockDeviceBiometricAuthContentViewModel.showAuthenticating(false);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = this.this$0;
                        CoroutineScope coroutineScope = this.$$this$launch;
                        secureLockDeviceBiometricAuthContentViewModel2.getClass();
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$1(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$2(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$4(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel3 = this.this$0;
                        CoroutineScope coroutineScope2 = this.$$this$launch;
                        secureLockDeviceBiometricAuthContentViewModel3.getClass();
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$1(secureLockDeviceBiometricAuthContentViewModel3, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$2(secureLockDeviceBiometricAuthContentViewModel3, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$3(secureLockDeviceBiometricAuthContentViewModel3, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4(secureLockDeviceBiometricAuthContentViewModel3, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new C04202(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass3(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass4(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass5(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass6(this.this$0, null), 3);
                    } else {
                        this.this$0._isAuthenticating.setValue(Boxing.boxBoolean(false));
                        this.this$0._showingError.setValue(Boxing.boxBoolean(false));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04182(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04182 c04182 = new C04182(this.this$0, continuation);
                c04182.L$0 = obj;
                return c04182;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04182) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsBiometricAuthVisible = this.this$0.secureLockDeviceInteractor.isBiometricAuthVisible();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.this$0, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.FlowKt.collectLatest(stateFlowIsBiometricAuthVisible, anonymousClass1, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SecureLockDeviceBiometricAuthContentViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel.this, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C04182(SecureLockDeviceBiometricAuthContentViewModel.this, null), 3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onConfirmButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    final class C15811 extends SuspendLambda implements Function1 {
        int label;

        public C15811(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return SecureLockDeviceBiometricAuthContentViewModel.this.new C15811(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C15811) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
                this.label = 1;
                Companion companion = SecureLockDeviceBiometricAuthContentViewModel.Companion;
                secureLockDeviceBiometricAuthContentViewModel.getClass();
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(secureLockDeviceBiometricAuthContentViewModel, null), this);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showAuthenticated$2, reason: invalid class name and case insensitive filesystem */
    final class C15822 extends SuspendLambda implements Function2 {
        final /* synthetic */ BiometricModality $modality;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15822(BiometricModality biometricModality, Continuation continuation) {
            super(2, continuation);
            this.$modality = biometricModality;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecureLockDeviceBiometricAuthContentViewModel.this.new C15822(this.$modality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15822) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticating.setValue(Boxing.boxBoolean(false));
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
            BiometricModality biometricModality = this.$modality;
            secureLockDeviceBiometricAuthContentViewModel.getClass();
            boolean z = biometricModality == BiometricModality.Face;
            SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated.setValue(new PromptAuthState(true, this.$modality, z, 8));
            if (!z) {
                SecureLockDeviceBiometricAuthContentViewModel.this.secureLockDeviceInteractor.suppressBouncerMessages();
                SecureLockDeviceBiometricAuthContentViewModel.this.bouncerHapticPlayer.playAuthenticationFeedback(true);
            }
            SecureLockDeviceBiometricAuthContentViewModel.this._showingError.setValue(Boxing.boxBoolean(false));
            Job job = SecureLockDeviceBiometricAuthContentViewModel.this.displayErrorJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            SecureLockDeviceBiometricAuthContentViewModel.this.displayErrorJob = null;
            if (z) {
                SecureLockDeviceBiometricAuthContentViewModel.this.showHelp();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showTemporaryError$2, reason: invalid class name and case insensitive filesystem */
    final class C15832 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $authenticateAfterError;
        final /* synthetic */ boolean $clearError;
        final /* synthetic */ BiometricModality $failedModality;
        final /* synthetic */ boolean $hapticFeedback;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showTemporaryError$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $authenticateAfterError;
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, boolean z, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                this.$authenticateAfterError = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$authenticateAfterError, continuation);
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
                    long j = this.this$0.displayErrorLength;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                boolean z = this.$authenticateAfterError;
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                if (z) {
                    Companion companion = SecureLockDeviceBiometricAuthContentViewModel.Companion;
                    secureLockDeviceBiometricAuthContentViewModel.showAuthenticating(false);
                } else {
                    secureLockDeviceBiometricAuthContentViewModel.showHelp();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15832(BiometricModality biometricModality, boolean z, boolean z2, boolean z3, Continuation continuation) {
            super(2, continuation);
            this.$failedModality = biometricModality;
            this.$hapticFeedback = z;
            this.$clearError = z2;
            this.$authenticateAfterError = z3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15832 c15832 = SecureLockDeviceBiometricAuthContentViewModel.this.new C15832(this.$failedModality, this.$hapticFeedback, this.$clearError, this.$authenticateAfterError, continuation);
            c15832.L$0 = obj;
            return c15832;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15832) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (((PromptAuthState) SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated.getValue()).isAuthenticated) {
                return Unit.INSTANCE;
            }
            MutableStateFlow mutableStateFlow = SecureLockDeviceBiometricAuthContentViewModel.this._canTryAgainNow;
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
            BiometricModality biometricModality = this.$failedModality;
            secureLockDeviceBiometricAuthContentViewModel.getClass();
            mutableStateFlow.setValue(Boxing.boxBoolean(biometricModality == BiometricModality.Face));
            SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticating.setValue(Boxing.boxBoolean(false));
            SecureLockDeviceBiometricAuthContentViewModel.this._showingError.setValue(Boxing.boxBoolean(true));
            SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
            if (this.$hapticFeedback) {
                SecureLockDeviceBiometricAuthContentViewModel.this.bouncerHapticPlayer.playAuthenticationFeedback(false);
            }
            Job job = SecureLockDeviceBiometricAuthContentViewModel.this.displayErrorJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            if (this.$clearError) {
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = SecureLockDeviceBiometricAuthContentViewModel.this;
                secureLockDeviceBiometricAuthContentViewModel2.displayErrorJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(secureLockDeviceBiometricAuthContentViewModel2, this.$authenticateAfterError, null), 3);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SecureLockDeviceBiometricAuthContentViewModel.class, "shouldListenForBiometricAuth", "getShouldListenForBiometricAuth()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public SecureLockDeviceBiometricAuthContentViewModel(AccessibilityManager accessibilityManager, BouncerActionButtonInteractor bouncerActionButtonInteractor, BiometricAuthIconViewModel.Factory factory, BiometricMessageInteractor biometricMessageInteractor, BouncerHapticPlayer bouncerHapticPlayer, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, AlternateBouncerUdfpsAccessibilityOverlayViewModel alternateBouncerUdfpsAccessibilityOverlayViewModel, InteractionJankMonitor interactionJankMonitor) {
        super(2, null, true);
        this.actionButtonInteractor = bouncerActionButtonInteractor;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        this.deviceEntryFaceAuthInteractor = systemUIDeviceEntryFaceAuthInteractor;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
        this.udfpsAccessibilityOverlayViewModel = alternateBouncerUdfpsAccessibilityOverlayViewModel;
        this.interactionJankMonitor = interactionJankMonitor;
        this.isSecureLockDeviceEnabled = secureLockDeviceInteractor.isSecureLockDeviceEnabled();
        Flow shouldListenForBiometricAuth = secureLockDeviceInteractor.getShouldListenForBiometricAuth();
        Boolean bool = Boolean.FALSE;
        this.shouldListenForBiometricAuth$delegate = hydratedStateOf(shouldListenForBiometricAuth, (Flow) bool).provideDelegate(this, $$delegatedProperties[0]);
        StateFlow enrolledStrongBiometricModalities = secureLockDeviceInteractor.getEnrolledStrongBiometricModalities();
        this.enrolledStrongBiometrics = enrolledStrongBiometricModalities;
        this.requiresStrongBiometricAuthForSecureLockDevice = secureLockDeviceInteractor.getRequiresStrongBiometricAuthForSecureLockDevice();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isAuthenticating = MutableStateFlow;
        this.isAuthenticating = kotlinx.coroutines.flow.FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._showingError = MutableStateFlow2;
        this.showingError = kotlinx.coroutines.flow.FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(new PromptAuthState(false, (BiometricModality) null, false, 14));
        this._isAuthenticated = MutableStateFlow3;
        StateFlow stateFlowAsStateFlow = kotlinx.coroutines.flow.FlowKt.asStateFlow(MutableStateFlow3);
        this.isAuthenticated = stateFlowAsStateFlow;
        SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 = new SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1(0);
        secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowAsStateFlow;
        VarHandle.storeStoreFence();
        this.isAuthenticationComplete$delegate = hydratedStateOf(secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1, "isAuthenticationComplete", bool);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isReadyToDismissBiometricAuth = MutableStateFlow4;
        this.isReadyToDismissBiometricAuth$delegate = hydratedStateOf(MutableStateFlow4, "isReadyToDismissBiometricAuth", bool);
        this.isVisible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        SecureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0 secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0 = new SecureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0();
        secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0.f$0 = factory;
        secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.iconViewModel$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0);
        SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12 = new SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1(1);
        secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = enrolledStrongBiometricModalities;
        VarHandle.storeStoreFence();
        this.isRetrySupported = secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._canTryAgainNow = MutableStateFlow5;
        this.canTryAgainNow = kotlinx.coroutines.flow.FlowKt.combine(MutableStateFlow5, stateFlowAsStateFlow, secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12, new SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1(4, null));
        this.actionButton$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.faceHelpMessage = biometricMessageInteractor.getFaceHelpMessage();
        this.faceErrorMessage = biometricMessageInteractor.getFaceErrorMessage();
        this.faceFailureMessage = biometricMessageInteractor.getFaceFailureMessage();
        this.fingerprintHelpMessage = biometricMessageInteractor.getFingerprintHelpMessage();
        this.fingerprintErrorMessage = biometricMessageInteractor.getFingerprintErrorMessage();
        this.fingerprintFailureMessage = biometricMessageInteractor.getFingerprintFailMessage();
        this.fingerprintSuccessStatus = deviceEntryFingerprintAuthInteractor.getFingerprintSuccess();
        this.faceSuccessStatus = systemUIDeviceEntryFaceAuthInteractor.getFaceSuccess();
        this.lastAnimatedFaceAuthSuccessTime$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.displayErrorLength = accessibilityManager.getRecommendedTimeoutMillis(2000, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$hasFingerprint(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1
            if (r0 == 0) goto L16
            r0 = r5
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1 r0 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1 r0 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r5)
            goto L41
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.StateFlow r4 = r4.enrolledStrongBiometrics
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            com.android.systemui.biometrics.shared.model.BiometricModalities r5 = (com.android.systemui.biometrics.shared.model.BiometricModalities) r5
            boolean r4 = r5.getHasFingerprint()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.access$hasFingerprint(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final Long getLastAnimatedFaceAuthSuccessTime() {
        return (Long) this.lastAnimatedFaceAuthSuccessTime$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActionButton(SecureLockDeviceBouncerActionButtonModel secureLockDeviceBouncerActionButtonModel) {
        this.actionButton$delegate.setValue(secureLockDeviceBouncerActionButtonModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLastAnimatedFaceAuthSuccessTime(Long l) {
        this.lastAnimatedFaceAuthSuccessTime$delegate.setValue(l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisible(boolean z) {
        this.isVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public static /* synthetic */ Object showTemporaryError$default(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, boolean z, BiometricModality biometricModality, SuspendLambda suspendLambda, int i) {
        boolean z2 = (i & 2) != 0;
        if ((i & 4) != 0) {
            biometricModality = BiometricModality.None;
        }
        return secureLockDeviceBiometricAuthContentViewModel.showTemporaryError(z, z2, biometricModality, true, suspendLambda);
    }

    public final SecureLockDeviceBouncerActionButtonModel getActionButton() {
        return (SecureLockDeviceBouncerActionButtonModel) this.actionButton$delegate.getValue();
    }

    public final Flow getCanTryAgainNow() {
        return this.canTryAgainNow;
    }

    public final StateFlow getEnrolledStrongBiometrics() {
        return this.enrolledStrongBiometrics;
    }

    public final BiometricAuthIconViewModel getIconViewModel() {
        return (BiometricAuthIconViewModel) this.iconViewModel$delegate.getValue();
    }

    public final InteractionJankMonitor getInteractionJankMonitor() {
        return this.interactionJankMonitor;
    }

    public final boolean getShouldListenForBiometricAuth() {
        return ((Boolean) this.shouldListenForBiometricAuth$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final Flow getShowingError() {
        return this.showingError;
    }

    public final AlternateBouncerUdfpsAccessibilityOverlayViewModel getUdfpsAccessibilityOverlayViewModel() {
        return this.udfpsAccessibilityOverlayViewModel;
    }

    public final Flow isAuthenticated() {
        return this.isAuthenticated;
    }

    public final Flow isAuthenticating() {
        return this.isAuthenticating;
    }

    public final boolean isReadyToDismissBiometricAuth() {
        return ((Boolean) this.isReadyToDismissBiometricAuth$delegate.getValue()).booleanValue();
    }

    public final StateFlow isSecureLockDeviceEnabled() {
        return this.isSecureLockDeviceEnabled;
    }

    public final boolean isVisible() {
        return ((Boolean) this.isVisible$delegate.getValue()).booleanValue();
    }

    public final void onActionButtonClicked(SecureLockDeviceBouncerActionButtonModel secureLockDeviceBouncerActionButtonModel) {
        if (secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.ConfirmStrongBiometricAuthButtonModel) {
            onConfirmButtonClicked();
        } else if (!(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.TryAgainButtonModel)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else {
            this.secureLockDeviceInteractor.onUserRequestedRetry();
            showAuthenticating(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1 r0 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1 r0 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            long r5 = android.os.SystemClock.elapsedRealtime()
            r7.activationTime = r5
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2 r8 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2
            r8.<init>(r3)
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r8, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onConfirmButtonClicked() {
        m6055enqueueOnActivatedScopehmvVkQg(new C15811(null));
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        Job job = this.displayErrorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.displayErrorJob = null;
        if (((Boolean) this.secureLockDeviceInteractor.isBiometricAuthVisible().getValue()).booleanValue()) {
            this.secureLockDeviceInteractor.onBiometricAuthUiHidden();
        }
        setVisible(false);
        return Unit.INSTANCE;
    }

    public final void onDisappearAnimationFinished() {
        this.secureLockDeviceInteractor.onDisappearAnimationFinished();
    }

    public final void onIconAnimationFinished() {
        if (getIconViewModel().isPendingConfirmationState()) {
            if (getLastAnimatedFaceAuthSuccessTime() != null) {
                this.secureLockDeviceInteractor.setLastProcessedFaceAuthSuccessTime(getLastAnimatedFaceAuthSuccessTime());
            }
        } else if (((Boolean) this.isAuthenticationComplete$delegate.getValue()).booleanValue()) {
            this._isReadyToDismissBiometricAuth.setValue(Boolean.TRUE);
        }
    }

    public final Object showAuthenticated(BiometricModality biometricModality, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15822(biometricModality, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void showAuthenticating(boolean z) {
        this._isAuthenticating.setValue(Boolean.TRUE);
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.deviceEntryFaceAuthInteractor;
        systemUIDeviceEntryFaceAuthInteractor.getClass();
        systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD, false);
        this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
        if (z) {
            this._canTryAgainNow.setValue(Boolean.FALSE);
        }
        this._showingError.setValue(Boolean.FALSE);
        Job job = this.displayErrorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.displayErrorJob = null;
    }

    public final void showHelp() {
        if (!((PromptAuthState) this._isAuthenticated.getValue()).isAuthenticated) {
            this._isAuthenticating.setValue(Boolean.FALSE);
            this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
        }
        this._showingError.setValue(Boolean.FALSE);
        Job job = this.displayErrorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.displayErrorJob = null;
    }

    public final Object showTemporaryError(boolean z, boolean z2, BiometricModality biometricModality, boolean z3, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15832(biometricModality, z2, z3, z, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void startAppearAnimation() {
        setVisible(true);
    }
}
