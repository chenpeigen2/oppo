package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinderKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ ModernStatusBarMobileView f$1;
    public /* synthetic */ MobileViewLogger f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ KairosNetwork f$4;
    public /* synthetic */ ShadeCarrierGroupMobileIconViewModelKairos f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        ModernStatusBarMobileView modernStatusBarMobileView = this.f$1;
        MobileViewLogger mobileViewLogger = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        KairosNetwork kairosNetwork = this.f$4;
        ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos = this.f$5;
        MobileIconBinderKairos mobileIconBinderKairos = MobileIconBinderKairos.INSTANCE;
        ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1 modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1();
        modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1.f$0 = shadeCarrierGroupMobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        return (ModernStatusBarViewBinding) mobileIconBinderKairos.bind(i, modernStatusBarMobileView, modernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1$$ExternalSyntheticLambda1, 0, mobileViewLogger, coroutineScope, kairosNetwork).component1();
    }
}
