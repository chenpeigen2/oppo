package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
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
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UdfpsTouchOverlayBinder {
    public static final UdfpsTouchOverlayBinder INSTANCE = new UdfpsTouchOverlayBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
        final /* synthetic */ UdfpsTouchOverlay $view;
        final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C01231 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
            final /* synthetic */ UdfpsTouchOverlay $view;
            final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01241 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
                final /* synthetic */ UdfpsTouchOverlay $view;
                final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C01251 implements FlowCollector {
                    public /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
                    public /* synthetic */ UdfpsTouchOverlay $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                        UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                        if (udfpsOverlayInteractor != null) {
                            Log.d("UdfpsTouchOverlayBinder", "[" + udfpsTouchOverlay + "]: update shouldHandleTouches=" + zBooleanValue);
                        } else {
                            Log.d("UdfpsTouchOverlayBinder", "[" + udfpsTouchOverlay + "]: update isVisible=" + zBooleanValue);
                        }
                        udfpsTouchOverlay.setVisibility(!zBooleanValue ? 4 : 0);
                        if (udfpsOverlayInteractor != null) {
                            udfpsOverlayInteractor.setHandleTouches(zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01241(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = udfpsTouchOverlayViewModel;
                    this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                    this.$view = udfpsTouchOverlay;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01241(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow shouldHandleTouches = this.$viewModel.getShouldHandleTouches();
                        UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                        UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                        C01251 c01251 = new C01251();
                        c01251.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                        c01251.$view = udfpsTouchOverlay;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shouldHandleTouches.collect(c01251, this) == coroutine_suspended) {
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
            public C01231(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = udfpsTouchOverlayViewModel;
                this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                this.$view = udfpsTouchOverlay;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01231 c01231 = new C01231(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, continuation);
                c01231.L$0 = obj;
                return c01231;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01241(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, null), 7);
                UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                UdfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0 udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0 = new UdfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0();
                udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = udfpsOverlayInteractor;
                udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = udfpsTouchOverlay;
                VarHandle.storeStoreFence();
                jobLaunchTraced$default.invokeOnCompletion(udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = udfpsTouchOverlayViewModel;
            this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
            this.$view = udfpsTouchOverlay;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, (Continuation) obj3);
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
                C01231 c01231 = new C01231(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01231, this) == coroutine_suspended) {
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

    public static final void bind(UdfpsTouchOverlay udfpsTouchOverlay, UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsTouchOverlay, null, new AnonymousClass1(udfpsTouchOverlayViewModel, udfpsOverlayInteractor, udfpsTouchOverlay, null), 3);
    }
}
