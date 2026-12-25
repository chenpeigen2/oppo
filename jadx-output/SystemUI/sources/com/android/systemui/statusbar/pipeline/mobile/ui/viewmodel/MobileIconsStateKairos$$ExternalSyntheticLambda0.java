package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsStateKairos$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MobileIconsStateKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileIconsStateKairos mobileIconsStateKairos = this.f$0;
        Map map = (Map) obj2;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            MobileIconViewModelKairos mobileIconViewModelKairos = (MobileIconViewModelKairos) entry.getValue();
            MobileIconsStateKairos$mobileSubViewModels$2$1$1 mobileIconsStateKairos$mobileSubViewModels$2$1$1 = new MobileIconsStateKairos$mobileSubViewModels$2$1$1();
            mobileIconsStateKairos$mobileSubViewModels$2$1$1.$iconVm = mobileIconViewModelKairos;
            mobileIconsStateKairos$mobileSubViewModels$2$1$1.this$0 = mobileIconsStateKairos;
            mobileIconsStateKairos$mobileSubViewModels$2$1$1.subscriptionId = iIntValue;
            VarHandle.storeStoreFence();
            arrayList.add(mobileIconsStateKairos$mobileSubViewModels$2$1$1);
        }
        return arrayList;
    }
}
