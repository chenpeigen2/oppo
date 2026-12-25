package com.android.systemui.keyguard.ui.binder;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticLambda1;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.plugins.FalsingManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTouchViewBinder {
    public static final KeyguardTouchViewBinder INSTANCE = new KeyguardTouchViewBinder();
    private static final String TAG = "KeyguardTouchViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ Function2 $onSingleTap;
        final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
        final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C03001 extends SuspendLambda implements Function2 {
            final /* synthetic */ FalsingManager $falsingManager;
            final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
            final /* synthetic */ Function2 $onSingleTap;
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
            final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $viewModelFactory;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C03011 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C03021 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;

                    public /* synthetic */ C03021(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                                udfpsAccessibilityOverlayOverlappingTouchHandlingView.setContentDescription(zBooleanValue ? udfpsAccessibilityOverlayOverlappingTouchHandlingView.getResources().getString(R.string.accessibility_desc_lock_screen) : null);
                                break;
                            default:
                                this.$view.setOverlappingAccessibilityViewBounds((Rect) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03011(MutableStateFlow mutableStateFlow, UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, Continuation continuation) {
                    super(2, continuation);
                    this.$isLongPressHandlingEnabled = mutableStateFlow;
                    this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03011(this.$isLongPressHandlingEnabled, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$isLongPressHandlingEnabled;
                        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                        C03021 c03021 = new C03021(0);
                        c03021.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c03021, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function3 {
                final /* synthetic */ FalsingManager $falsingManager;
                final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
                final /* synthetic */ Function2 $onSingleTap;
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3$2, reason: invalid class name */
                /* loaded from: classes3.dex */
                public final class AnonymousClass2 implements TouchHandlingView.Listener {
                    public /* synthetic */ FalsingManager $falsingManager;
                    public /* synthetic */ Function2 $onSingleTap;
                    public /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;

                    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
                    public final void onDoubleTapDetected(View view) {
                        if (this.$falsingManager.isFalseDoubleTap()) {
                            return;
                        }
                        this.$viewModel.onDoubleClick();
                    }

                    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
                    public final void onLongPressDetected(View view, int i, int i2) {
                        if (this.$falsingManager.isFalseLongTap(1)) {
                            return;
                        }
                        this.$viewModel.onLongPress();
                    }

                    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
                    public final void onSingleTapDetected(View view, int i, int i2) {
                        if (this.$falsingManager.isFalseTap(1)) {
                            return;
                        }
                        this.$onSingleTap.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3$3, reason: invalid class name and collision with other inner class name */
                final class C03033 extends SuspendLambda implements Function2 {
                    final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                    final /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03033(KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel, UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = keyguardTouchHandlingViewModel;
                        this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03033(this.$viewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03033) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow accessibilityOverlayBoundsWhenListeningForUdfps = this.$viewModel.getAccessibilityOverlayBoundsWhenListeningForUdfps();
                            UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                            C03011.C03021 c03021 = new C03011.C03021(i2);
                            c03021.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (accessibilityOverlayBoundsWhenListeningForUdfps.collect(c03021, this) == coroutine_suspended) {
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
                public AnonymousClass3(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, MutableStateFlow mutableStateFlow, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
                    super(3, continuation);
                    this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                    this.$isLongPressHandlingEnabled = mutableStateFlow;
                    this.$falsingManager = falsingManager;
                    this.$onSingleTap = function2;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$view, this.$isLongPressHandlingEnabled, this.$falsingManager, this.$onSingleTap, (Continuation) obj3);
                    anonymousClass3.L$0 = (CoroutineScope) obj;
                    anonymousClass3.L$1 = (KeyguardTouchHandlingViewModel) obj2;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = (KeyguardTouchHandlingViewModel) this.L$1;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                        MutableStateFlow mutableStateFlow = this.$isLongPressHandlingEnabled;
                        KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 = new KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0();
                        keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$0 = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                        keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$1 = keyguardTouchHandlingViewModel;
                        keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$2 = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        SnapshotViewBindingKt.setSnapshotBinding(udfpsAccessibilityOverlayOverlappingTouchHandlingView, new SnapshotViewBindingKt$$ExternalSyntheticLambda1(), keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0);
                        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView2 = this.$view;
                        FalsingManager falsingManager = this.$falsingManager;
                        Function2 function2 = this.$onSingleTap;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.$falsingManager = falsingManager;
                        anonymousClass2.$viewModel = keyguardTouchHandlingViewModel;
                        anonymousClass2.$onSingleTap = function2;
                        VarHandle.storeStoreFence();
                        udfpsAccessibilityOverlayOverlappingTouchHandlingView2.setListener(anonymousClass2);
                        BuildersKt.launch$default(coroutineScope, null, null, new C03033(keyguardTouchHandlingViewModel, this.$view, null), 3);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(keyguardTouchHandlingViewModel);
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03001(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, MutableStateFlow mutableStateFlow, KeyguardTouchHandlingViewModel.Factory factory, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                this.$isLongPressHandlingEnabled = mutableStateFlow;
                this.$viewModelFactory = factory;
                this.$falsingManager = falsingManager;
                this.$onSingleTap = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03001 c03001 = new C03001(this.$view, this.$isLongPressHandlingEnabled, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, continuation);
                c03001.L$0 = obj;
                return c03001;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03001) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardTouchViewBinder#viewModel.isLongPressHandlingEnabled", null, null, new C03011(this.$isLongPressHandlingEnabled, this.$view, null), 6);
                    UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                    WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
                    KeyguardTouchHandlingViewModel.Factory factory = this.$viewModelFactory;
                    KeyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0 keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new KeyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0();
                    keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = factory;
                    VarHandle.storeStoreFence();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(udfpsAccessibilityOverlayOverlappingTouchHandlingView, this.$isLongPressHandlingEnabled, this.$falsingManager, this.$onSingleTap, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (SysUiViewModelKt.viewModel(udfpsAccessibilityOverlayOverlappingTouchHandlingView, "KeyguardTouchViewBinderViewModel", windowLifecycleState, keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0, anonymousClass3, this) == coroutine_suspended) {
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
        public AnonymousClass1(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, KeyguardTouchHandlingViewModel.Factory factory, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
            this.$viewModelFactory = factory;
            this.$falsingManager = falsingManager;
            this.$onSingleTap = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
                Lifecycle.State state = Lifecycle.State.STARTED;
                C03001 c03001 = new C03001(this.$view, MutableStateFlow, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.L$1 = SpillingKt.nullOutSpilledVariable(MutableStateFlow);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03001, this) == coroutine_suspended) {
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

    public static final void bind(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, KeyguardTouchHandlingViewModel.Factory factory, Function2 function2, FalsingManager falsingManager) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsAccessibilityOverlayOverlappingTouchHandlingView, Dispatchers.getMain().getImmediate(), new AnonymousClass1(udfpsAccessibilityOverlayOverlappingTouchHandlingView, factory, falsingManager, function2, null), 2);
    }
}
