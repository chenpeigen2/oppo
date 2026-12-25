package com.android.systemui.kairos.internal;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImplKt$calmUpdates$changes$2 implements Function3 {
    public static final IncrementalImplKt$calmUpdates$changes$2 INSTANCE = new IncrementalImplKt$calmUpdates$changes$2(0);
    public static final IncrementalImplKt$calmUpdates$changes$2 INSTANCE$1 = new IncrementalImplKt$calmUpdates$changes$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ IncrementalImplKt$calmUpdates$changes$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Number) obj3).intValue();
                return (Map) ((Pair) obj2).component2();
            default:
                ((Number) obj3).intValue();
                return (Map) ((Pair) obj2).component1();
        }
    }
}
