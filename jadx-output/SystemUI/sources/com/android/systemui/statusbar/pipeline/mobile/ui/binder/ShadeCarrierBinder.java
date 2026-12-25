package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import com.android.systemui.util.AutoMarqueeTextView;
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
/* loaded from: classes7.dex */
public final class ShadeCarrierBinder {
    public static final ShadeCarrierBinder INSTANCE = new ShadeCarrierBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AutoMarqueeTextView $carrierTextView;
        final /* synthetic */ ShadeCarrierGroupMobileIconViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05221 extends SuspendLambda implements Function2 {
            final /* synthetic */ AutoMarqueeTextView $carrierTextView;
            final /* synthetic */ ShadeCarrierGroupMobileIconViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05231 extends SuspendLambda implements Function2 {
                final /* synthetic */ AutoMarqueeTextView $carrierTextView;
                final /* synthetic */ ShadeCarrierGroupMobileIconViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C05241 implements FlowCollector {
                    public /* synthetic */ AutoMarqueeTextView $carrierTextView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$carrierTextView.setText((String) obj);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05231(ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel, AutoMarqueeTextView autoMarqueeTextView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = shadeCarrierGroupMobileIconViewModel;
                    this.$carrierTextView = autoMarqueeTextView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05231(this.$viewModel, this.$carrierTextView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow carrierName = this.$viewModel.getCarrierName();
                        AutoMarqueeTextView autoMarqueeTextView = this.$carrierTextView;
                        C05241 c05241 = new C05241();
                        c05241.$carrierTextView = autoMarqueeTextView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (carrierName.collect(c05241, this) == coroutine_suspended) {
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
            public C05221(ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel, AutoMarqueeTextView autoMarqueeTextView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = shadeCarrierGroupMobileIconViewModel;
                this.$carrierTextView = autoMarqueeTextView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05221 c05221 = new C05221(this.$viewModel, this.$carrierTextView, continuation);
                c05221.L$0 = obj;
                return c05221;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05221) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05231(this.$viewModel, this.$carrierTextView, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel, AutoMarqueeTextView autoMarqueeTextView, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = shadeCarrierGroupMobileIconViewModel;
            this.$carrierTextView = autoMarqueeTextView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$carrierTextView, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.STARTED;
                C05221 c05221 = new C05221(this.$viewModel, this.$carrierTextView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05221, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder$bind$2, reason: invalid class name */
    public final class AnonymousClass2 implements ShadeCarrierBinding {
        public /* synthetic */ AutoMarqueeTextView $carrierTextView;

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinding
        public void setTextAppearance(int i) {
            this.$carrierTextView.setTextAppearance(i);
        }
    }

    public static final ShadeCarrierBinding bind(AutoMarqueeTextView autoMarqueeTextView, ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel) {
        autoMarqueeTextView.setVisibility(0);
        RepeatWhenAttachedKt.repeatWhenAttached$default(autoMarqueeTextView, null, new AnonymousClass1(shadeCarrierGroupMobileIconViewModel, autoMarqueeTextView, null), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$carrierTextView = autoMarqueeTextView;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }
}
