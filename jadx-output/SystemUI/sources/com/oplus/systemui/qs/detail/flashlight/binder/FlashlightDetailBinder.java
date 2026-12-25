package com.oplus.systemui.qs.detail.flashlight.binder;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode;
import com.oplus.systemui.qs.detail.flashlight.ProgressSyncState;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightDetailBinder {
    public static final FlashlightDetailBinder INSTANCE = new FlashlightDetailBinder();
    private static final String TAG = "FlashlightDetailBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ OplusQSFlashlightDetailView $rootView;
        final /* synthetic */ FlashlightDetailViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C08381 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSFlashlightDetailView $rootView;
            final /* synthetic */ FlashlightDetailViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08391 extends SuspendLambda implements Function2 {
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08391(FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08391(this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        this.label = 1;
                        flashlightDetailBinder.getClass();
                        Object objCollect = FlowKt.collect(FlowConflatedKt.conflatedCallbackFlow(new FlashlightDetailBinder$collectLifecycleState$2(flashlightDetailViewModel, null)), this);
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFlashlightDetailView $rootView;
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                    this.$rootView = oplusQSFlashlightDetailView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$rootView, this.$viewModel, continuation);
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
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.$rootView;
                        this.label = 1;
                        flashlightDetailBinder.getClass();
                        Object objCollect = FlowKt.collect(FlowConflatedKt.conflatedCallbackFlow(new FlashlightDetailBinder$bindCardStructureCallback$2(oplusQSFlashlightDetailView, flashlightDetailViewModel, null)), this);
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFlashlightDetailView $rootView;
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                    this.$rootView = oplusQSFlashlightDetailView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$rootView, this.$viewModel, continuation);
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
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.$rootView;
                        this.label = 1;
                        if (FlashlightDetailBinder.access$collectFlashlightEnabled(flashlightDetailBinder, flashlightDetailViewModel, oplusQSFlashlightDetailView, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFlashlightDetailView $rootView;
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                    this.$rootView = oplusQSFlashlightDetailView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$rootView, this.$viewModel, continuation);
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
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.$rootView;
                        this.label = 1;
                        flashlightDetailBinder.getClass();
                        Flow restrictTip = flashlightDetailViewModel.getRestrictTip();
                        FlashlightDetailBinder$collectRestrictTip$2 flashlightDetailBinder$collectRestrictTip$2 = new FlashlightDetailBinder$collectRestrictTip$2(0);
                        flashlightDetailBinder$collectRestrictTip$2.$view = oplusQSFlashlightDetailView;
                        VarHandle.storeStoreFence();
                        Object objCollect = restrictTip.collect(flashlightDetailBinder$collectRestrictTip$2, this);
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, continuation);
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
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        this.label = 1;
                        flashlightDetailBinder.getClass();
                        Flow verticalMaxProgress = flashlightDetailViewModel.getVerticalMaxProgress();
                        FlashlightDetailBinder$collectRestrictTip$2 flashlightDetailBinder$collectRestrictTip$2 = new FlashlightDetailBinder$collectRestrictTip$2(3);
                        flashlightDetailBinder$collectRestrictTip$2.$view = flashlightDetailViewModel;
                        VarHandle.storeStoreFence();
                        Object objCollect = verticalMaxProgress.collect(flashlightDetailBinder$collectRestrictTip$2, this);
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFlashlightDetailView $rootView;
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                    this.$rootView = oplusQSFlashlightDetailView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$rootView, this.$viewModel, continuation);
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
                        FlashlightDetailBinder flashlightDetailBinder = FlashlightDetailBinder.INSTANCE;
                        FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
                        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.$rootView;
                        this.label = 1;
                        if (FlashlightDetailBinder.access$collectLevelSyncState(flashlightDetailBinder, flashlightDetailViewModel, oplusQSFlashlightDetailView, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$bind$1$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ FlashlightDetailViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = flashlightDetailViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, continuation);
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
                        Flow unblockLevelCallback = this.$viewModel.getUnblockLevelCallback();
                        this.label = 1;
                        if (FlowKt.collect(unblockLevelCallback, this) == coroutine_suspended) {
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
            public C08381(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = flashlightDetailViewModel;
                this.$rootView = oplusQSFlashlightDetailView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08381 c08381 = new C08381(this.$rootView, this.$viewModel, continuation);
                c08381.L$0 = obj;
                return c08381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C08391(this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$rootView, this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$rootView, this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$rootView, this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$rootView, this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlashlightDetailViewModel.Factory factory, OplusQSFlashlightDetailView oplusQSFlashlightDetailView, Continuation continuation) {
            super(3, continuation);
            this.$viewModelFactory = factory;
            this.$rootView = oplusQSFlashlightDetailView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModelFactory, this.$rootView, (Continuation) obj3);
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
                FlashlightDetailViewModel flashlightDetailViewModelCreate = this.$viewModelFactory.create();
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08381 c08381 = new C08381(this.$rootView, flashlightDetailViewModelCreate, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.L$1 = SpillingKt.nullOutSpilledVariable(flashlightDetailViewModelCreate);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08381, this) == coroutine_suspended) {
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
    public static final java.lang.Object access$collectFlashlightEnabled(com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder r4, com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel r5, com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectFlashlightEnabled$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectFlashlightEnabled$1 r0 = (com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectFlashlightEnabled$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectFlashlightEnabled$1 r0 = new com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectFlashlightEnabled$1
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
            com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView r5 = (com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView) r5
            java.lang.Object r5 = r0.L$0
            com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel r5 = (com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L61
        L3b:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.flow.StateFlow r4 = r5.getFlashlightEnabled()
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectRestrictTip$2 r1 = new com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectRestrictTip$2
            r1.<init>(r3)
            r1.$view = r6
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder.access$collectFlashlightEnabled(com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder, com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel, com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectLevelSyncState(com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder r5, com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel r6, com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectLevelSyncState$1
            if (r0 == 0) goto L16
            r0 = r8
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectLevelSyncState$1 r0 = (com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectLevelSyncState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectLevelSyncState$1 r0 = new com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectLevelSyncState$1
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r5 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r2
        L2f:
            java.lang.Object r6 = r0.L$1
            com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView r6 = (com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView) r6
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel r6 = (com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L62
        L3b:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.StateFlow r5 = r6.getProgressSyncState()
            com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectRestrictTip$2 r1 = new com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder$collectRestrictTip$2
            r4 = 2
            r1.<init>(r4)
            r1.$view = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r5 = r5.collect(r1, r0)
            if (r5 != r8) goto L62
            return r8
        L62:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder.access$collectLevelSyncState(com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder, com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel, com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$rebindCardAndResyncUi(FlashlightDetailBinder flashlightDetailBinder, FlashlightDetailViewModel flashlightDetailViewModel, OplusQSFlashlightDetailView oplusQSFlashlightDetailView) {
        flashlightDetailBinder.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightDetailBinder-->rebindCardAndResyncUi");
        }
        View viewFindViewById = oplusQSFlashlightDetailView.findViewById(R.id.flashlight_card);
        if (viewFindViewById != null) {
            flashlightDetailViewModel.reattachCard(viewFindViewById);
        }
        oplusQSFlashlightDetailView.renderSwitchState(((Boolean) flashlightDetailViewModel.getFlashlightEnabled().getValue()).booleanValue());
        oplusQSFlashlightDetailView.renderRestrictSecondaryText(flashlightDetailViewModel.currentRestrictTip());
        ProgressSyncState progressSyncState = (ProgressSyncState) flashlightDetailViewModel.getProgressSyncState().getValue();
        oplusQSFlashlightDetailView.applyProgressToUi(progressSyncState.getHorizontalProgress(), progressSyncState.getVerticalProgress(), ProgressRenderMode.Immediate.INSTANCE);
        View viewFindViewById2 = oplusQSFlashlightDetailView.findViewById(R.id.flashlight_card);
        if (viewFindViewById2 == null) {
            return;
        }
        FlashlightDetailBinder$updateAccessibilityState$1 flashlightDetailBinder$updateAccessibilityState$1 = new FlashlightDetailBinder$updateAccessibilityState$1();
        flashlightDetailBinder$updateAccessibilityState$1.$card = viewFindViewById2;
        flashlightDetailBinder$updateAccessibilityState$1.$viewModel = flashlightDetailViewModel;
        VarHandle.storeStoreFence();
        viewFindViewById2.post(flashlightDetailBinder$updateAccessibilityState$1);
    }

    public final DisposableHandle bind(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel.Factory factory) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(oplusQSFlashlightDetailView, Dispatchers.getMain().getImmediate(), new AnonymousClass1(factory, oplusQSFlashlightDetailView, null), 2);
    }
}
