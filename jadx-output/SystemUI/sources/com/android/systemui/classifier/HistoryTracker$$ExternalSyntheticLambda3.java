package com.android.systemui.classifier;

import com.android.systemui.classifier.HistoryTracker;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda3 implements Function {
    public /* synthetic */ long f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        long j = this.f$0;
        HistoryTracker.CombinedResult combinedResult = (HistoryTracker.CombinedResult) obj;
        int i = HistoryTracker.$r8$clinit;
        return Double.valueOf((Math.pow(HistoryTracker.HISTORY_DECAY, (10000 - (combinedResult.mExpiryMs - j)) / 100.0d) * (combinedResult.mScore - 0.5d)) + 0.5d);
    }
}
