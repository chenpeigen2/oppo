package com.android.systemui.statusbar.notification.collection.listbuilder;

import java.lang.invoke.VarHandle;
import java.util.Comparator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SemiStableSort$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SemiStableSort f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SemiStableSort semiStableSort = this.f$0;
        SemiStableSort$preallocatedMapToIndexComparator$2$1 semiStableSort$preallocatedMapToIndexComparator$2$1 = new SemiStableSort$preallocatedMapToIndexComparator$2$1();
        semiStableSort$preallocatedMapToIndexComparator$2$1.this$0 = semiStableSort;
        VarHandle.storeStoreFence();
        return Comparator.comparingInt(semiStableSort$preallocatedMapToIndexComparator$2$1);
    }
}
