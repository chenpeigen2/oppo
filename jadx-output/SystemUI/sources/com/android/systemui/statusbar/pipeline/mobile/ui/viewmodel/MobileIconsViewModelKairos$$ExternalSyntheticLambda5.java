package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ MobileIconsViewModelKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        Map.Entry entry = (Map.Entry) obj2;
        int iIntValue = ((Number) entry.getKey()).intValue();
        MobileIconInteractorKairos mobileIconInteractorKairos = (MobileIconInteractorKairos) entry.getValue();
        MobileIconsViewModelKairos$$ExternalSyntheticLambda9 mobileIconsViewModelKairos$$ExternalSyntheticLambda9 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda9();
        mobileIconsViewModelKairos$$ExternalSyntheticLambda9.f$0 = mobileIconsViewModelKairos;
        mobileIconsViewModelKairos$$ExternalSyntheticLambda9.f$1 = iIntValue;
        mobileIconsViewModelKairos$$ExternalSyntheticLambda9.f$2 = mobileIconInteractorKairos;
        VarHandle.storeStoreFence();
        return mobileIconsViewModelKairos$$ExternalSyntheticLambda9;
    }
}
