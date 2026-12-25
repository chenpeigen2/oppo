package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.StateKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsViewModelKairos f$0;

    public /* synthetic */ MobileIconsViewModelKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return MobileIconsViewModelKairos.$r8$lambda$qodmPqE2RgNJZuyNFKpiovxJ3JQ(mobileIconsViewModelKairos, buildScope);
            default:
                return StateKt.flatten(CombineKt.combine(StateKt.map(mobileIconsViewModelKairos.subscriptionIds, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(4)), mobileIconsViewModelKairos.icons, new MobileIconsViewModelKairos$$ExternalSyntheticLambda7()));
        }
    }
}
