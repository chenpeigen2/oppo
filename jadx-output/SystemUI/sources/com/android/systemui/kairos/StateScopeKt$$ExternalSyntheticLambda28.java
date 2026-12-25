package com.android.systemui.kairos;

import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda28 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((Integer) obj3).intValue() + 1);
            default:
                return new IndexedValue(((Integer) obj2).intValue(), obj3);
        }
    }
}
