package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import com.android.systemui.R;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinderKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinding;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModelKairos;
import com.android.systemui.util.AutoMarqueeTextView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KairosNetwork $kairosNetwork;
    final /* synthetic */ StatusBarLocation $location;
    final /* synthetic */ MobileViewLogger $logger;
    final /* synthetic */ String $slot;
    final /* synthetic */ int $subscriptionId;
    final /* synthetic */ ModernShadeCarrierGroupMobileView $view;
    final /* synthetic */ ShadeCarrierGroupMobileIconViewModelKairos $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1(ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView, String str, MobileViewLogger mobileViewLogger, ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos, StatusBarLocation statusBarLocation, int i, KairosNetwork kairosNetwork, Continuation continuation) {
        super(2, continuation);
        this.$view = modernShadeCarrierGroupMobileView;
        this.$slot = str;
        this.$logger = mobileViewLogger;
        this.$viewModel = shadeCarrierGroupMobileIconViewModelKairos;
        this.$location = statusBarLocation;
        this.$subscriptionId = i;
        this.$kairosNetwork = kairosNetwork;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1 modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1(this.$view, this.$slot, this.$logger, this.$viewModel, this.$location, this.$subscriptionId, this.$kairosNetwork, continuation);
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1.L$0 = obj;
        return modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        ModernStatusBarMobileView modernStatusBarMobileView = (ModernStatusBarMobileView) this.$view.requireViewById(R.id.mobile_combo);
        String str = this.$slot;
        int i = this.$subscriptionId;
        MobileViewLogger mobileViewLogger = this.$logger;
        KairosNetwork kairosNetwork = this.$kairosNetwork;
        ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos = this.$viewModel;
        ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0 modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0();
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$0 = i;
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$1 = modernStatusBarMobileView;
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$2 = mobileViewLogger;
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$3 = coroutineScope;
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$4 = kairosNetwork;
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0.f$5 = shadeCarrierGroupMobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        modernStatusBarMobileView.initView(str, modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0);
        this.$logger.logNewViewBinding(this.$view, this.$viewModel, this.$location.name());
        AutoMarqueeTextView autoMarqueeTextView = (AutoMarqueeTextView) this.$view.requireViewById(R.id.mobile_carrier_text);
        ShadeCarrierBinderKairos shadeCarrierBinderKairos = ShadeCarrierBinderKairos.INSTANCE;
        int i2 = this.$subscriptionId;
        ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos2 = this.$viewModel;
        ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1 modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1();
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1.f$0 = shadeCarrierGroupMobileIconViewModelKairos2;
        VarHandle.storeStoreFence();
        ShadeCarrierBinding shadeCarrierBinding = (ShadeCarrierBinding) shadeCarrierBinderKairos.bind(i2, autoMarqueeTextView, modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1, this.$kairosNetwork, coroutineScope).component1();
        ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = this.$view;
        ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2(1);
        modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView = modernStatusBarMobileView;
        modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding = shadeCarrierBinding;
        VarHandle.storeStoreFence();
        modernShadeCarrierGroupMobileView.binding = modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
        return Unit.INSTANCE;
    }
}
