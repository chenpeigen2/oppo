package com.android.systemui.keyguard.ui.binder;

import android.content.res.Resources;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $alpha;
    final /* synthetic */ int $blurRadius;
    final /* synthetic */ ImageView $button;
    final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
    final /* synthetic */ float $cornerRadius;
    final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    final /* synthetic */ Function1 $messageDisplayer;
    final /* synthetic */ LaunchableImageView $view;
    final /* synthetic */ Flow $viewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $alpha;
        final /* synthetic */ ImageView $button;
        final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
        final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
        final /* synthetic */ Function1 $messageDisplayer;
        final /* synthetic */ LaunchableImageView $view;
        final /* synthetic */ Flow $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C02771 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $button;
            final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
            final /* synthetic */ Function1 $messageDisplayer;
            final /* synthetic */ Flow $viewModel;
            int label;
            final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02781 implements FlowCollector {
                public /* synthetic */ ImageView $button;
                public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
                public /* synthetic */ Function1 $messageDisplayer;
                public /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    KeyguardQuickAffordanceViewBinder.access$updateButton(this.this$0, this.$button, (KeyguardQuickAffordanceViewModel) obj, this.$hapticsViewModel, this.$messageDisplayer);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02771(Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = flow;
                this.this$0 = keyguardQuickAffordanceViewBinder;
                this.$button = imageView;
                this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                this.$messageDisplayer = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02771(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel;
                    KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.this$0;
                    ImageView imageView = this.$button;
                    KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.$hapticsViewModel;
                    Function1 function1 = this.$messageDisplayer;
                    C02781 c02781 = new C02781();
                    c02781.this$0 = keyguardQuickAffordanceViewBinder;
                    c02781.$button = imageView;
                    c02781.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                    c02781.$messageDisplayer = function1;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c02781, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $alpha;
            final /* synthetic */ ImageView $button;
            final /* synthetic */ Flow $viewModel;
            int label;
            final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, Flow flow, Flow flow2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardQuickAffordanceViewBinder;
                this.$button = imageView;
                this.$viewModel = flow;
                this.$alpha = flow2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$button, this.$viewModel, this.$alpha, continuation);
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
                    KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.this$0;
                    ImageView imageView = this.$button;
                    Flow flow = this.$viewModel;
                    Flow flow2 = this.$alpha;
                    this.label = 1;
                    keyguardQuickAffordanceViewBinder.getClass();
                    KeyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1 keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1();
                    keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1.$this_unsafeTransform$inlined = flow;
                    VarHandle.storeStoreFence();
                    Flow flowCombine = FlowKt.combine(keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1, flow2, new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$3(keyguardQuickAffordanceViewBinder, null));
                    KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 keyguardQuickAffordanceViewBinder$updateButtonAlpha$4 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4(0);
                    keyguardQuickAffordanceViewBinder$updateButtonAlpha$4.$view = imageView;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowCombine.collect(keyguardQuickAffordanceViewBinder$updateButtonAlpha$4, this);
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $button;
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(MutableStateFlow mutableStateFlow, ImageView imageView, Continuation continuation) {
                super(2, continuation);
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$button = imageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$configurationBasedDimensions, this.$button, continuation);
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
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    ImageView imageView = this.$button;
                    KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 keyguardQuickAffordanceViewBinder$updateButtonAlpha$4 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4(1);
                    keyguardQuickAffordanceViewBinder$updateButtonAlpha$4.$view = imageView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (mutableStateFlow.collect(keyguardQuickAffordanceViewBinder$updateButtonAlpha$4, this) == coroutine_suspended) {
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
        public AnonymousClass1(Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Flow flow2, MutableStateFlow mutableStateFlow, LaunchableImageView launchableImageView, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = flow;
            this.this$0 = keyguardQuickAffordanceViewBinder;
            this.$button = imageView;
            this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
            this.$messageDisplayer = function1;
            this.$alpha = flow2;
            this.$configurationBasedDimensions = mutableStateFlow;
            this.$view = launchableImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, this.$view, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02771(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$button, this.$viewModel, this.$alpha, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$configurationBasedDimensions, this.$button, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(LaunchableImageView launchableImageView, float f, int i, Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Flow flow2, MutableStateFlow mutableStateFlow, Continuation continuation) {
        super(3, continuation);
        this.$view = launchableImageView;
        this.$cornerRadius = f;
        this.$blurRadius = i;
        this.$viewModel = flow;
        this.this$0 = keyguardQuickAffordanceViewBinder;
        this.$button = imageView;
        this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
        this.$messageDisplayer = function1;
        this.$alpha = flow2;
        this.$configurationBasedDimensions = mutableStateFlow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1 keyguardQuickAffordanceViewBinder$bind$disposableHandle$1 = new KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(this.$view, this.$cornerRadius, this.$blurRadius, this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, (Continuation) obj3);
        keyguardQuickAffordanceViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return keyguardQuickAffordanceViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, this.$view, null);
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
