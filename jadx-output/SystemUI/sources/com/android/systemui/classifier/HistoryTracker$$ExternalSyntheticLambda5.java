package com.android.systemui.classifier;

import com.android.systemui.classifier.BrightLineFalsingManager;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ HistoryTracker f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        HistoryTracker historyTracker = this.f$0;
        int i = HistoryTracker.$r8$clinit;
        double dFalseBelief = historyTracker.falseBelief();
        BrightLineFalsingManager brightLineFalsingManager = ((BrightLineFalsingManager.AnonymousClass2) obj).this$0;
        HistoryTracker historyTracker2 = brightLineFalsingManager.mHistoryTracker;
        BrightLineFalsingManager.logInfo("{belief=" + historyTracker2.falseBelief() + " confidence=" + historyTracker2.falseConfidence() + "}");
        if (dFalseBelief <= 0.9d || brightLineFalsingManager.skipFalsing(7)) {
            return;
        }
        ((ArrayList) brightLineFalsingManager.mFalsingBeliefListeners).forEach(new BrightLineFalsingManager$$ExternalSyntheticLambda0(4));
        BrightLineFalsingManager.logInfo("Triggering False Event (Threshold: 0.9)");
    }
}
