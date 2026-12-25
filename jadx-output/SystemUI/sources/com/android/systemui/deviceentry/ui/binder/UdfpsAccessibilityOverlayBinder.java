package com.android.systemui.deviceentry.ui.binder;

import android.annotation.SuppressLint;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsAccessibilityOverlayBinder {
    public static final UdfpsAccessibilityOverlayBinder INSTANCE = new UdfpsAccessibilityOverlayBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ UdfpsAccessibilityOverlay $view;
        final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C01771 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlay $view;
            final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01781 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsAccessibilityOverlay $view;
                final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C01791 implements FlowCollector {
                    public /* synthetic */ UdfpsAccessibilityOverlay $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$view.setVisibility(!((Boolean) obj).booleanValue() ? 4 : 0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01781(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = udfpsAccessibilityOverlayViewModel;
                    this.$view = udfpsAccessibilityOverlay;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01781(this.$view, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01781) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow visible = this.$viewModel.getVisible();
                        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = this.$view;
                        C01791 c01791 = new C01791();
                        c01791.$view = udfpsAccessibilityOverlay;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (visible.collect(c01791, this) == coroutine_suspended) {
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
            public C01771(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = udfpsAccessibilityOverlay;
                this.$viewModel = udfpsAccessibilityOverlayViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01771 c01771 = new C01771(this.$view, this.$viewModel, continuation);
                c01771.L$0 = obj;
                return c01771;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                this.$view.setUdfpsAccessibilityOverlayViewModel(this.$viewModel);
                BuildersKt.launch$default(coroutineScope, null, null, new C01781(this.$view, this.$viewModel, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
            super(3, continuation);
            this.$view = udfpsAccessibilityOverlay;
            this.$viewModel = udfpsAccessibilityOverlayViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, (Continuation) obj3);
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
                C01771 c01771 = new C01771(this.$view, this.$viewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01771, this) == coroutine_suspended) {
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

    @SuppressLint({"ClickableViewAccessibility"})
    public static final void bind(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsAccessibilityOverlay, null, new AnonymousClass1(udfpsAccessibilityOverlay, udfpsAccessibilityOverlayViewModel, null), 3);
    }
}
