package com.android.systemui.bouncer.ui.viewmodel;

import android.content.Context;
import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.PinShapeAdapter;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.lifecycle.Hydrator;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinBouncerViewModel extends AuthMethodBouncerViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(PinBouncerViewModel.class, "enteredPinLength", "getEnteredPinLength()I", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, PinBouncerViewModel.class, "backspaceButtonAppearance", "getBackspaceButtonAppearance()Lcom/android/systemui/bouncer/ui/viewmodel/ActionButtonAppearance;", 0)};
    private final MutableStateFlow _confirmButtonAppearance;
    private final MutableStateFlow _hintedPinLength;
    private final MutableStateFlow _isDigitButtonAnimationEnabled;
    private final MutableStateFlow _isFocusRequested;
    private final MutableStateFlow _isFocused;
    private final MutableStateFlow _readyToTryAuthenticate;
    private final AuthenticationMethodModel authenticationMethod;
    private final ReadOnlyProperty backspaceButtonAppearance$delegate;
    private final StateFlow confirmButtonAppearance;
    private final ReadOnlyProperty enteredPinLength$delegate;
    private final StateFlow errorDialogMessage;
    private final StateFlow hintedPinLength;
    private final StateFlow isDigitButtonAnimationEnabled;
    private final StateFlow isFocusRequested;
    private final StateFlow isLockedEsim;
    private final Flow isPinDisplayBorderVisible;
    public final boolean isSimAreaVisible;
    private final MutableStateFlow isSimUnlockingDialogVisible;
    public final int lockoutMessageId;
    private final MutableStateFlow mutablePinInput;
    private final Function0 onIntentionalUserInput;
    private final StateFlow pinInput;
    private final PinShapeAdapter pinShapes;
    private final Channel requests;
    private final SimBouncerInteractor simBouncerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PinBouncerViewModel create(StateFlow stateFlow, Function0 function0, AuthenticationMethodModel authenticationMethodModel, BouncerHapticPlayer bouncerHapticPlayer);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnAuthenticateButtonClickedForSim implements Request {
        public static final OnAuthenticateButtonClickedForSim INSTANCE = new OnAuthenticateButtonClickedForSim();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof OnAuthenticateButtonClickedForSim);
        }

        public final int hashCode() {
            return 1881040527;
        }

        public String toString() {
            return "OnAuthenticateButtonClickedForSim";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnErrorDialogDismissed implements Request {
        public static final OnErrorDialogDismissed INSTANCE = new OnErrorDialogDismissed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof OnErrorDialogDismissed);
        }

        public final int hashCode() {
            return 533298264;
        }

        public String toString() {
            return "OnErrorDialogDismissed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Request {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$1, reason: invalid class name */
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
            return PinBouncerViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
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
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    this.label = 1;
                    if (PinBouncerViewModel.super.onActivated(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ PinBouncerViewModel this$0;

                /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.Request r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel r0 = r5.this$0
                        boolean r1 = r7 instanceof com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1$emit$1
                        if (r1 == 0) goto L15
                        r1 = r7
                        com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1$emit$1 r1 = (com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1$emit$1) r1
                        int r2 = r1.label
                        r3 = -2147483648(0xffffffff80000000, float:-0.0)
                        r4 = r2 & r3
                        if (r4 == 0) goto L15
                        int r2 = r2 - r3
                        r1.label = r2
                        goto L1a
                    L15:
                        com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1$emit$1 r1 = new com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$3$1$emit$1
                        r1.<init>(r5, r7)
                    L1a:
                        java.lang.Object r5 = r1.result
                        java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r1.label
                        r3 = 0
                        r4 = 1
                        if (r2 == 0) goto L36
                        if (r2 != r4) goto L30
                        java.lang.Object r6 = r1.L$0
                        com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$Request r6 = (com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.Request) r6
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L6b
                    L30:
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                        return r3
                    L36:
                        kotlin.ResultKt.throwOnFailure(r5)
                        boolean r5 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.OnErrorDialogDismissed
                        if (r5 == 0) goto L45
                        com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor r5 = com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.access$getSimBouncerInteractor$p(r0)
                        r5.onErrorDialogDismissed()
                        goto L7a
                    L45:
                        boolean r5 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.OnAuthenticateButtonClickedForSim
                        if (r5 == 0) goto L7d
                        kotlinx.coroutines.flow.MutableStateFlow r5 = r0.isSimUnlockingDialogVisible()
                        java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                        r5.setValue(r2)
                        com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor r5 = com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.access$getSimBouncerInteractor$p(r0)
                        java.util.List r2 = r0.getInput()
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                        r1.L$0 = r6
                        r1.label = r4
                        java.lang.Object r5 = r5.verifySim(r2, r1)
                        if (r5 != r7) goto L6b
                        return r7
                    L6b:
                        kotlinx.coroutines.flow.MutableStateFlow r5 = r0.isSimUnlockingDialogVisible()
                        r6 = 0
                        java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                        r5.setValue(r6)
                        r0.clearInput()
                    L7a:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    L7d:
                        kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.AnonymousClass2.AnonymousClass3.AnonymousClass1.emit(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$Request, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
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
                    Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.requests);
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowReceiveAsFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$4$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ PinBouncerViewModel this$0;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Number) obj).intValue();
                            PinBouncerViewModel.access$onResetSimFlow(this.this$0);
                            break;
                        case 1:
                            this.this$0._hintedPinLength.setValue((Integer) obj);
                            break;
                        case 2:
                            this.this$0.get_readyToTryAuthenticate().setValue(Boxing.boxBoolean(!((PinInputViewModel) obj).isEmpty()));
                            break;
                        case 3:
                            this.this$0._confirmButtonAppearance.setValue((ActionButtonAppearance) obj);
                            break;
                        case 4:
                            this.this$0._isDigitButtonAnimationEnabled.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                        default:
                            this.this$0._isFocusRequested.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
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
                    StateFlow subId = this.this$0.simBouncerInteractor.getSubId();
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (subId.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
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
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    Flow flowFlowOf = pinBouncerViewModel.isSimAreaVisible ? FlowKt.flowOf((Object) null) : pinBouncerViewModel.getInteractor().getHintedPinLength();
                    PinBouncerViewModel pinBouncerViewModel2 = this.this$0;
                    AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(i2);
                    anonymousClass1.this$0 = pinBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowFlowOf.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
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
                    MutableStateFlow mutableStateFlow = this.this$0.mutablePinInput;
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(2);
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (mutableStateFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsAutoConfirmEnabled = this.this$0.getInteractor().isAutoConfirmEnabled();
                    PinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 = new PinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1(0);
                    pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsAutoConfirmEnabled;
                    VarHandle.storeStoreFence();
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(3);
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsPinEnhancedPrivacyEnabled = this.this$0.getInteractor().isPinEnhancedPrivacyEnabled();
                    PinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 = new PinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1(1);
                    pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsPinEnhancedPrivacyEnabled;
                    VarHandle.storeStoreFence();
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(4);
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (pinBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$9, reason: invalid class name */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2$9$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                int label;
                final /* synthetic */ PinBouncerViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = pinBouncerViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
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
                        return Boxing.boxBoolean((!z || z2 || this.this$0.getWasSuccessfullyAuthenticated()) ? false : true);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(PinBouncerViewModel pinBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowCombine = FlowKt.combine(this.this$0.isInputEnabled(), this.this$0._isFocused, new AnonymousClass1(this.this$0, null));
                    PinBouncerViewModel pinBouncerViewModel = this.this$0;
                    AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(5);
                    anonymousClass1.this$0 = pinBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowCombine.collect(anonymousClass1, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = PinBouncerViewModel.this.new AnonymousClass2(continuation);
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
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(PinBouncerViewModel.this, null), 7);
                PinBouncerViewModel pinBouncerViewModel = PinBouncerViewModel.this;
                PinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0 pinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0 = new PinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0();
                pinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0.f$0 = pinBouncerViewModel;
                VarHandle.storeStoreFence();
                jobLaunchTraced$default.invokeOnCompletion(pinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(PinBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(PinBouncerViewModel.this, null), 7);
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

    public PinBouncerViewModel(Context context, BouncerInteractor bouncerInteractor, SimBouncerInteractor simBouncerInteractor, KeyguardKeyboardInteractor keyguardKeyboardInteractor, BouncerHapticPlayer bouncerHapticPlayer, StateFlow stateFlow, Function0 function0, AuthenticationMethodModel authenticationMethodModel) {
        super(bouncerInteractor, stateFlow, "PinBouncerViewModel", bouncerHapticPlayer);
        this.simBouncerInteractor = simBouncerInteractor;
        this.onIntentionalUserInput = function0;
        this.authenticationMethod = authenticationMethodModel;
        this.isSimAreaVisible = Intrinsics.areEqual(getAuthenticationMethod(), AuthenticationMethodModel.Sim.INSTANCE);
        this.isLockedEsim = simBouncerInteractor.isLockedEsim();
        this.errorDialogMessage = simBouncerInteractor.getErrorDialogMessage();
        Flow flowIsAnyKeyboardConnected = keyguardKeyboardInteractor.isAnyKeyboardConnected();
        PinBouncerViewModel$special$$inlined$map$1 pinBouncerViewModel$special$$inlined$map$1 = new PinBouncerViewModel$special$$inlined$map$1(0);
        pinBouncerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsAnyKeyboardConnected;
        VarHandle.storeStoreFence();
        this.isPinDisplayBorderVisible = pinBouncerViewModel$special$$inlined$map$1;
        Boolean bool = Boolean.FALSE;
        this.isSimUnlockingDialogVisible = StateFlowKt.MutableStateFlow(bool);
        this.pinShapes = new PinShapeAdapter(context);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(PinInputViewModel.Companion.empty());
        this.mutablePinInput = MutableStateFlow;
        this.pinInput = MutableStateFlow;
        PinBouncerViewModel$special$$inlined$map$1 pinBouncerViewModel$special$$inlined$map$12 = new PinBouncerViewModel$special$$inlined$map$1(1);
        pinBouncerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) pinBouncerViewModel$special$$inlined$map$12, (PinBouncerViewModel$special$$inlined$map$1) 0);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.enteredPinLength$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._hintedPinLength = MutableStateFlow2;
        this.hintedPinLength = FlowKt.asStateFlow(MutableStateFlow2);
        this._isFocused = StateFlowKt.MutableStateFlow(bool);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(stateFlow.getValue());
        this._isFocusRequested = MutableStateFlow3;
        this.isFocusRequested = FlowKt.asStateFlow(MutableStateFlow3);
        Flow flowCombine = FlowKt.combine(MutableStateFlow, bouncerInteractor.isAutoConfirmEnabled(), new PinBouncerViewModel$backspaceButtonAppearance$2(3, this, PinBouncerViewModel.class, "computeBackspaceButtonAppearance", "computeBackspaceButtonAppearance(Lcom/android/systemui/bouncer/ui/viewmodel/PinInputViewModel;Z)Lcom/android/systemui/bouncer/ui/viewmodel/ActionButtonAppearance;", 4));
        PinInputViewModel pinInputViewModel = (PinInputViewModel) MutableStateFlow.getValue();
        boolean zBooleanValue = ((Boolean) bouncerInteractor.isAutoConfirmEnabled().getValue()).booleanValue();
        this.backspaceButtonAppearance$delegate = hydratedStateOf(flowCombine, (Flow) ((zBooleanValue && pinInputViewModel.isEmpty()) ? ActionButtonAppearance.Hidden : zBooleanValue ? ActionButtonAppearance.Subtle : ActionButtonAppearance.Shown)).provideDelegate(this, kPropertyArr[1]);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(ActionButtonAppearance.Hidden);
        this._confirmButtonAppearance = MutableStateFlow4;
        this.confirmButtonAppearance = FlowKt.asStateFlow(MutableStateFlow4);
        this._readyToTryAuthenticate = StateFlowKt.MutableStateFlow(bool);
        this.lockoutMessageId = R.string.kg_too_many_failed_pin_attempts_dialog_message;
        this.requests = ChannelKt.Channel$default(-2, 6, null);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(Boolean.valueOf(!((Boolean) bouncerInteractor.isPinEnhancedPrivacyEnabled().getValue()).booleanValue()));
        this._isDigitButtonAnimationEnabled = MutableStateFlow5;
        this.isDigitButtonAnimationEnabled = FlowKt.asStateFlow(MutableStateFlow5);
    }

    public static final void access$onResetSimFlow(PinBouncerViewModel pinBouncerViewModel) {
        pinBouncerViewModel.simBouncerInteractor.resetSimPukUserInput();
        pinBouncerViewModel.clearInput();
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final void clearInput() {
        MutableStateFlow mutableStateFlow = this.mutablePinInput;
        mutableStateFlow.setValue(((PinInputViewModel) mutableStateFlow.getValue()).clearAll());
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public AuthenticationMethodModel getAuthenticationMethod() {
        return this.authenticationMethod;
    }

    public final ActionButtonAppearance getBackspaceButtonAppearance() {
        return (ActionButtonAppearance) this.backspaceButtonAppearance$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final StateFlow getConfirmButtonAppearance() {
        return this.confirmButtonAppearance;
    }

    public final int getEnteredPinLength() {
        return ((Number) this.enteredPinLength$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final StateFlow getErrorDialogMessage() {
        return this.errorDialogMessage;
    }

    public final StateFlow getHintedPinLength() {
        return this.hintedPinLength;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public List<Object> getInput() {
        return ((PinInputViewModel) this.mutablePinInput.getValue()).getPin();
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public int getLockoutMessageId() {
        return this.lockoutMessageId;
    }

    public final StateFlow getPinInput() {
        return this.pinInput;
    }

    public final PinShapeAdapter getPinShapes() {
        return this.pinShapes;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public MutableStateFlow get_readyToTryAuthenticate() {
        return this._readyToTryAuthenticate;
    }

    public final StateFlow isDigitButtonAnimationEnabled() {
        return this.isDigitButtonAnimationEnabled;
    }

    public final StateFlow isFocusRequested() {
        return this.isFocusRequested;
    }

    public final StateFlow isLockedEsim() {
        return this.isLockedEsim;
    }

    public final Flow isPinDisplayBorderVisible() {
        return this.isPinDisplayBorderVisible;
    }

    public final MutableStateFlow isSimUnlockingDialogVisible() {
        return this.isSimUnlockingDialogVisible;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel, com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2 r6 = new com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onAuthenticateButtonClicked() {
        if (Intrinsics.areEqual(getAuthenticationMethod(), AuthenticationMethodModel.Sim.INSTANCE)) {
            this.requests.mo11133trySendJP2dKIU(OnAuthenticateButtonClickedForSim.INSTANCE);
        } else {
            AuthMethodBouncerViewModel.tryAuthenticate$default(this, null, false, 1);
        }
    }

    public final void onBackspaceButtonClicked() {
        MutableStateFlow mutableStateFlow = this.mutablePinInput;
        mutableStateFlow.setValue(((PinInputViewModel) mutableStateFlow.getValue()).deleteLast());
    }

    public final void onDisableEsimButtonClicked() {
        this.simBouncerInteractor.disableEsim();
    }

    public final void onErrorDialogDismissed() {
        this.requests.mo11133trySendJP2dKIU(OnErrorDialogDismissed.INSTANCE);
    }

    public final void onFocusChanged(boolean z) {
        this._isFocused.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    /* renamed from: onKeyEvent-uiMRsoQ */
    public final boolean mo5511onKeyEventuiMRsoQ(int i, int i2) {
        if (KeyEvent.isConfirmKey(i2)) {
            if (i == KeyEventType.Companion.m3707getKeyUpCS__XNY()) {
                onAuthenticateButtonClicked();
            }
            return true;
        }
        if (i == KeyEventType.Companion.m3706getKeyDownCS__XNY()) {
            if (i2 == 67) {
                onBackspaceButtonClicked();
                return true;
            }
            if (7 <= i2 && i2 < 17) {
                onPinButtonClicked(i2 - 7);
                return true;
            }
            if (144 <= i2 && i2 < 154) {
                onPinButtonClicked(i2 - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
                return true;
            }
        }
        return false;
    }

    public final void onPinButtonClicked(int i) {
        PinInputViewModel pinInputViewModel = (PinInputViewModel) this.mutablePinInput.getValue();
        this.onIntentionalUserInput.invoke();
        Integer num = (Integer) this.hintedPinLength.getValue();
        if (pinInputViewModel.getPin().size() < (num != null ? num.intValue() : Integer.MAX_VALUE)) {
            this.mutablePinInput.setValue(pinInputViewModel.append(i));
            AuthMethodBouncerViewModel.tryAuthenticate$default(this, null, true, 1);
        }
    }
}
