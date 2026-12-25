package com.android.systemui.volume.panel.shared.model;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ResultKt {
    public static final <T> Flow filterData(Flow flow) {
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = new ResultKt$filterData$$inlined$map$1(1);
        resultKt$filterData$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$12 = new ResultKt$filterData$$inlined$map$1(0);
        resultKt$filterData$$inlined$map$12.$this_unsafeTransform$inlined = resultKt$filterData$$inlined$map$1;
        VarHandle.storeStoreFence();
        return resultKt$filterData$$inlined$map$12;
    }

    public static final <T> Flow wrapInResult(Flow flow) {
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = new ResultKt$filterData$$inlined$map$1(2);
        resultKt$filterData$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return resultKt$filterData$$inlined$map$1;
    }
}
