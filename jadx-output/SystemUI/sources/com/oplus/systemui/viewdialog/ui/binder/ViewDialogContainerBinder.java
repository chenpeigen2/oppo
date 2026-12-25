package com.oplus.systemui.viewdialog.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogContainerBinder {
    private static final String TAG = "ViewDialogContainerBinder";
    private static final MutableStateFlow _windowInsetsEnabled;
    private static final View.OnApplyWindowInsetsListener windowInsetsDisableListener;
    private static final StateFlow windowInsetsEnabled;
    private static final View.OnApplyWindowInsetsListener windowInsetsListener;
    public static final ViewDialogContainerBinder INSTANCE = new ViewDialogContainerBinder();
    private static final DisposableHandle stubDisposableHandle = ViewDialogContainerBinder$stubDisposableHandle$1.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ViewGroup $container;
        final /* synthetic */ ViewDialogContentViewModel.Factory $contentViewModelFactory;
        final /* synthetic */ ViewDialogContainerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C10011 extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewGroup $container;
            final /* synthetic */ ViewDialogContentViewModel.Factory $contentViewModelFactory;
            final /* synthetic */ ViewDialogContainerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C10021 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $container;
                final /* synthetic */ ViewDialogContainerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10021(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$container = viewGroup;
                    this.$viewModel = viewDialogContainerViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C10021(this.$container, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C10021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ViewDialogContainerBinder viewDialogContainerBinder = ViewDialogContainerBinder.INSTANCE;
                        ViewGroup viewGroup = this.$container;
                        ViewDialogContainerViewModel viewDialogContainerViewModel = this.$viewModel;
                        this.label = 1;
                        viewDialogContainerBinder.getClass();
                        Object objCollect = FlowKt.collect(FlowConflatedKt.conflatedCallbackFlow(new ViewDialogContainerBinder$collectViewLifecycle$2(viewGroup, viewDialogContainerViewModel, null)), this);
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $container;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$container = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$container, continuation);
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
                        ViewDialogContainerBinder viewDialogContainerBinder = ViewDialogContainerBinder.INSTANCE;
                        ViewGroup viewGroup = this.$container;
                        this.label = 1;
                        if (ViewDialogContainerBinder.access$collectInsetsRefresh(viewDialogContainerBinder, viewGroup, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $container;
                final /* synthetic */ ViewDialogContentViewModel.Factory $contentViewModelFactory;
                final /* synthetic */ ViewDialogContainerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory, Continuation continuation) {
                    super(2, continuation);
                    this.$container = viewGroup;
                    this.$viewModel = viewDialogContainerViewModel;
                    this.$contentViewModelFactory = factory;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$container, this.$viewModel, this.$contentViewModelFactory, continuation);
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
                        ViewDialogContainerBinder viewDialogContainerBinder = ViewDialogContainerBinder.INSTANCE;
                        ViewGroup viewGroup = this.$container;
                        ViewDialogContainerViewModel viewDialogContainerViewModel = this.$viewModel;
                        ViewDialogContentViewModel.Factory factory = this.$contentViewModelFactory;
                        this.label = 1;
                        if (ViewDialogContainerBinder.access$collectShowDialogEvent(viewDialogContainerBinder, viewGroup, viewDialogContainerViewModel, factory, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $container;
                final /* synthetic */ ViewDialogContainerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$container = viewGroup;
                    this.$viewModel = viewDialogContainerViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$container, this.$viewModel, continuation);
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
                        ViewDialogContainerBinder viewDialogContainerBinder = ViewDialogContainerBinder.INSTANCE;
                        ViewGroup viewGroup = this.$container;
                        ViewDialogContainerViewModel viewDialogContainerViewModel = this.$viewModel;
                        this.label = 1;
                        if (ViewDialogContainerBinder.access$collectDismissDialogEvent(viewDialogContainerBinder, viewGroup, viewDialogContainerViewModel, this) == coroutine_suspended) {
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
            public C10011(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory, Continuation continuation) {
                super(2, continuation);
                this.$container = viewGroup;
                this.$viewModel = viewDialogContainerViewModel;
                this.$contentViewModelFactory = factory;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C10011 c10011 = new C10011(this.$container, this.$viewModel, this.$contentViewModelFactory, continuation);
                c10011.L$0 = obj;
                return c10011;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C10011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C10021(this.$container, this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$container, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$container, this.$viewModel, this.$contentViewModelFactory, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$container, this.$viewModel, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory, Continuation continuation) {
            super(3, continuation);
            this.$container = viewGroup;
            this.$viewModel = viewDialogContainerViewModel;
            this.$contentViewModelFactory = factory;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$container, this.$viewModel, this.$contentViewModelFactory, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                C10011 c10011 = new C10011(this.$container, this.$viewModel, this.$contentViewModelFactory, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c10011, this) == coroutine_suspended) {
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

    static {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        _windowInsetsEnabled = MutableStateFlow;
        windowInsetsEnabled = FlowKt.asStateFlow(MutableStateFlow);
        windowInsetsListener = ViewDialogContainerBinder$windowInsetsListener$1.INSTANCE;
        windowInsetsDisableListener = ViewDialogContainerBinder$windowInsetsDisableListener$1.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectDismissDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder r4, android.view.ViewGroup r5, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$1 r0 = (com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$1 r0 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L2f
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2f:
            java.lang.Object r5 = r0.L$1
            com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel r5 = (com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel) r5
            java.lang.Object r5 = r0.L$0
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L63
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.MutableSharedFlow r4 = r6.getDismissDialogEvent()
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$2 r1 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectDismissDialogEvent$2
            r1.<init>()
            r1.$container = r5
            r1.$viewModel = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r4 = r4.collect(r1, r0)
            if (r4 != r7) goto L63
            return r7
        L63:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder.access$collectDismissDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder, android.view.ViewGroup, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectInsetsRefresh(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder r4, android.view.ViewGroup r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$1 r0 = (com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$1 r0 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L2f
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2f:
            java.lang.Object r5 = r0.L$0
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L55
        L37:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.StateFlow r4 = com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder.windowInsetsEnabled
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$2 r1 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectInsetsRefresh$2
            r1.<init>()
            r1.$container = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.collect(r1, r0)
            if (r4 != r6) goto L55
            return r6
        L55:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder.access$collectInsetsRefresh(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder, android.view.ViewGroup, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectShowDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder r4, android.view.ViewGroup r5, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel r6, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel.Factory r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$1
            if (r0 == 0) goto L16
            r0 = r8
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$1 r0 = (com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$1 r0 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$1
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L2f
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2f:
            java.lang.Object r5 = r0.L$2
            com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel$Factory r5 = (com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel.Factory) r5
            java.lang.Object r5 = r0.L$1
            com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel r5 = (com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel) r5
            java.lang.Object r5 = r0.L$0
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L6f
        L3f:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.SharedFlow r4 = r6.getShowDialogEvent()
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$2 r1 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder$collectShowDialogEvent$2
            r1.<init>()
            r1.$container = r5
            r1.$viewModel = r6
            r1.$contentViewModelFactory = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r4 = r4.collect(r1, r0)
            if (r4 != r8) goto L6f
            return r8
        L6f:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder.access$collectShowDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder, android.view.ViewGroup, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel$Factory, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final DisposableHandle bind(ViewGroup viewGroup, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory) {
        DisposableHandle disposableHandleRepeatWhenAttached$default;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "bind: container=" + viewGroup, null, 8);
        return (viewGroup == null || (disposableHandleRepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, Dispatchers.getMain().getImmediate(), new AnonymousClass1(viewGroup, viewDialogContainerViewModel, factory, null), 2)) == null) ? stubDisposableHandle : disposableHandleRepeatWhenAttached$default;
    }

    public final StateFlow getWindowInsetsEnabled() {
        return windowInsetsEnabled;
    }
}
