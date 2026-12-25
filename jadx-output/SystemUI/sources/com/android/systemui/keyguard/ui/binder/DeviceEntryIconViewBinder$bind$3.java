package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.statusbar.VibratorHelper;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceEntryIconViewBinder$bind$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineScope $applicationScope;
    final /* synthetic */ MSDLPlayer $msdlPlayer;
    final /* synthetic */ TouchHandlingView $touchHandlingView;
    final /* synthetic */ VibratorHelper $vibratorHelper;
    final /* synthetic */ DeviceEntryIconView $view;
    final /* synthetic */ DeviceEntryIconViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $applicationScope;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ TouchHandlingView $touchHandlingView;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ DeviceEntryIconView $view;
        final /* synthetic */ DeviceEntryIconViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
        final class C02421 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02431 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ TouchHandlingView $touchHandlingView;
                public /* synthetic */ DeviceEntryIconView $view;

                public /* synthetic */ C02431(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            this.$touchHandlingView.setVisibility(zBooleanValue ? 0 : 4);
                            this.$view.setClickable(zBooleanValue);
                            break;
                        default:
                            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                            TouchHandlingView touchHandlingView = this.$touchHandlingView;
                            DeviceEntryIconView deviceEntryIconView = this.$view;
                            DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 = zBooleanValue2 ? new DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0(0) : new DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0(1);
                            deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0.f$0 = deviceEntryIconView;
                            VarHandle.storeStoreFence();
                            touchHandlingView.setLongPressDuration(deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02421(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02421(this.$viewModel, this.$touchHandlingView, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02421) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsVisible = this.$viewModel.isVisible();
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C02431 c02431 = new C02431(0);
                    c02431.$touchHandlingView = touchHandlingView;
                    c02431.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsVisible.collect(c02431, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C02441 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $touchHandlingView;

                public /* synthetic */ C02441(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((TouchHandlingView) this.$touchHandlingView).setLongPressHandlingEnabled(((Boolean) obj).booleanValue());
                            break;
                        default:
                            MSDLPlayer mSDLPlayer = (MSDLPlayer) this.$touchHandlingView;
                            MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
                            MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                            mSDLPlayer.playToken(mSDLToken, null);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$touchHandlingView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsLongPressEnabled = this.$viewModel.isLongPressEnabled();
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    C02441 c02441 = new C02441(0);
                    c02441.$touchHandlingView = touchHandlingView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsLongPressEnabled.collect(c02441, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$touchHandlingView, this.$view, continuation);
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
                    StateFlow stateFlowIsUdfpsSupported = this.$viewModel.isUdfpsSupported();
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C02421.C02431 c02431 = new C02421.C02431(i2);
                    c02431.$touchHandlingView = touchHandlingView;
                    c02431.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsUdfpsSupported.collect(c02431, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $applicationScope;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1, reason: invalid class name and collision with other inner class name */
            public final class C02451 implements FlowCollector {
                public /* synthetic */ CoroutineScope $applicationScope;
                public /* synthetic */ MSDLPlayer $msdlPlayer;
                public /* synthetic */ DeviceEntryIconView $view;
                public /* synthetic */ DeviceEntryIconViewModel $viewModel;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1$1, reason: invalid class name and collision with other inner class name */
                public final class ViewOnClickListenerC02461 implements View.OnClickListener {
                    public /* synthetic */ CoroutineScope $applicationScope;
                    public /* synthetic */ DeviceEntryIconView.AccessibilityHintType $hint;
                    public /* synthetic */ MSDLPlayer $msdlPlayer;
                    public /* synthetic */ DeviceEntryIconView $view;
                    public /* synthetic */ DeviceEntryIconViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1$1$1, reason: invalid class name and collision with other inner class name */
                    final class C02471 extends SuspendLambda implements Function2 {
                        final /* synthetic */ DeviceEntryIconView $view;
                        final /* synthetic */ DeviceEntryIconViewModel $viewModel;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C02471(DeviceEntryIconView deviceEntryIconView, DeviceEntryIconViewModel deviceEntryIconViewModel, Continuation continuation) {
                            super(2, continuation);
                            this.$view = deviceEntryIconView;
                            this.$viewModel = deviceEntryIconViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C02471(this.$view, this.$viewModel, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C02471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.$view.clearFocus();
                                this.$view.clearAccessibilityFocus();
                                DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                                this.label = 1;
                                if (deviceEntryIconViewModel.onUserInteraction(this) == coroutine_suspended) {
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

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MSDLToken mSDLToken = this.$hint == DeviceEntryIconView.AccessibilityHintType.ENTER ? MSDLToken.UNLOCK : MSDLToken.LONG_PRESS;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                        mSDLPlayer.playToken(mSDLToken, null);
                        CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new C02471(this.$view, this.$viewModel, null), 7);
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    DeviceEntryIconView.AccessibilityHintType accessibilityHintType = (DeviceEntryIconView.AccessibilityHintType) obj;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    deviceEntryIconView.setAccessibilityHintType(accessibilityHintType);
                    if (accessibilityHintType != DeviceEntryIconView.AccessibilityHintType.NONE) {
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        CoroutineScope coroutineScope = this.$applicationScope;
                        DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                        ViewOnClickListenerC02461 viewOnClickListenerC02461 = new ViewOnClickListenerC02461();
                        viewOnClickListenerC02461.$hint = accessibilityHintType;
                        viewOnClickListenerC02461.$msdlPlayer = mSDLPlayer;
                        viewOnClickListenerC02461.$view = deviceEntryIconView;
                        viewOnClickListenerC02461.$applicationScope = coroutineScope;
                        viewOnClickListenerC02461.$viewModel = deviceEntryIconViewModel;
                        VarHandle.storeStoreFence();
                        deviceEntryIconView.setOnClickListener(viewOnClickListenerC02461);
                    } else {
                        deviceEntryIconView.setOnClickListener(null);
                        deviceEntryIconView.setClickable(false);
                        deviceEntryIconView.setFocusable(0);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(DeviceEntryIconViewModel deviceEntryIconViewModel, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$view = deviceEntryIconView;
                this.$msdlPlayer = mSDLPlayer;
                this.$vibratorHelper = vibratorHelper;
                this.$applicationScope = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, continuation);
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
                    Flow accessibilityDelegateHint = this.$viewModel.getAccessibilityDelegateHint();
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                    CoroutineScope coroutineScope = this.$applicationScope;
                    DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                    C02451 c02451 = new C02451();
                    c02451.$view = deviceEntryIconView;
                    c02451.$msdlPlayer = mSDLPlayer;
                    c02451.$applicationScope = coroutineScope;
                    c02451.$viewModel = deviceEntryIconViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (accessibilityDelegateHint.collect(c02451, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(DeviceEntryIconViewModel deviceEntryIconViewModel, MSDLPlayer mSDLPlayer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$msdlPlayer = mSDLPlayer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$msdlPlayer, continuation);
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
                    Flow deviceDidNotEnterFromDeviceEntryIcon = this.$viewModel.getDeviceDidNotEnterFromDeviceEntryIcon();
                    MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                    AnonymousClass2.C02441 c02441 = new AnonymousClass2.C02441(i2);
                    c02441.$touchHandlingView = mSDLPlayer;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (deviceDidNotEnterFromDeviceEntryIcon.collect(c02441, this) == coroutine_suspended) {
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
        public AnonymousClass1(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = deviceEntryIconViewModel;
            this.$touchHandlingView = touchHandlingView;
            this.$view = deviceEntryIconView;
            this.$msdlPlayer = mSDLPlayer;
            this.$vibratorHelper = vibratorHelper;
            this.$applicationScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isVisible", null, null, new C02421(this.$viewModel, this.$touchHandlingView, this.$view, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isLongPressEnabled", null, null, new AnonymousClass2(this.$viewModel, this.$touchHandlingView, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isUdfpsSupported", null, null, new AnonymousClass3(this.$viewModel, this.$touchHandlingView, this.$view, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.accessibilityDelegateHint", null, null, new AnonymousClass4(this.$viewModel, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isPrimaryBouncerShowing", null, null, new AnonymousClass5(this.$viewModel, this.$msdlPlayer, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewBinder$bind$3(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = deviceEntryIconViewModel;
        this.$touchHandlingView = touchHandlingView;
        this.$view = deviceEntryIconView;
        this.$msdlPlayer = mSDLPlayer;
        this.$vibratorHelper = vibratorHelper;
        this.$applicationScope = coroutineScope;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryIconViewBinder$bind$3 deviceEntryIconViewBinder$bind$3 = new DeviceEntryIconViewBinder$bind$3(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, (Continuation) obj3);
        deviceEntryIconViewBinder$bind$3.L$0 = (LifecycleOwner) obj;
        return deviceEntryIconViewBinder$bind$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
