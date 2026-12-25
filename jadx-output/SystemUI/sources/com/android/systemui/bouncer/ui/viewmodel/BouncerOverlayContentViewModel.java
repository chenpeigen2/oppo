package com.android.systemui.bouncer.ui.viewmodel;

import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.authentication.shared.model.AuthenticationWipeModel;
import com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.shared.model.BouncerActionButtonModel;
import com.android.systemui.bouncer.shared.model.BouncerInputSide;
import com.android.systemui.bouncer.ui.BouncerColors;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.bouncer.ui.viewmodel.BouncerMessageViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor;
import com.android.systemui.keyguard.shared.model.DismissAction;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerOverlayContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(BouncerOverlayContentViewModel.class, "actionButton", "getActionButton()Lcom/android/systemui/bouncer/shared/model/BouncerActionButtonModel;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, BouncerOverlayContentViewModel.class, "authenticationMethod", "getAuthenticationMethod()Lcom/android/systemui/authentication/shared/model/AuthenticationMethodModel;", 0), new PropertyReference1Impl(BouncerOverlayContentViewModel.class, "isSignInButtonEnabled", "isSignInButtonEnabled()Z", 0)};
    private final MutableStateFlow _dialogViewModel;
    private final MutableStateFlow _isInputEnabled;
    private final MutableStateFlow _isInputPreferredOnLeftSide;
    private final MutableStateFlow _isOneHandedModeSupported;
    private final MutableStateFlow _isUserSwitcherVisible;
    private final MutableStateFlow _selectedUserImage;
    private final MutableStateFlow _selectedUserName;
    private final MutableStateFlow _userSwitcherDropdown;
    private final ReadOnlyProperty actionButton$delegate;
    private final Context applicationContext;
    private final State authMethodViewModel$delegate;
    private final AuthenticationInteractor authenticationInteractor;
    private final ReadOnlyProperty authenticationMethod$delegate;
    private final State backgroundColor$delegate;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BouncerActionButtonInteractor bouncerActionButtonInteractor;
    private final BouncerHapticPlayer bouncerHapticPlayer;
    private final BouncerInteractor bouncerInteractor;
    private final BouncerMessageViewModel.Factory bouncerMessageViewModelFactory;
    private final DevicePolicyManager devicePolicyManager;
    private final StateFlow dialogViewModel;
    private final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    private final StateFlow isInputEnabled;
    private final StateFlow isInputPreferredOnLeftSide;
    private final StateFlow isOneHandedModeSupported;
    private final ReadOnlyProperty isSignInButtonEnabled$delegate;
    private final StateFlow isUserSwitcherVisible;
    private final KeyguardDismissActionInteractor keyguardDismissActionInteractor;
    private final KeyguardMediaKeyInteractor keyguardMediaKeyInteractor;
    private final MutableStateFlow lockoutDialogMessage;
    private final Lazy message$delegate;
    private final PasswordBouncerViewModel.Factory passwordViewModelFactory;
    private final PatternBouncerViewModel.Factory patternViewModelFactory;
    private final PinBouncerViewModel.Factory pinViewModelFactory;
    private final StateFlow scale;
    private final SceneInteractor sceneInteractor;
    private final StateFlow selectedUserImage;
    private final StateFlow selectedUserName;
    private final UserLockedInteractor userLockedInteractor;
    private final UserLogoutInteractor userLogoutInteractor;
    private final UserSwitcherViewModel userSwitcher;
    private final StateFlow userSwitcherDropdown;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;
    private final MutableStateFlow wipeDialogMessage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogViewModel {
        private final Function0 onDismiss;
        private final String text;

        public DialogViewModel(String str, Function0 function0) {
            this.text = str;
            this.onDismiss = function0;
        }

        public final String component1() {
            return this.text;
        }

        public final Function0 component2() {
            return this.onDismiss;
        }

        public final DialogViewModel copy(String str, Function0 function0) {
            return new DialogViewModel(str, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DialogViewModel)) {
                return false;
            }
            DialogViewModel dialogViewModel = (DialogViewModel) obj;
            return Intrinsics.areEqual(this.text, dialogViewModel.text) && Intrinsics.areEqual(this.onDismiss, dialogViewModel.onDismiss);
        }

        public final Function0 getOnDismiss() {
            return this.onDismiss;
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.onDismiss.hashCode() + (this.text.hashCode() * 31);
        }

        public String toString() {
            return "DialogViewModel(text=" + this.text + ", onDismiss=" + this.onDismiss + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BouncerOverlayContentViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserSwitcherDropdownItemViewModel {
        private final Icon icon;
        private final Function0 onClick;
        private final Text text;

        public UserSwitcherDropdownItemViewModel(Icon icon, Text text, Function0 function0) {
            this.icon = icon;
            this.text = text;
            this.onClick = function0;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Text component2() {
            return this.text;
        }

        public final Function0 component3() {
            return this.onClick;
        }

        public final UserSwitcherDropdownItemViewModel copy(Icon icon, Text text, Function0 function0) {
            return new UserSwitcherDropdownItemViewModel(icon, text, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserSwitcherDropdownItemViewModel)) {
                return false;
            }
            UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = (UserSwitcherDropdownItemViewModel) obj;
            return Intrinsics.areEqual(this.icon, userSwitcherDropdownItemViewModel.icon) && Intrinsics.areEqual(this.text, userSwitcherDropdownItemViewModel.text) && Intrinsics.areEqual(this.onClick, userSwitcherDropdownItemViewModel.onClick);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        public final Text getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + ((this.text.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "UserSwitcherDropdownItemViewModel(icon=" + this.icon + ", text=" + this.text + ", onClick=" + this.onClick + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1, reason: invalid class name */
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
            return BouncerOverlayContentViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    BouncerMessageViewModel message = this.this$0.getMessage();
                    this.label = 1;
                    if (message.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$10, reason: invalid class name */
        final class AnonymousClass10 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow preferredBouncerInputSide = this.this$0.bouncerInteractor.getPreferredBouncerInputSide();
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(i2);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (preferredBouncerInputSide.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$11, reason: invalid class name */
        final class AnonymousClass11 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass11(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsLockoutMessagePresent = this.this$0.getMessage().isLockoutMessagePresent();
                    BouncerOverlayContentViewModel$special$$inlined$filter$1 bouncerOverlayContentViewModel$special$$inlined$filter$1 = new BouncerOverlayContentViewModel$special$$inlined$filter$1(1);
                    bouncerOverlayContentViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowIsLockoutMessagePresent;
                    VarHandle.storeStoreFence();
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(2);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (bouncerOverlayContentViewModel$special$$inlined$filter$1.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C01492 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            final class C01502 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01502(CoroutineScope coroutineScope, Continuation continuation) {
                    super(2, continuation);
                    this.$$this$launch = coroutineScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C01502 c01502 = new C01502(this.$$this$launch, continuation);
                    c01502.L$0 = obj;
                    return c01502;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01502) create((AuthMethodBouncerViewModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AuthMethodBouncerViewModel authMethodBouncerViewModel = (AuthMethodBouncerViewModel) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (authMethodBouncerViewModel == null) {
                            return Unit.INSTANCE;
                        }
                        CoroutineScope coroutineScope = this.$$this$launch;
                        String traceName = authMethodBouncerViewModel.getTraceName();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(authMethodBouncerViewModel);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(authMethodBouncerViewModel);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(traceName);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.label = 1;
                        if (authMethodBouncerViewModel.activate(this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01492(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01492 c01492 = new C01492(this.this$0, continuation);
                c01492.L$0 = obj;
                return c01492;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01492) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda0 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(6);
                    bouncerOverlayContentViewModel$$ExternalSyntheticLambda0.f$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(bouncerOverlayContentViewModel$$ExternalSyntheticLambda0);
                    C01502 c01502 = new C01502(coroutineScope, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (FlowKt.collectLatest(flowSnapshotFlow, c01502, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$3$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ BouncerOverlayContentViewModel this$0;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            AuthenticationWipeModel authenticationWipeModel = (AuthenticationWipeModel) obj;
                            BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                            bouncerOverlayContentViewModel.wipeDialogMessage.setValue(authenticationWipeModel != null ? BouncerOverlayContentViewModel.access$getMessage(bouncerOverlayContentViewModel, authenticationWipeModel) : null);
                            break;
                        case 1:
                            this.this$0._isInputPreferredOnLeftSide.setValue(Boxing.boxBoolean(((BouncerInputSide) obj) == BouncerInputSide.LEFT));
                            break;
                        case 2:
                            this.this$0._isInputEnabled.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                        case 3:
                            this.this$0._selectedUserImage.setValue((Bitmap) obj);
                            break;
                        case 4:
                            this.this$0._selectedUserName.setValue((Text) obj);
                            break;
                        case 5:
                            this.this$0._userSwitcherDropdown.setValue((List) obj);
                            break;
                        case 6:
                            this.this$0._dialogViewModel.setValue((DialogViewModel) obj);
                            break;
                        case 7:
                            Pair pair = (Pair) obj;
                            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                            Float f = (Float) pair.component2();
                            BouncerOverlayContentViewModel bouncerOverlayContentViewModel2 = this.this$0;
                            bouncerOverlayContentViewModel2._isOneHandedModeSupported.setValue(Boxing.boxBoolean(zBooleanValue));
                            if (zBooleanValue && f != null) {
                                bouncerOverlayContentViewModel2.bouncerInteractor.setPreferredBouncerInputSide(f.floatValue() < ((float) (bouncerOverlayContentViewModel2.applicationContext.getResources().getDisplayMetrics().widthPixels / 2)) ? BouncerInputSide.LEFT : BouncerInputSide.RIGHT);
                            }
                            break;
                        default:
                            this.this$0._isUserSwitcherVisible.setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow upcomingWipe = this.this$0.authenticationInteractor.getUpcomingWipe();
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (upcomingWipe.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow selectedUser = this.this$0.userSwitcher.getSelectedUser();
                    BouncerOverlayContentViewModel$special$$inlined$filter$1 bouncerOverlayContentViewModel$special$$inlined$filter$1 = new BouncerOverlayContentViewModel$special$$inlined$filter$1(2);
                    bouncerOverlayContentViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = selectedUser;
                    VarHandle.storeStoreFence();
                    Flow flowFlowOn = FlowKt.flowOn(bouncerOverlayContentViewModel$special$$inlined$filter$1, this.this$0.backgroundDispatcher);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(3);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowFlowOn.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow selectedUser = this.this$0.userSwitcher.getSelectedUser();
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(4);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    BouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2 bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2 = new BouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2();
                    bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
                    VarHandle.storeStoreFence();
                    Object objCollect = selectedUser.collect(bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2, this);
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$6$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                Object L$10;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                int label;
                final /* synthetic */ BouncerOverlayContentViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = bouncerOverlayContentViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                    anonymousClass1.L$0 = (List) obj;
                    anonymousClass1.L$1 = (List) obj2;
                    return anonymousClass1.invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x011b  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00fd -> B:22:0x00ff). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                    /*
                        Method dump skipped, instructions count: 292
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass2.AnonymousClass6.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow flowCombine = FlowKt.combine(this.this$0.userSwitcher.getUsers(), this.this$0.userSwitcher.getMenu(), new AnonymousClass1(this.this$0, null));
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(5);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$7$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                int label;
                final /* synthetic */ BouncerOverlayContentViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = bouncerOverlayContentViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new AnonymousClass1(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    KProperty[] kPropertyArr = BouncerOverlayContentViewModel.$$delegatedProperties;
                    return bouncerOverlayContentViewModel.createDialogViewModel();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow flowCombine = FlowKt.combine(this.this$0.wipeDialogMessage, this.this$0.lockoutDialogMessage, new AnonymousClass1(this.this$0, null));
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(6);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$8$3, reason: invalid class name */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), (Float) obj2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow flowCombine = FlowKt.combine(this.this$0.bouncerInteractor.isOneHandedModeSupported(), this.this$0.bouncerInteractor.getLastRecordedLockscreenTouchPosition(), AnonymousClass3.INSTANCE);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(7);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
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
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$9, reason: invalid class name */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    Flow flowIsUserSwitcherVisible = this.this$0.bouncerInteractor.isUserSwitcherVisible();
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(8);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsUserSwitcherVisible.collect(anonymousClass1, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = BouncerOverlayContentViewModel.this.new AnonymousClass2(continuation);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01492(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(BouncerOverlayContentViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(BouncerOverlayContentViewModel.this, null), 7);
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
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onGoBack$1, reason: invalid class name and case insensitive filesystem */
    final class C12531 extends SuspendLambda implements Function1 {
        int label;

        public C12531(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return BouncerOverlayContentViewModel.this.new C12531(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C12531) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        
            if (r5.logOutToSystemUser(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L45
            L12:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L19:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r5 = com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.this
                r4.label = r3
                java.lang.Object r5 = com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.access$shouldSignOutOnGoBack(r5, r4)
                if (r5 != r0) goto L2b
                goto L41
            L2b:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r1 = com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.this
                if (r5 == 0) goto L42
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.access$getUserLogoutInteractor$p(r1)
                r4.label = r2
                java.lang.Object r4 = r5.logOutToSystemUser(r4)
                if (r4 != r0) goto L45
            L41:
                return r0
            L42:
                com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.access$navigateBack(r1)
            L45:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.C12531.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onIntentionalUserInput$1, reason: invalid class name and case insensitive filesystem */
    final class C12541 extends SuspendLambda implements Function1 {
        int label;

        public C12541(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return BouncerOverlayContentViewModel.this.new C12541(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C12541) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AuthenticationInteractor authenticationInteractor = BouncerOverlayContentViewModel.this.authenticationInteractor;
                this.label = 1;
                if (authenticationInteractor.triggerAuthWarmUp(this) == coroutine_suspended) {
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

    /* renamed from: $r8$lambda$-EWxyftraKf4zYeRL-baAujIbc8, reason: not valid java name */
    public static Unit m5514$r8$lambda$EWxyftraKf4zYeRLbaAujIbc8(BouncerOverlayContentViewModel bouncerOverlayContentViewModel) {
        bouncerOverlayContentViewModel.lockoutDialogMessage.setValue(null);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$S-0RfUh8asPxFFl0Dcj9YD_mGmM, reason: not valid java name */
    public static Unit m5515$r8$lambda$S0RfUh8asPxFFl0Dcj9YD_mGmM(BouncerOverlayContentViewModel bouncerOverlayContentViewModel) {
        bouncerOverlayContentViewModel.wipeDialogMessage.setValue(null);
        return Unit.INSTANCE;
    }

    public static AuthMethodBouncerViewModel $r8$lambda$t6ilUyASvOLrLWBpclYHcu02Gcw(BouncerOverlayContentViewModel bouncerOverlayContentViewModel) {
        AuthenticationMethodModel authenticationMethod = bouncerOverlayContentViewModel.getAuthenticationMethod();
        if (authenticationMethod == null) {
            return null;
        }
        if (authenticationMethod instanceof AuthenticationMethodModel.Pin) {
            AuthenticationMethodModel.Pin pin = (AuthenticationMethodModel.Pin) authenticationMethod;
            return bouncerOverlayContentViewModel.pinViewModelFactory.create(bouncerOverlayContentViewModel.isInputEnabled, new BouncerOverlayContentViewModel$getChildViewModel$1(0, bouncerOverlayContentViewModel, BouncerOverlayContentViewModel.class, "onIntentionalUserInput", "onIntentionalUserInput()V", 0), pin, bouncerOverlayContentViewModel.bouncerHapticPlayer);
        }
        if (authenticationMethod instanceof AuthenticationMethodModel.Sim) {
            AuthenticationMethodModel.Sim sim = (AuthenticationMethodModel.Sim) authenticationMethod;
            return bouncerOverlayContentViewModel.pinViewModelFactory.create(bouncerOverlayContentViewModel.isInputEnabled, new BouncerOverlayContentViewModel$getChildViewModel$2(0, bouncerOverlayContentViewModel, BouncerOverlayContentViewModel.class, "onIntentionalUserInput", "onIntentionalUserInput()V", 0), sim, bouncerOverlayContentViewModel.bouncerHapticPlayer);
        }
        if (authenticationMethod instanceof AuthenticationMethodModel.Password) {
            return bouncerOverlayContentViewModel.passwordViewModelFactory.create(bouncerOverlayContentViewModel.isInputEnabled, new BouncerOverlayContentViewModel$getChildViewModel$3(0, bouncerOverlayContentViewModel, BouncerOverlayContentViewModel.class, "onIntentionalUserInput", "onIntentionalUserInput()V", 0), bouncerOverlayContentViewModel.bouncerHapticPlayer);
        }
        if (!(authenticationMethod instanceof AuthenticationMethodModel.Pattern)) {
            return null;
        }
        PatternBouncerViewModel.Factory factory = bouncerOverlayContentViewModel.patternViewModelFactory;
        BouncerOverlayContentViewModel$getChildViewModel$4 bouncerOverlayContentViewModel$getChildViewModel$4 = new BouncerOverlayContentViewModel$getChildViewModel$4(0, bouncerOverlayContentViewModel, BouncerOverlayContentViewModel.class, "onIntentionalUserInput", "onIntentionalUserInput()V", 0);
        return factory.create(bouncerOverlayContentViewModel.bouncerHapticPlayer, bouncerOverlayContentViewModel.isInputEnabled, bouncerOverlayContentViewModel$getChildViewModel$4);
    }

    public BouncerOverlayContentViewModel(Context context, BouncerInteractor bouncerInteractor, AuthenticationInteractor authenticationInteractor, DevicePolicyManager devicePolicyManager, BouncerMessageViewModel.Factory factory, UserSwitcherViewModel userSwitcherViewModel, PinBouncerViewModel.Factory factory2, PatternBouncerViewModel.Factory factory3, PasswordBouncerViewModel.Factory factory4, BouncerHapticPlayer bouncerHapticPlayer, KeyguardMediaKeyInteractor keyguardMediaKeyInteractor, BouncerActionButtonInteractor bouncerActionButtonInteractor, KeyguardDismissActionInteractor keyguardDismissActionInteractor, SceneInteractor sceneInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, UserLockedInteractor userLockedInteractor, UserLogoutInteractor userLogoutInteractor, CoroutineDispatcher coroutineDispatcher) {
        StateFlow readyToTryAuthenticate;
        super(2, null, true);
        this.applicationContext = context;
        this.bouncerInteractor = bouncerInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.devicePolicyManager = devicePolicyManager;
        this.bouncerMessageViewModelFactory = factory;
        this.userSwitcher = userSwitcherViewModel;
        this.pinViewModelFactory = factory2;
        this.patternViewModelFactory = factory3;
        this.passwordViewModelFactory = factory4;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        this.keyguardMediaKeyInteractor = keyguardMediaKeyInteractor;
        this.bouncerActionButtonInteractor = bouncerActionButtonInteractor;
        this.keyguardDismissActionInteractor = keyguardDismissActionInteractor;
        this.sceneInteractor = sceneInteractor;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.userLockedInteractor = userLockedInteractor;
        this.userLogoutInteractor = userLogoutInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedUserImage = MutableStateFlow;
        this.selectedUserImage = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._selectedUserName = MutableStateFlow2;
        this.selectedUserName = FlowKt.asStateFlow(MutableStateFlow2);
        BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda0 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(3);
        bouncerOverlayContentViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.message$delegate = LazyKt__LazyJVMKt.lazy(bouncerOverlayContentViewModel$$ExternalSyntheticLambda0);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._userSwitcherDropdown = MutableStateFlow3;
        this.userSwitcherDropdown = FlowKt.asStateFlow(MutableStateFlow3);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isUserSwitcherVisible = MutableStateFlow4;
        this.isUserSwitcherVisible = FlowKt.asStateFlow(MutableStateFlow4);
        this.lockoutDialogMessage = StateFlowKt.MutableStateFlow(null);
        this.wipeDialogMessage = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(createDialogViewModel());
        this._dialogViewModel = MutableStateFlow5;
        this.dialogViewModel = FlowKt.asStateFlow(MutableStateFlow5);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(bouncerActionButtonInteractor.getActionButton(), (Flow) bouncerActionButtonInteractor.getCurrentActionButton());
        KProperty[] kPropertyArr = $$delegatedProperties;
        boolean zBooleanValue = false;
        this.actionButton$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._isOneHandedModeSupported = MutableStateFlow6;
        this.isOneHandedModeSupported = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(bool);
        this._isInputPreferredOnLeftSide = MutableStateFlow7;
        this.isInputPreferredOnLeftSide = FlowKt.asStateFlow(MutableStateFlow7);
        this.scale = bouncerInteractor.getScale();
        StateFlow stateFlowIsBlurCurrentlySupported = windowRootViewBlurInteractor.isBlurCurrentlySupported();
        BouncerOverlayContentViewModel$special$$inlined$map$1 bouncerOverlayContentViewModel$special$$inlined$map$1 = new BouncerOverlayContentViewModel$special$$inlined$map$1();
        bouncerOverlayContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsBlurCurrentlySupported;
        bouncerOverlayContentViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundColor$delegate = hydratedStateOf(bouncerOverlayContentViewModel$special$$inlined$map$1, "backgroundColor", Color.m2994boximpl(ColorKt.Color(BouncerColors.surfaceColor(context, ((Boolean) windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue()))));
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(Boolean.valueOf(authenticationInteractor.m5480getLockoutEndTimeFghU774() == null));
        this._isInputEnabled = MutableStateFlow8;
        this.isInputEnabled = FlowKt.asStateFlow(MutableStateFlow8);
        StateFlow authenticationMethod = authenticationInteractor.getAuthenticationMethod();
        BouncerOverlayContentViewModel$special$$inlined$filter$1 bouncerOverlayContentViewModel$special$$inlined$filter$1 = new BouncerOverlayContentViewModel$special$$inlined$filter$1(0);
        bouncerOverlayContentViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = authenticationMethod;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(bouncerOverlayContentViewModel$special$$inlined$filter$1);
        Object value = authenticationInteractor.getAuthenticationMethod().getValue();
        this.authenticationMethod$delegate = hydratedStateOf(flowDistinctUntilChanged, (Flow) (((AuthenticationMethodModel) value) instanceof AuthenticationMethodModel.Biometric ? null : value)).provideDelegate(this, kPropertyArr[1]);
        BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda02 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(4);
        bouncerOverlayContentViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.authMethodViewModel$delegate = SnapshotStateKt.derivedStateOf(bouncerOverlayContentViewModel$$ExternalSyntheticLambda02);
        BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda03 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(5);
        bouncerOverlayContentViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.filterNotNull(SnapshotStateKt.snapshotFlow(bouncerOverlayContentViewModel$$ExternalSyntheticLambda03)), new BouncerOverlayContentViewModel$special$$inlined$flatMapLatest$1(3, null));
        AuthMethodBouncerViewModel authMethodViewModel = getAuthMethodViewModel();
        if (authMethodViewModel != null && (readyToTryAuthenticate = authMethodViewModel.getReadyToTryAuthenticate()) != null) {
            zBooleanValue = ((Boolean) readyToTryAuthenticate.getValue()).booleanValue();
        }
        this.isSignInButtonEnabled$delegate = hydratedStateOf(flowTransformLatest, (Flow) Boolean.valueOf(zBooleanValue)).provideDelegate(this, kPropertyArr[2]);
    }

    public static final String access$getMessage(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, AuthenticationWipeModel authenticationWipeModel) {
        bouncerOverlayContentViewModel.getClass();
        int remainingAttempts = authenticationWipeModel.getRemainingAttempts();
        Context context = bouncerOverlayContentViewModel.applicationContext;
        if (remainingAttempts > 0) {
            String string = context.getString(authenticationWipeModel.getWipeTarget().getMessageIdForAlmostWipe(), Integer.valueOf(authenticationWipeModel.getFailedAttempts()), Integer.valueOf(authenticationWipeModel.getRemainingAttempts()));
            if (Intrinsics.areEqual(authenticationWipeModel.getWipeTarget(), AuthenticationWipeModel.WipeTarget.ManagedProfile.INSTANCE)) {
                DevicePolicyResourcesManager resources = bouncerOverlayContentViewModel.devicePolicyManager.getResources();
                BouncerOverlayContentViewModel$getAlmostAtWipeMessage$1 bouncerOverlayContentViewModel$getAlmostAtWipeMessage$1 = new BouncerOverlayContentViewModel$getAlmostAtWipeMessage$1();
                bouncerOverlayContentViewModel$getAlmostAtWipeMessage$1.$message = string;
                VarHandle.storeStoreFence();
                String string2 = resources.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ALMOST_ERASING_PROFILE", bouncerOverlayContentViewModel$getAlmostAtWipeMessage$1, Integer.valueOf(authenticationWipeModel.getFailedAttempts()), Integer.valueOf(authenticationWipeModel.getRemainingAttempts()));
                if (string2 != null) {
                    return string2;
                }
            }
            return string;
        }
        String string3 = context.getString(authenticationWipeModel.getWipeTarget().getMessageIdForWipe(), Integer.valueOf(authenticationWipeModel.getFailedAttempts()));
        if (Intrinsics.areEqual(authenticationWipeModel.getWipeTarget(), AuthenticationWipeModel.WipeTarget.ManagedProfile.INSTANCE)) {
            DevicePolicyResourcesManager resources2 = bouncerOverlayContentViewModel.devicePolicyManager.getResources();
            BouncerOverlayContentViewModel$getWipeMessage$1 bouncerOverlayContentViewModel$getWipeMessage$1 = new BouncerOverlayContentViewModel$getWipeMessage$1();
            bouncerOverlayContentViewModel$getWipeMessage$1.$message = string3;
            VarHandle.storeStoreFence();
            String string4 = resources2.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ERASING_PROFILE", bouncerOverlayContentViewModel$getWipeMessage$1, Integer.valueOf(authenticationWipeModel.getFailedAttempts()));
            if (string4 != null) {
                return string4;
            }
        }
        return string3;
    }

    public static final void access$navigateBack(BouncerOverlayContentViewModel bouncerOverlayContentViewModel) {
        bouncerOverlayContentViewModel.sceneInteractor.hideOverlay(Overlays.Bouncer, "back button clicked", null);
    }

    public static final Object access$shouldSignOutOnGoBack(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
        return ((Boolean) bouncerOverlayContentViewModel.userLogoutInteractor.isLogoutToSystemUserEnabled().getValue()).booleanValue() ? bouncerOverlayContentViewModel.userLockedInteractor.isCurrentUserStorageLocked(continuation) : Boxing.boxBoolean(false);
    }

    private final AuthenticationMethodModel getAuthenticationMethod() {
        return (AuthenticationMethodModel) this.authenticationMethod$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void backgroundTap() {
        if (this.bouncerInteractor.isFalseBackgroundTap()) {
            return;
        }
        this.bouncerInteractor.onIntentionalUserInput();
    }

    public final DialogViewModel createDialogViewModel() {
        String str = (String) this.wipeDialogMessage.getValue();
        String str2 = (String) this.lockoutDialogMessage.getValue();
        if (str != null) {
            BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda0 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(1);
            bouncerOverlayContentViewModel$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            return new DialogViewModel(str, bouncerOverlayContentViewModel$$ExternalSyntheticLambda0);
        }
        if (str2 == null) {
            return null;
        }
        BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda02 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(2);
        bouncerOverlayContentViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return new DialogViewModel(str2, bouncerOverlayContentViewModel$$ExternalSyntheticLambda02);
    }

    public final List<CustomAccessibilityAction> getAccessibilityActions() {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (this.faceAuthInteractor.canFaceAuthRun()) {
            String string = this.applicationContext.getString(R.string.retry_face);
            BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda0 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(0);
            bouncerOverlayContentViewModel$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            listCreateListBuilder.add(new CustomAccessibilityAction(string, bouncerOverlayContentViewModel$$ExternalSyntheticLambda0));
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public final BouncerActionButtonModel getActionButton() {
        return (BouncerActionButtonModel) this.actionButton$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AuthMethodBouncerViewModel getAuthMethodViewModel() {
        return (AuthMethodBouncerViewModel) this.authMethodViewModel$delegate.getValue();
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m5516getBackgroundColor0d7_KjU() {
        return ((Color) this.backgroundColor$delegate.getValue()).value;
    }

    public final StateFlow getDialogViewModel() {
        return this.dialogViewModel;
    }

    public final BouncerMessageViewModel getMessage() {
        return (BouncerMessageViewModel) this.message$delegate.getValue();
    }

    public final StateFlow getScale() {
        return this.scale;
    }

    public final StateFlow getSelectedUserImage() {
        return this.selectedUserImage;
    }

    public final StateFlow getSelectedUserName() {
        return this.selectedUserName;
    }

    public final boolean getShowAccessibilityButton() {
        return false;
    }

    public final boolean getShowBackButton() {
        return false;
    }

    public final boolean getShowSignInButton() {
        AuthMethodBouncerViewModel authMethodViewModel = getAuthMethodViewModel();
        if (authMethodViewModel != null) {
            return authMethodViewModel.getShowSignInButton();
        }
        return false;
    }

    public final StateFlow getUserSwitcherDropdown() {
        return this.userSwitcherDropdown;
    }

    public final StateFlow isInputPreferredOnLeftSide() {
        return this.isInputPreferredOnLeftSide;
    }

    public final StateFlow isOneHandedModeSupported() {
        return this.isOneHandedModeSupported;
    }

    public final boolean isSignInButtonEnabled() {
        return ((Boolean) this.isSignInButtonEnabled$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final StateFlow isUserSwitcherVisible() {
        return this.isUserSwitcherVisible;
    }

    public final void onActionButtonClicked(BouncerActionButtonModel bouncerActionButtonModel) {
        onIntentionalUserInput();
        if (bouncerActionButtonModel instanceof BouncerActionButtonModel.EmergencyButtonModel) {
            this.bouncerHapticPlayer.playEmergencyButtonClickFeedback();
            this.bouncerActionButtonInteractor.onEmergencyButtonClicked();
        } else if (bouncerActionButtonModel instanceof BouncerActionButtonModel.ReturnToCallButtonModel) {
            this.bouncerActionButtonInteractor.onReturnToCallButtonClicked();
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void onActionButtonLongClicked(BouncerActionButtonModel bouncerActionButtonModel) {
        if (bouncerActionButtonModel instanceof BouncerActionButtonModel.EmergencyButtonModel) {
            this.bouncerActionButtonInteractor.onEmergencyButtonLongClicked();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1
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
            goto L46
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.bouncer.domain.interactor.BouncerInteractor r6 = r5.bouncerInteractor
            r6.resetScale()
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2 r6 = new com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onDoubleTap(boolean z) {
        if (z) {
            boolean zBooleanValue = ((Boolean) this._isInputPreferredOnLeftSide.getValue()).booleanValue();
            BouncerInteractor bouncerInteractor = this.bouncerInteractor;
            if (zBooleanValue) {
                bouncerInteractor.setPreferredBouncerInputSide(BouncerInputSide.RIGHT);
            } else {
                bouncerInteractor.setPreferredBouncerInputSide(BouncerInputSide.LEFT);
            }
        }
    }

    public final void onDown(boolean z) {
        if (z) {
            this.bouncerInteractor.onDown();
        }
    }

    public final void onGoBack() {
        m6055enqueueOnActivatedScopehmvVkQg(new C12531(null));
    }

    public final void onIntentionalUserInput() {
        getMessage().showDefaultMessage$2();
        m6055enqueueOnActivatedScopehmvVkQg(new C12541(null));
        this.bouncerInteractor.onIntentionalUserInput();
    }

    /* renamed from: onKeyEvent-ZmokQxo, reason: not valid java name */
    public final boolean m5517onKeyEventZmokQxo(KeyEvent keyEvent) {
        if (this.keyguardMediaKeyInteractor.processMediaKeyEvent(keyEvent)) {
            return true;
        }
        AuthMethodBouncerViewModel authMethodViewModel = getAuthMethodViewModel();
        if (authMethodViewModel != null) {
            return authMethodViewModel.mo5511onKeyEventuiMRsoQ(KeyEvent_androidKt.m3710getTypeZmokQxo(keyEvent), keyEvent.getKeyCode());
        }
        return false;
    }

    public final void onUiDestroyed() {
        KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.keyguardDismissActionInteractor;
        keyguardDismissActionInteractor.getClass();
        keyguardDismissActionInteractor.setDismissAction(DismissAction.None.INSTANCE);
    }

    public final void onUserSwitcherDropdown() {
        this.bouncerInteractor.onIntentionalUserInput();
    }
}
