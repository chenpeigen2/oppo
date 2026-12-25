package com.android.systemui.keyguard.ui.binder;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AccessibilityActionsViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
    final /* synthetic */ AccessibilityActionsViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
        final /* synthetic */ AccessibilityActionsViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C02201 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
            final /* synthetic */ AccessibilityActionsViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02211 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;

                public /* synthetic */ C02211(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$view.setImportantForAccessibility(((Boolean) obj).booleanValue() ? 1 : 2);
                            break;
                        default:
                            this.$view.setOverlappingAccessibilityViewBounds((Rect) obj);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02201(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = accessibilityActionsViewModel;
                this.$view = udfpsAccessibilityOverlayOverlappingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02201(this.$view, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsOnKeyguard = this.$viewModel.isOnKeyguard();
                    UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    C02211 c02211 = new C02211(0);
                    c02211.$view = udfpsAccessibilityOverlayOverlappingView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsOnKeyguard.collect(c02211, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
            final /* synthetic */ AccessibilityActionsViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C02221 implements FlowCollector {
                public /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
                public /* synthetic */ AccessibilityActionsViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    final boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    final UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    final AccessibilityActionsViewModel accessibilityActionsViewModel = this.$viewModel;
                    udfpsAccessibilityOverlayOverlappingView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder.bind.disposableHandle.1.1.2.1.1
                        @Override // android.view.View.AccessibilityDelegate
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                            accessibilityNodeInfo.setLongClickable(true);
                            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, udfpsAccessibilityOverlayOverlappingView.getResources().getString(R.string.lock_screen_settings)));
                            if (zBooleanValue) {
                                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_open_communal_hub, udfpsAccessibilityOverlayOverlappingView.getResources().getString(R.string.accessibility_action_open_communal_hub)));
                            }
                        }

                        @Override // android.view.View.AccessibilityDelegate
                        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                            if (i == 32) {
                                accessibilityActionsViewModel.openCustomizeLockScreen();
                                return true;
                            }
                            if (i != R.id.accessibility_action_open_communal_hub) {
                                return super.performAccessibilityAction(view, i, bundle);
                            }
                            accessibilityActionsViewModel.openCommunalHub();
                            return true;
                        }
                    });
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C02242 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
                final /* synthetic */ AccessibilityActionsViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02242(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = accessibilityActionsViewModel;
                    this.$view = udfpsAccessibilityOverlayOverlappingView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02242(this.$view, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02242) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow accessibilityOverlayBoundsWhenListeningForUdfps = this.$viewModel.getAccessibilityOverlayBoundsWhenListeningForUdfps();
                        UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                        C02201.C02211 c02211 = new C02201.C02211(i2);
                        c02211.$view = udfpsAccessibilityOverlayOverlappingView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (accessibilityOverlayBoundsWhenListeningForUdfps.collect(c02211, this) == coroutine_suspended) {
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
            public AnonymousClass2(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = accessibilityActionsViewModel;
                this.$view = udfpsAccessibilityOverlayOverlappingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$viewModel, continuation);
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
                    Flow flowIsCommunalAvailable = this.$viewModel.isCommunalAvailable();
                    UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    AccessibilityActionsViewModel accessibilityActionsViewModel = this.$viewModel;
                    C02221 c02221 = new C02221();
                    c02221.$view = udfpsAccessibilityOverlayOverlappingView;
                    c02221.$viewModel = accessibilityActionsViewModel;
                    VarHandle.storeStoreFence();
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (flowIsCommunalAvailable.collect(c02221, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02242(this.$view, this.$viewModel, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
            super(2, continuation);
            this.$view = udfpsAccessibilityOverlayOverlappingView;
            this.$viewModel = accessibilityActionsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, continuation);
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
            UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
            udfpsAccessibilityOverlayOverlappingView.setContentDescription(udfpsAccessibilityOverlayOverlappingView.getResources().getString(R.string.accessibility_desc_lock_screen));
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02201(this.$view, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$view, this.$viewModel, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityActionsViewBinder$bind$disposableHandle$1(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
        super(3, continuation);
        this.$view = udfpsAccessibilityOverlayOverlappingView;
        this.$viewModel = accessibilityActionsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AccessibilityActionsViewBinder$bind$disposableHandle$1 accessibilityActionsViewBinder$bind$disposableHandle$1 = new AccessibilityActionsViewBinder$bind$disposableHandle$1(this.$view, this.$viewModel, (Continuation) obj3);
        accessibilityActionsViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return accessibilityActionsViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, null);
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
