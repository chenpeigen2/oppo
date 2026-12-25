package com.android.systemui.complication;

import java.util.Collection;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda5 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                boolean z = ComplicationHostViewController.DEBUG;
                zContains = ((Collection) obj2).contains((ComplicationId) obj);
                break;
            default:
                zContains = ((ComplicationHostViewController) obj2).mComplications.containsKey(((ComplicationViewModel) obj).getId());
                break;
        }
        return !zContains;
    }
}
