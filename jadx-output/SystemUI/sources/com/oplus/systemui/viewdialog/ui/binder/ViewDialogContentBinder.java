package com.oplus.systemui.viewdialog.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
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
import okio.Path$$ExternalSyntheticBUOutline0;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogContentBinder {
    private static final String TAG = "ViewDialogContentBinder";
    public static final ViewDialogContentBinder INSTANCE = new ViewDialogContentBinder();
    public static final IOplusGcSupressionExt gcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ViewDialogAdapter $adapter;
        final /* synthetic */ ViewDialogContainerViewModel $containerViewModel;
        final /* synthetic */ View $content;
        final /* synthetic */ ViewDialogContentViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C10031 extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewDialogAdapter $adapter;
            final /* synthetic */ ViewDialogContainerViewModel $containerViewModel;
            final /* synthetic */ View $content;
            final /* synthetic */ ViewDialogContentViewModel.Factory $viewModelFactory;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C10041 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewDialogAnimationManager $animationManager;
                final /* synthetic */ View $content;
                final /* synthetic */ ViewDialogContentViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10041(View view, ViewDialogAnimationManager viewDialogAnimationManager, ViewDialogContentViewModel viewDialogContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$content = view;
                    this.$animationManager = viewDialogAnimationManager;
                    this.$viewModel = viewDialogContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C10041(this.$content, this.$animationManager, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C10041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ViewDialogContentBinder viewDialogContentBinder = ViewDialogContentBinder.INSTANCE;
                        View view = this.$content;
                        ViewDialogAnimationManager viewDialogAnimationManager = this.$animationManager;
                        ViewDialogContentViewModel viewDialogContentViewModel = this.$viewModel;
                        this.label = 1;
                        viewDialogContentBinder.getClass();
                        Object objCollect = FlowKt.collect(FlowConflatedKt.conflatedCallbackFlow(new ViewDialogContentBinder$collectViewLifecycle$2(view, viewDialogAnimationManager, viewDialogContentViewModel, null)), this);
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewDialogAnimationManager $animationManager;
                final /* synthetic */ ViewDialogContentViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(ViewDialogAnimationManager viewDialogAnimationManager, ViewDialogContentViewModel viewDialogContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$animationManager = viewDialogAnimationManager;
                    this.$viewModel = viewDialogContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$animationManager, this.$viewModel, continuation);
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
                        ViewDialogContentBinder viewDialogContentBinder = ViewDialogContentBinder.INSTANCE;
                        ViewDialogAnimationManager viewDialogAnimationManager = this.$animationManager;
                        ViewDialogContentViewModel viewDialogContentViewModel = this.$viewModel;
                        this.label = 1;
                        if (ViewDialogContentBinder.access$collectDismissDialogEvent(viewDialogContentBinder, viewDialogAnimationManager, viewDialogContentViewModel, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewDialogContentViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(ViewDialogContentViewModel viewDialogContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = viewDialogContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, continuation);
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
                        ViewDialogContentBinder viewDialogContentBinder = ViewDialogContentBinder.INSTANCE;
                        ViewDialogContentViewModel viewDialogContentViewModel = this.$viewModel;
                        this.label = 1;
                        viewDialogContentBinder.getClass();
                        Object objCollect = FlowKt.collect(viewDialogContentViewModel.getBackActionHandler(), this);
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
            /* renamed from: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewDialogAnimationManager $animationManager;
                final /* synthetic */ ViewDialogContentViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(ViewDialogAnimationManager viewDialogAnimationManager, ViewDialogContentViewModel viewDialogContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$animationManager = viewDialogAnimationManager;
                    this.$viewModel = viewDialogContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$animationManager, this.$viewModel, continuation);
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
                        ViewDialogContentBinder viewDialogContentBinder = ViewDialogContentBinder.INSTANCE;
                        ViewDialogAnimationManager viewDialogAnimationManager = this.$animationManager;
                        ViewDialogContentViewModel viewDialogContentViewModel = this.$viewModel;
                        this.label = 1;
                        if (ViewDialogContentBinder.access$collectCancelAnimationEvent(viewDialogContentBinder, viewDialogAnimationManager, viewDialogContentViewModel, this) == coroutine_suspended) {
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
            public C10031(ViewDialogAdapter viewDialogAdapter, View view, ViewDialogContentViewModel.Factory factory, ViewDialogContainerViewModel viewDialogContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$adapter = viewDialogAdapter;
                this.$content = view;
                this.$viewModelFactory = factory;
                this.$containerViewModel = viewDialogContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C10031 c10031 = new C10031(this.$adapter, this.$content, this.$viewModelFactory, this.$containerViewModel, continuation);
                c10031.L$0 = obj;
                return c10031;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C10031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                ViewDialogAnimationManager viewDialogAnimationManagerCreateAnimationManager = this.$adapter.createAnimationManager(this.$content);
                if (viewDialogAnimationManagerCreateAnimationManager == null) {
                    viewDialogAnimationManagerCreateAnimationManager = new DetailAnimationManager(this.$content);
                }
                ViewDialogContentViewModel viewDialogContentViewModelCreate = this.$viewModelFactory.create(coroutineScope, this.$adapter, this.$containerViewModel, ViewDialogContentBinder.gcSupressionExt);
                BuildersKt.launch$default(coroutineScope, null, null, new C10041(this.$content, viewDialogAnimationManagerCreateAnimationManager, viewDialogContentViewModelCreate, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(viewDialogAnimationManagerCreateAnimationManager, viewDialogContentViewModelCreate, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(viewDialogContentViewModelCreate, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(viewDialogAnimationManagerCreateAnimationManager, viewDialogContentViewModelCreate, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewDialogAdapter viewDialogAdapter, View view, ViewDialogContentViewModel.Factory factory, ViewDialogContainerViewModel viewDialogContainerViewModel, Continuation continuation) {
            super(3, continuation);
            this.$adapter = viewDialogAdapter;
            this.$content = view;
            this.$viewModelFactory = factory;
            this.$containerViewModel = viewDialogContainerViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adapter, this.$content, this.$viewModelFactory, this.$containerViewModel, (Continuation) obj3);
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
                C10031 c10031 = new C10031(this.$adapter, this.$content, this.$viewModelFactory, this.$containerViewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c10031, this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectCancelAnimationEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder r4, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager r5, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$1 r0 = (com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$1 r0 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$1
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
            com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel r5 = (com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel) r5
            java.lang.Object r5 = r0.L$0
            com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager r5 = (com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L61
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.SharedFlow r4 = r6.getCancelAnimationActionEvent()
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$2 r1 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectCancelAnimationEvent$2
            r1.<init>()
            r1.$animationManager = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r4 = r4.collect(r1, r0)
            if (r4 != r7) goto L61
            return r7
        L61:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder.access$collectCancelAnimationEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectDismissDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder r4, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager r5, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$1 r0 = (com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$1 r0 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$1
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
            com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel r5 = (com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel) r5
            java.lang.Object r5 = r0.L$0
            com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager r5 = (com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L63
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.SharedFlow r4 = r6.getDismissDialogEvent()
            com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$2 r1 = new com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder$collectDismissDialogEvent$2
            r1.<init>()
            r1.$viewModel = r6
            r1.$animationManager = r5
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder.access$collectDismissDialogEvent(com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager, com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final DisposableHandle bind(View view, ViewDialogAdapter viewDialogAdapter, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "bind: viewTag=" + viewDialogAdapter.getViewTag() + ", content=" + view, null, 8);
        view.setVisibility(4);
        return RepeatWhenAttachedKt.repeatWhenAttached$default(view, Dispatchers.getMain().getImmediate(), new AnonymousClass1(viewDialogAdapter, view, factory, viewDialogContainerViewModel, null), 2);
    }
}
