package com.android.settingslib.metadata;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FixedArrayMap$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FixedArrayMap f$0;
    public /* synthetic */ Ref$IntRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FixedArrayMap fixedArrayMap = this.f$0;
        Ref$IntRef ref$IntRef = this.f$1;
        if (fixedArrayMap.get((Comparable) obj) == null) {
            ref$IntRef.element++;
        }
        return Unit.INSTANCE;
    }
}
