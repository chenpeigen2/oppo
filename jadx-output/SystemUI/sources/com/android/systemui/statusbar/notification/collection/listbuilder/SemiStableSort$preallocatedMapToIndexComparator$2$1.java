package com.android.systemui.statusbar.notification.collection.listbuilder;

import java.util.function.ToIntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SemiStableSort$preallocatedMapToIndexComparator$2$1 implements ToIntFunction {
    public /* synthetic */ SemiStableSort this$0;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        Integer num = this.this$0.getPreallocatedMapToIndex().get(obj);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
