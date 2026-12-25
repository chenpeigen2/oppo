package com.oplus.systemui.notification.interruption.fullscreenbanner;

import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullScreenBannerHelper f$0;

    public /* synthetic */ FullScreenBannerHelper$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        switch (i) {
            case 0:
                return fullScreenBannerHelper.mFullScreenBanner;
            default:
                FullScreenBannerContainer fullScreenBannerContainer = fullScreenBannerHelper.mRootView;
                if (fullScreenBannerContainer != null) {
                    fullScreenBannerContainer.invalidate();
                }
                return Unit.INSTANCE;
        }
    }
}
