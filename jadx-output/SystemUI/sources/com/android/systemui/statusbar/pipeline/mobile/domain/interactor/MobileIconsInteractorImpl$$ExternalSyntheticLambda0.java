package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MobileIconsInteractorImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsInteractorImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconsInteractorImpl mobileIconsInteractorImpl = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null) {
                    return mobileIconsInteractorImpl.getMobileConnectionInteractorForSubId(num.intValue());
                }
                return null;
            case 1:
                Integer num2 = (Integer) obj;
                if (num2 == null || num2.intValue() == -1) {
                    return null;
                }
                return mobileIconsInteractorImpl.getMobileConnectionInteractorForSubId(num2.intValue());
            default:
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(mobileIconsInteractorImpl.getMobileConnectionInteractorForSubId(((SubscriptionModel) it.next()).getSubscriptionId()));
                }
                return arrayList;
        }
    }
}
