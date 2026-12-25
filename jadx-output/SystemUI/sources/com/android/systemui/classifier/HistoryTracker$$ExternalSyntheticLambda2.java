package com.android.systemui.classifier;

import com.android.systemui.classifier.HistoryTracker;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda2 implements Function {
    public /* synthetic */ double f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d = this.f$0;
        int i = HistoryTracker.$r8$clinit;
        return Double.valueOf(Math.pow(((HistoryTracker.CombinedResult) obj).getScore() - d, 2.0d));
    }
}
