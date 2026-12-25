package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;
import com.android.systemui.log.TouchHandlingViewLogger;
import dagger.Lazy;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AlternateBouncerViewBinder$optionallyAddUdfpsViews$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ TouchHandlingViewLogger $logger;
    final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
    final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
    final /* synthetic */ ConstraintLayout $view;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$optionallyAddUdfpsViews$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ TouchHandlingViewLogger $logger;
        final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
        final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
        final /* synthetic */ ConstraintLayout $view;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$optionallyAddUdfpsViews$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C02371 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingViewLogger $logger;
            final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
            final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
            final /* synthetic */ ConstraintLayout $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02371(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
                super(2, continuation);
                this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
                this.$view = constraintLayout;
                this.$udfpsA11yOverlayViewModel = lazy;
                this.$logger = touchHandlingViewLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02371(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow iconLocation = this.$udfpsIconViewModel.getIconLocation();
                    ConstraintLayout constraintLayout = this.$view;
                    Lazy lazy = this.$udfpsA11yOverlayViewModel;
                    TouchHandlingViewLogger touchHandlingViewLogger = this.$logger;
                    AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel = this.$udfpsIconViewModel;
                    AlternateBouncerViewBinder.AnonymousClass1.C02331.AnonymousClass2.C02351 c02351 = new AlternateBouncerViewBinder.AnonymousClass1.C02331.AnonymousClass2.C02351(1);
                    c02351.$swipeUpAnywhereGestureHandler = constraintLayout;
                    c02351.$tapGestureDetector = lazy;
                    c02351.$alternateBouncerDependencies = touchHandlingViewLogger;
                    c02351.$viewModel = alternateBouncerUdfpsIconViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (iconLocation.collect(c02351, this) == coroutine_suspended) {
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
        public AnonymousClass1(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
            super(2, continuation);
            this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
            this.$view = constraintLayout;
            this.$udfpsA11yOverlayViewModel = lazy;
            this.$logger = touchHandlingViewLogger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#udfpsIconViewModel.iconLocation", null, null, new C02371(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
        super(3, continuation);
        this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
        this.$view = constraintLayout;
        this.$udfpsA11yOverlayViewModel = lazy;
        this.$logger = touchHandlingViewLogger;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerViewBinder$optionallyAddUdfpsViews$1 alternateBouncerViewBinder$optionallyAddUdfpsViews$1 = new AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, (Continuation) obj3);
        alternateBouncerViewBinder$optionallyAddUdfpsViews$1.L$0 = (LifecycleOwner) obj;
        return alternateBouncerViewBinder$optionallyAddUdfpsViews$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, null);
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
