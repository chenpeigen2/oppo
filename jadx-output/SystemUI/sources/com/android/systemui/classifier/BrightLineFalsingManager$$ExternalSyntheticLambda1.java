package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingClassifier;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BrightLineFalsingManager$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ BrightLineFalsingManager f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean[] f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BrightLineFalsingManager brightLineFalsingManager = this.f$0;
        int i = this.f$1;
        boolean[] zArr = this.f$2;
        HistoryTracker historyTracker = brightLineFalsingManager.mHistoryTracker;
        historyTracker.falseBelief();
        historyTracker.falseConfidence();
        FalsingClassifier.Result resultCalculateFalsingResult = ((FalsingClassifier) obj).calculateFalsingResult(i);
        zArr[0] = zArr[0] | resultCalculateFalsingResult.mFalsed;
        return resultCalculateFalsingResult;
    }
}
