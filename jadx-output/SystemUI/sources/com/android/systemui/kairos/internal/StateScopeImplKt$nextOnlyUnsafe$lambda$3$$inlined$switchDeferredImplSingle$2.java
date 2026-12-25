package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 implements Function1 {
    public /* synthetic */ Events $this_nextOnlyUnsafe$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new SingletonMapK((EventsImpl) EventsKt.getInit(this.$this_nextOnlyUnsafe$inlined).connect((EvalScope) obj));
    }
}
