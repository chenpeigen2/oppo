package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ MobileIconsInteractorKairosAdapter f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileIconsInteractorKairosAdapter mobileIconsInteractorKairosAdapter = this.f$0;
        Map.Entry entry = (Map.Entry) obj2;
        ((Number) entry.getKey()).intValue();
        MobileIconInteractorKairos mobileIconInteractorKairos = (MobileIconInteractorKairos) entry.getValue();
        MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5 mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5 = new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5();
        mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5.f$0 = mobileIconInteractorKairos;
        mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5.f$1 = mobileIconsInteractorKairosAdapter;
        VarHandle.storeStoreFence();
        return mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda5;
    }
}
