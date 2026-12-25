package com.android.systemui.bouncer.ui.viewmodel;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextFieldStateKt;
import androidx.compose.foundation.text.input.TextObfuscationMode;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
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
import kotlin.text.StringsKt___StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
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
public final class PasswordBouncerViewModel extends AuthMethodBouncerViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final long DELAY_TO_FETCH_IMES;
    public final long CLEAR_PASSWORD_IF_REVEALABLE_DELAY;
    public final long HIDE_PASSWORD_DELAY;
    private final MutableStateFlow _isImeSwitcherButtonVisible;
    private final MutableStateFlow _isPasswordRevealed;
    private final MutableStateFlow _isTextFieldFocusRequested;
    private final MutableStateFlow _readyToTryAuthenticate;
    private final MutableStateFlow _selectedUserId;
    private final AuthenticationMethodModel.Password authenticationMethod;
    private final InputMethodInteractor inputMethodInteractor;
    private final StateFlow isImeSwitcherButtonVisible;
    private final StateFlow isPasswordRevealed;
    private final StateFlow isTextFieldFocusRequested;
    private final MutableStateFlow isTextFieldFocused;
    public final int lockoutMessageId;
    private final Function0 onIntentionalUserInput;
    private final Channel requests;
    private final StateFlow selectedUserId;
    private final SelectedUserInteractor selectedUserInteractor;
    private final TextFieldState textFieldState;
    private final ReadOnlyProperty textObfuscationMode$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDELAY_TO_FETCH_IMES-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m5519getDELAY_TO_FETCH_IMESUwyO8pc$annotations() {
        }

        /* renamed from: getDELAY_TO_FETCH_IMES-UwyO8pc, reason: not valid java name */
        public final long m5520getDELAY_TO_FETCH_IMESUwyO8pc() {
            return PasswordBouncerViewModel.DELAY_TO_FETCH_IMES;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PasswordBouncerViewModel create(StateFlow stateFlow, Function0 function0, BouncerHapticPlayer bouncerHapticPlayer);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnImeDismissed implements Request {
        public static final OnImeDismissed INSTANCE = new OnImeDismissed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof OnImeDismissed);
        }

        public final int hashCode() {
            return -1774139777;
        }

        public String toString() {
            return "OnImeDismissed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnImeSwitcherButtonClicked implements Request {
        public final int displayId;

        public OnImeSwitcherButtonClicked(int i) {
            this.displayId = i;
        }

        public final OnImeSwitcherButtonClicked copy(int i) {
            return new OnImeSwitcherButtonClicked(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnImeSwitcherButtonClicked) && this.displayId == ((OnImeSwitcherButtonClicked) obj).displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.displayId, "OnImeSwitcherButtonClicked(displayId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Request {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1, reason: invalid class name */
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
            return PasswordBouncerViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    this.label = 1;
                    if (PasswordBouncerViewModel.super.onActivated(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C01512 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ PasswordBouncerViewModel this$0;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Request request = (Request) obj;
                            PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                            if (!(request instanceof OnImeSwitcherButtonClicked)) {
                                if (!(request instanceof OnImeDismissed)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    break;
                                } else {
                                    Object objOnImeHiddenByUser = passwordBouncerViewModel.getInteractor().onImeHiddenByUser(continuation);
                                    if (objOnImeHiddenByUser != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        break;
                                    }
                                }
                            } else {
                                Object objShowInputMethodPicker = passwordBouncerViewModel.inputMethodInteractor.showInputMethodPicker(false, 0, ((OnImeSwitcherButtonClicked) request).getDisplayId(), continuation);
                                if (objShowInputMethodPicker != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                            }
                            break;
                        case 1:
                            this.this$0._isTextFieldFocusRequested.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                        case 2:
                            this.this$0._selectedUserId.setValue(Boxing.boxInt(((Number) obj).intValue()));
                            break;
                        case 3:
                            this.this$0._isImeSwitcherButtonVisible.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                        case 4:
                            PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                            passwordBouncerViewModel2.get_readyToTryAuthenticate().setValue(Boxing.boxBoolean(passwordBouncerViewModel2.determineIsReadyToAuthenticate()));
                            if (((String) obj).length() > 0) {
                                passwordBouncerViewModel2.onIntentionalUserInput.invoke();
                            }
                            break;
                        case 5:
                            this.this$0._isPasswordRevealed.setValue(Boxing.boxBoolean(false));
                            break;
                        default:
                            this.this$0.getClass();
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01512(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01512(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.requests);
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$3$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                int label;
                final /* synthetic */ PasswordBouncerViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = passwordBouncerViewModel;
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
            public AnonymousClass3(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowCombine = FlowKt.combine(this.this$0.isInputEnabled(), this.this$0.isTextFieldFocused, new AnonymousClass1(this.this$0, null));
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(i2);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    Flow selectedUser = this.this$0.selectedUserInteractor.getSelectedUser();
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(2);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (selectedUser.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        long jM5520getDELAY_TO_FETCH_IMESUwyO8pc = PasswordBouncerViewModel.Companion.m5520getDELAY_TO_FETCH_IMESUwyO8pc();
                        this.label = 1;
                        if (DelayKt.m11125delayVtjQ1oo(jM5520getDELAY_TO_FETCH_IMESUwyO8pc, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5$2, reason: invalid class name and collision with other inner class name */
            final class C01522 extends SuspendLambda implements Function3 {
                /* synthetic */ int I$0;
                int label;
                final /* synthetic */ PasswordBouncerViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01522(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = passwordBouncerViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int iIntValue = ((Number) obj).intValue();
                    C01522 c01522 = new C01522(this.this$0, (Continuation) obj3);
                    c01522.I$0 = iIntValue;
                    return c01522.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = this.I$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    InputMethodInteractor inputMethodInteractor = this.this$0.inputMethodInteractor;
                    this.I$0 = i;
                    this.label = 1;
                    Object objHasMultipleEnabledImesOrSubtypes = inputMethodInteractor.hasMultipleEnabledImesOrSubtypes(i, this);
                    return objHasMultipleEnabledImesOrSubtypes == coroutine_suspended ? coroutine_suspended : objHasMultipleEnabledImesOrSubtypes;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    Flow flowCombine = FlowKt.combine(FlowKt.onEach(this.this$0.selectedUserInteractor.getSelectedUser(), new AnonymousClass1(2, null)), com.android.systemui.util.kotlin.FlowKt.onSubscriberAdded(this.this$0._isImeSwitcherButtonVisible), new C01522(this.this$0, null));
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(3);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 = new PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0(0);
                    passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0.f$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0);
                    PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(4);
                    anonymousClass1.this$0 = passwordBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowSnapshotFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 = new PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0(1);
                    passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0.f$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0);
                    PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 = new PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1(0);
                    passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
                    VarHandle.storeStoreFence();
                    MutableStateFlow mutableStateFlow = this.this$0._isPasswordRevealed;
                    PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2 passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2 = new PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2(1);
                    passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2.$this_unsafeTransform$inlined = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2 passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$22 = new PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2(0);
                    passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$22.$this_unsafeTransform$inlined = passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$2;
                    VarHandle.storeStoreFence();
                    Flow flowM11149debounceHG0u8IE = FlowKt.m11149debounceHG0u8IE(FlowKt.merge(passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1, passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$22), this.this$0.HIDE_PASSWORD_DELAY);
                    PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(5);
                    anonymousClass1.this$0 = passwordBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$22);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(flowM11149debounceHG0u8IE);
                    this.label = 1;
                    if (flowM11149debounceHG0u8IE.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 = new PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0(2);
                    passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0.f$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0);
                    PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1 = new PasswordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1(1);
                    passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
                    VarHandle.storeStoreFence();
                    Flow flowM11149debounceHG0u8IE = FlowKt.m11149debounceHG0u8IE(passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1, this.this$0.CLEAR_PASSWORD_IF_REVEALABLE_DELAY);
                    PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                    C01512.AnonymousClass1 anonymousClass1 = new C01512.AnonymousClass1(6);
                    anonymousClass1.this$0 = passwordBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(passwordBouncerViewModel$onActivated$2$7$invokeSuspend$$inlined$map$1);
                    this.label = 1;
                    if (flowM11149debounceHG0u8IE.collect(anonymousClass1, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = PasswordBouncerViewModel.this.new AnonymousClass2(continuation);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01512(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(PasswordBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(PasswordBouncerViewModel.this, null), 7);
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PasswordBouncerViewModel.class, "textObfuscationMode", "getTextObfuscationMode-vTwcZD0()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
        Duration.Companion companion = Duration.Companion;
        DELAY_TO_FETCH_IMES = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public PasswordBouncerViewModel(BouncerInteractor bouncerInteractor, InputMethodInteractor inputMethodInteractor, SelectedUserInteractor selectedUserInteractor, StateFlow stateFlow, Function0 function0, BouncerHapticPlayer bouncerHapticPlayer) {
        super(bouncerInteractor, stateFlow, "PasswordBouncerViewModel", bouncerHapticPlayer);
        this.inputMethodInteractor = inputMethodInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.onIntentionalUserInput = function0;
        this.textFieldState = new TextFieldState();
        this.authenticationMethod = AuthenticationMethodModel.Password.INSTANCE;
        this.lockoutMessageId = R.string.kg_too_many_failed_password_attempts_dialog_message;
        Boolean bool = Boolean.FALSE;
        this._readyToTryAuthenticate = StateFlowKt.MutableStateFlow(bool);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isImeSwitcherButtonVisible = MutableStateFlow;
        this.isImeSwitcherButtonVisible = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.isTextFieldFocused = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(Boolean.valueOf(((Boolean) stateFlow.getValue()).booleanValue() && !((Boolean) MutableStateFlow2.getValue()).booleanValue()));
        this._isTextFieldFocusRequested = MutableStateFlow3;
        this.isTextFieldFocusRequested = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isPasswordRevealed = MutableStateFlow4;
        this.isPasswordRevealed = FlowKt.asStateFlow(MutableStateFlow4);
        Flow flowCombine = FlowKt.combine(MutableStateFlow4, bouncerInteractor.isPasswordObfuscationRequired(), new PasswordBouncerViewModel$textObfuscationMode$2(3, null));
        int iM821getRevealLastTypedvTwcZD0 = TextObfuscationMode.Companion.m821getRevealLastTypedvTwcZD0();
        TextObfuscationMode textObfuscationMode = new TextObfuscationMode();
        textObfuscationMode.value = iM821getRevealLastTypedvTwcZD0;
        VarHandle.storeStoreFence();
        this.textObfuscationMode$delegate = hydratedStateOf(flowCombine, (Flow) textObfuscationMode).provideDelegate(this, $$delegatedProperties[0]);
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        this.HIDE_PASSWORD_DELAY = DurationKt.toDuration(5, durationUnit);
        this.CLEAR_PASSWORD_IF_REVEALABLE_DELAY = DurationKt.toDuration(30, durationUnit);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(Integer.valueOf(selectedUserInteractor.getSelectedUserId()));
        this._selectedUserId = MutableStateFlow5;
        this.selectedUserId = FlowKt.asStateFlow(MutableStateFlow5);
        this.requests = ChannelKt.Channel$default(-2, 6, null);
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final void clearInput() {
        TextFieldStateKt.clearText(this.textFieldState);
        this._isPasswordRevealed.setValue(Boolean.FALSE);
    }

    public final boolean determineIsReadyToAuthenticate() {
        return !(this.textFieldState.getText().length() == 0);
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public List<Object> getInput() {
        return StringsKt___StringsKt.toList(this.textFieldState.getText());
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public int getLockoutMessageId() {
        return this.lockoutMessageId;
    }

    public final StateFlow getSelectedUserId() {
        return this.selectedUserId;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public boolean getShowSignInButton() {
        return false;
    }

    public final TextFieldState getTextFieldState() {
        return this.textFieldState;
    }

    /* renamed from: getTextObfuscationMode-vTwcZD0, reason: not valid java name */
    public final int m5518getTextObfuscationModevTwcZD0() {
        return ((TextObfuscationMode) this.textObfuscationMode$delegate.getValue(this, $$delegatedProperties[0])).value;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public MutableStateFlow get_readyToTryAuthenticate() {
        return this._readyToTryAuthenticate;
    }

    public final StateFlow isImeSwitcherButtonVisible() {
        return this.isImeSwitcherButtonVisible;
    }

    public final StateFlow isPasswordRevealed() {
        return this.isPasswordRevealed;
    }

    public final StateFlow isTextFieldFocusRequested() {
        return this.isTextFieldFocusRequested;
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
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1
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
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2 r6 = new com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onImeDismissed() {
        this.requests.mo11133trySendJP2dKIU(OnImeDismissed.INSTANCE);
    }

    public final void onImeSwitcherButtonClicked(int i) {
        this.requests.mo11133trySendJP2dKIU(new OnImeSwitcherButtonClicked(i));
    }

    public final void onTextFieldFocusChanged(boolean z) {
        this.isTextFieldFocused.setValue(Boolean.valueOf(z));
    }

    public final void resetTextFieldFocus() {
        this.isTextFieldFocused.setValue(Boolean.FALSE);
    }

    public final boolean shouldResetFocus(TransitionState transitionState) {
        TransitionState.Companion companion = TransitionState.Companion;
        return transitionState.isIdle(null) && transitionState.getCurrentOverlays().contains(Overlays.Bouncer) && Intrinsics.areEqual(transitionState.getCurrentScene(), Scenes.Lockscreen);
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public AuthenticationMethodModel.Password getAuthenticationMethod() {
        return this.authenticationMethod;
    }
}
