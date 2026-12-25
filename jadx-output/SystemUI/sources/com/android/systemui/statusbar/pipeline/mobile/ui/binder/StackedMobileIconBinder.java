package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategyFactory;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackedMobileIconBinder {
    public static final StackedMobileIconBinder INSTANCE = new StackedMobileIconBinder();
    public static final String TAG = "StackedMobileIconBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        final /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
        final /* synthetic */ OplusStackedMobileIconLayoutStrategyFactory $oplusLayoutStrategyFactory;
        final /* synthetic */ OplusStackedMobileIconViewModel.Factory $oplusStackedViewModelFactory;
        final /* synthetic */ Flow $shouldBeVisible;
        final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
        final /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Flow flow, StackedMobileIconViewModelKairos.Factory factory, StackedMobileIconViewModelImpl.Factory factory2, OplusStackedMobileIconViewModel.Factory factory3, OplusStackedMobileIconLayoutStrategyFactory oplusStackedMobileIconLayoutStrategyFactory, Continuation continuation) {
            super(5, continuation);
            this.$view = singleBindableStatusBarComposeIconView;
            this.$shouldBeVisible = flow;
            this.$kairosViewModelFactory = factory;
            this.$viewModelFactory = factory2;
            this.$oplusStackedViewModelFactory = factory3;
            this.$oplusLayoutStrategyFactory = oplusStackedMobileIconLayoutStrategyFactory;
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$shouldBeVisible, this.$kairosViewModelFactory, this.$viewModelFactory, this.$oplusStackedViewModelFactory, this.$oplusLayoutStrategyFactory, (Continuation) obj5);
            anonymousClass1.L$0 = (StateFlow) obj3;
            anonymousClass1.L$1 = (StateFlow) obj4;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlow = (StateFlow) this.L$0;
            StateFlow stateFlow2 = (StateFlow) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ComposeView composeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = this.$view.getComposeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            Flow flow = this.$shouldBeVisible;
            StackedMobileIconViewModelKairos.Factory factory = this.$kairosViewModelFactory;
            StackedMobileIconViewModelImpl.Factory factory2 = this.$viewModelFactory;
            OplusStackedMobileIconViewModel.Factory factory3 = this.$oplusStackedViewModelFactory;
            SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
            OplusStackedMobileIconLayoutStrategyFactory oplusStackedMobileIconLayoutStrategyFactory = this.$oplusLayoutStrategyFactory;
            composeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.setViewCompositionStrategy(ViewCompositionStrategy.Companion.getDefault());
            StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0 stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0 = new StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0();
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$0 = flow;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$1 = factory;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$2 = factory2;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$3 = stateFlow;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$4 = factory3;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$5 = stateFlow2;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$6 = singleBindableStatusBarComposeIconView;
            stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0.f$7 = oplusStackedMobileIconLayoutStrategyFactory;
            VarHandle.storeStoreFence();
            composeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.setContent(ComposableLambdaKt.composableLambdaInstance(968633506, true, stackedMobileIconBinder$bind$1$$ExternalSyntheticLambda0));
            return Unit.INSTANCE;
        }
    }

    public final ModernStatusBarViewBinding bind(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Lazy lazy, Lazy lazy2, StackedMobileIconViewModelImpl.Factory factory, StackedMobileIconViewModelKairos.Factory factory2, OplusStackedMobileIconViewModel.Factory factory3, OplusStackedMobileIconLayoutStrategyFactory oplusStackedMobileIconLayoutStrategyFactory) {
        StateFlow stateFlowIsStackable = ((MobileIconsViewModel) lazy.get()).isStackable();
        return SingleBindableStatusBarComposeIconView.Companion.withDefaultBinding(singleBindableStatusBarComposeIconView, stateFlowIsStackable, new AnonymousClass1(singleBindableStatusBarComposeIconView, stateFlowIsStackable, factory2, factory, factory3, oplusStackedMobileIconLayoutStrategyFactory, null));
    }
}
