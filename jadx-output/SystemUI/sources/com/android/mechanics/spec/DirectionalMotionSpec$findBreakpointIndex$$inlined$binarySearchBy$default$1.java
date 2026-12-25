package com.android.mechanics.spec;

import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DirectionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1 implements Function1 {
    public /* synthetic */ Comparable $key;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((Breakpoint) obj).getPosition()), this.$key));
    }
}
