package com.oplus.systemui.qs.scenario.data.repository;

import com.android.systemui.privacy.PrivacyItem;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSPrivacyRepository$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ OplusQSPrivacyRepository f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        List list = (List) obj;
        List list2 = (List) obj2;
        if (list.size() != list2.size()) {
            z = false;
            break;
        }
        List<PrivacyItem> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            loop0: for (PrivacyItem privacyItem : list3) {
                List<PrivacyItem> list4 = list;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    for (PrivacyItem privacyItem2 : list4) {
                        if (privacyItem2.getPrivacyType() != privacyItem.getPrivacyType() || !Intrinsics.areEqual(privacyItem2.getApplication(), privacyItem.getApplication())) {
                        }
                    }
                }
                z = false;
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
