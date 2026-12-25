package com.android.systemui.shade.ui.composable;

import android.content.Context;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda30 implements Function1 {
    public /* synthetic */ ShadeHeaderViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$0;
        int i = this.f$1;
        ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileViewConstructAndBind = ModernShadeCarrierGroupMobileView.Companion.constructAndBind((Context) obj, ((MobileIconsViewModel) shadeHeaderViewModel.getMobileIconsViewModel().get()).getLogger(), "mobile_carrier_shade_group", (ShadeCarrierGroupMobileIconViewModel) ((MobileIconsViewModel) shadeHeaderViewModel.getMobileIconsViewModel().get()).viewModelForSub(i, StatusBarLocation.SHADE_CARRIER_GROUP));
        ShadeHeaderKt$Clock$2$1$3$1$1$1 shadeHeaderKt$Clock$2$1$3$1$1$1 = new ShadeHeaderKt$Clock$2$1$3$1$1$1(1);
        shadeHeaderKt$Clock$2$1$3$1$1$1.$onClick = shadeHeaderViewModel;
        VarHandle.storeStoreFence();
        modernShadeCarrierGroupMobileViewConstructAndBind.setOnClickListener(shadeHeaderKt$Clock$2$1$3$1$1$1);
        return modernShadeCarrierGroupMobileViewConstructAndBind;
    }
}
