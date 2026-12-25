package com.oplusos.statistic;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStatisticSamplingController {
    public static final OplusStatisticSamplingController INSTANCE = new OplusStatisticSamplingController();
    private static final Lazy randomPermillage$delegate = LazyKt__LazyJVMKt.lazy(new OplusStatisticSamplingController$$ExternalSyntheticLambda0());
    private static final Map<String, Integer> samplingEvents = new LinkedHashMap();

    private final int getRandomPermillage() {
        return ((Number) randomPermillage$delegate.getValue()).intValue();
    }

    public final void addSamplingEvent(String str, int i) {
        samplingEvents.put(str, Integer.valueOf(i));
    }

    public final boolean needSampling(String str) {
        Integer num = samplingEvents.get(str);
        if (num != null) {
            return INSTANCE.getRandomPermillage() <= num.intValue();
        }
        return true;
    }

    public final void removeSamplingEvent(String str) {
        samplingEvents.remove(str);
    }
}
