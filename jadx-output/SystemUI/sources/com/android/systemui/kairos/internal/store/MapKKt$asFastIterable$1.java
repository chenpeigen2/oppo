package com.android.systemui.kairos.internal.store;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MapKKt$asFastIterable$1 implements FastIterable {
    public /* synthetic */ List $this_asFastIterable;

    @Override // com.android.systemui.kairos.internal.store.FastIterable
    public final void forEach(Function2 function2) {
        List list = this.$this_asFastIterable;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            function2.invoke(Integer.valueOf(i), ((ArrayList) list).get(i));
        }
    }
}
