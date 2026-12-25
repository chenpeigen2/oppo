package com.android.systemui.statusbar.notification.collection.notifcollection;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Set set = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                zContains = set.contains(str);
                break;
            default:
                zContains = set.contains(str);
                break;
        }
        return Boolean.valueOf(!zContains);
    }
}
