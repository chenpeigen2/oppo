package com.android.systemui.window.ui;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.window.shared.model.BlurEffect;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowRootViewBinder {
    public static final WindowRootViewBinder INSTANCE = new WindowRootViewBinder();
    private static final String TAG = "WindowRootViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ BlurChoreographer $blurChoreographer;
        final /* synthetic */ WindowRootView $view;
        final /* synthetic */ WindowRootViewModel.Factory $viewModelFactory;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            final /* synthetic */ BlurChoreographer $blurChoreographer;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C06261 extends SuspendLambda implements Function2 {
                final /* synthetic */ BlurChoreographer $blurChoreographer;
                final /* synthetic */ WindowRootViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$1$1, reason: invalid class name and collision with other inner class name */
                public final class C06271 implements FlowCollector {
                    public /* synthetic */ BlurChoreographer $blurChoreographer;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C06271(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.$blurChoreographer.setPersistentEarlyWakeup(((Boolean) obj).booleanValue());
                                break;
                            default:
                                Pair pair = (Pair) obj;
                                this.$blurChoreographer.applyBlur(new BlurEffect(((Number) pair.component1()).floatValue(), ((Number) pair.component2()).floatValue()));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06261(WindowRootViewModel windowRootViewModel, BlurChoreographer blurChoreographer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = windowRootViewModel;
                    this.$blurChoreographer = blurChoreographer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06261(this.$viewModel, this.$blurChoreographer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06261) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsPersistentEarlyWakeupRequired = this.$viewModel.isPersistentEarlyWakeupRequired();
                        BlurChoreographer blurChoreographer = this.$blurChoreographer;
                        C06271 c06271 = new C06271(0);
                        c06271.$blurChoreographer = blurChoreographer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsPersistentEarlyWakeupRequired.collect(c06271, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$2, reason: invalid class name and collision with other inner class name */
            final class C06282 extends SuspendLambda implements Function2 {
                final /* synthetic */ BlurChoreographer $blurChoreographer;
                final /* synthetic */ WindowRootViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$2$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxFloat(((Number) obj).floatValue()), Boxing.boxFloat(((Number) obj2).floatValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06282(WindowRootViewModel windowRootViewModel, BlurChoreographer blurChoreographer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = windowRootViewModel;
                    this.$blurChoreographer = blurChoreographer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06282(this.$viewModel, this.$blurChoreographer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06282) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getBlurRadius(), this.$viewModel.getBlurScale(), AnonymousClass3.INSTANCE);
                        WindowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1 windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1 = new WindowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1();
                        windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowCombine;
                        VarHandle.storeStoreFence();
                        BlurChoreographer blurChoreographer = this.$blurChoreographer;
                        C06261.C06271 c06271 = new C06261.C06271(i2);
                        c06271.$blurChoreographer = blurChoreographer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1.collect(c06271, this) == coroutine_suspended) {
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
            public AnonymousClass2(BlurChoreographer blurChoreographer, Continuation continuation) {
                super(3, continuation);
                this.$blurChoreographer = blurChoreographer;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blurChoreographer, (Continuation) obj3);
                anonymousClass2.L$0 = (CoroutineScope) obj;
                anonymousClass2.L$1 = (WindowRootViewModel) obj2;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                WindowRootViewModel windowRootViewModel = (WindowRootViewModel) this.L$1;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        WindowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0 windowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0 = new WindowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0();
                        windowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0.f$0 = windowRootViewModel;
                        VarHandle.storeStoreFence();
                        this.$blurChoreographer.registerOnBlurAppliedListener(windowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0);
                        Log.d(WindowRootViewBinder.TAG, "Launching coroutines that update window root view state");
                        CoroutineTracingKt.launchTraced$default(coroutineScope, "early-wakeup", null, null, new C06261(windowRootViewModel, this.$blurChoreographer, null), 6);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, "WindowBlur", null, null, new C06282(windowRootViewModel, this.$blurChoreographer, null), 6);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(windowRootViewModel);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(windowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0);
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
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    this.$blurChoreographer.clearOnBlurAppliedListener();
                    Log.d(WindowRootViewBinder.TAG, "Wrapped up coroutines that update window root view state");
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WindowRootView windowRootView, WindowRootViewModel.Factory factory, BlurChoreographer blurChoreographer, Continuation continuation) {
            super(3, continuation);
            this.$view = windowRootView;
            this.$viewModelFactory = factory;
            this.$blurChoreographer = blurChoreographer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass1(this.$view, this.$viewModelFactory, this.$blurChoreographer, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Log.d(WindowRootViewBinder.TAG, "Binding root view");
                WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
                WindowRootView windowRootView = this.$view;
                WindowRootViewModel.Factory factory = this.$viewModelFactory;
                WindowRootViewBinder$bind$1$$ExternalSyntheticLambda0 windowRootViewBinder$bind$1$$ExternalSyntheticLambda0 = new WindowRootViewBinder$bind$1$$ExternalSyntheticLambda0();
                windowRootViewBinder$bind$1$$ExternalSyntheticLambda0.f$0 = factory;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blurChoreographer, null);
                this.label = 1;
                if (SysUiViewModelKt.viewModel(windowRootView, "WindowRootViewBinder#bind", windowLifecycleState, windowRootViewBinder$bind$1$$ExternalSyntheticLambda0, anonymousClass2, this) == coroutine_suspended) {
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

    public final void bind(WindowRootView windowRootView, WindowRootViewModel.Factory factory, BlurChoreographer blurChoreographer, CoroutineDispatcher coroutineDispatcher) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(windowRootView, coroutineDispatcher, new AnonymousClass1(windowRootView, factory, blurChoreographer, null), 2);
    }
}
