package com.android.systemui.smartspace.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.smartspace.ui.viewmodel.SmartspaceViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceViewBinder {
    public static final SmartspaceViewBinder INSTANCE = new SmartspaceViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function0 $refreshInvoker;
        final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
        final /* synthetic */ SmartspaceViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C04401 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0 $refreshInvoker;
            final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
            final /* synthetic */ SmartspaceViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C04411 extends SuspendLambda implements Function2 {
                final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
                final /* synthetic */ SmartspaceViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C04421 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $smartspaceView;

                    public /* synthetic */ C04421(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((BcSmartspaceDataPlugin.SmartspaceView) this.$smartspaceView).setScreenOn(((Boolean) obj).booleanValue());
                                break;
                            default:
                                ((Number) obj).longValue();
                                ((Function0) this.$smartspaceView).invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04411(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = smartspaceViewModel;
                    this.$smartspaceView = smartspaceView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04411(this.$viewModel, this.$smartspaceView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04411) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsAwake = this.$viewModel.isAwake();
                        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = this.$smartspaceView;
                        C04421 c04421 = new C04421(0);
                        c04421.$smartspaceView = smartspaceView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsAwake.collect(c04421, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function0 $refreshInvoker;
                final /* synthetic */ SmartspaceViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(SmartspaceViewModel smartspaceViewModel, Function0 function0, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = smartspaceViewModel;
                    this.$refreshInvoker = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$refreshInvoker, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow aodTimeTick = this.$viewModel.getAodTimeTick();
                        Function0 function0 = this.$refreshInvoker;
                        C04411.C04421 c04421 = new C04411.C04421(i2);
                        c04421.$smartspaceView = function0;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (aodTimeTick.collect(c04421, this) == coroutine_suspended) {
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
            public C04401(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Function0 function0, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = smartspaceViewModel;
                this.$smartspaceView = smartspaceView;
                this.$refreshInvoker = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04401 c04401 = new C04401(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, continuation);
                c04401.L$0 = obj;
                return c04401;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04401) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04411(this.$viewModel, this.$smartspaceView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$refreshInvoker, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Function0 function0, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = smartspaceViewModel;
            this.$smartspaceView = smartspaceView;
            this.$refreshInvoker = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, (Continuation) obj3);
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
                C04401 c04401 = new C04401(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04401, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Function0 function0, SmartspaceViewModel smartspaceViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default((View) smartspaceView, null, new AnonymousClass1(smartspaceViewModel, smartspaceView, function0, null), 3);
    }
}
