package com.android.systemui.classifier;

import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.classifier.BrightLineFalsingManager;
import com.android.systemui.classifier.FalsingClassifier;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FalsingDataProvider$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FalsingDataProvider$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                long eventTime = ((MotionEvent) ((InputEvent) ((ArrayList) ((FalsingDataProvider) obj2).mRecentMotionEvents.mInputEvents).get(r9.size() - 1))).getEventTime();
                BrightLineFalsingManager brightLineFalsingManager = ((BrightLineFalsingManager.AnonymousClass3) obj).this$0;
                Collection collection = brightLineFalsingManager.mPriorResults;
                HistoryTracker historyTracker = brightLineFalsingManager.mHistoryTracker;
                FalsingDataProvider falsingDataProvider = brightLineFalsingManager.mDataProvider;
                if (collection == null) {
                    historyTracker.addResults(Collections.singleton(new FalsingClassifier.Result(true, brightLineFalsingManager.mSingleTapClassifier.isTap(falsingDataProvider.getRecentMotionEvents(), 0.0d).mFalsed ? 0.7d : 0.8d, BrightLineFalsingManager.AnonymousClass3.class.getSimpleName(), "unclassified")), eventTime);
                    break;
                } else {
                    boolean zAnyMatch = collection.stream().anyMatch(new BrightLineFalsingManager$3$$ExternalSyntheticLambda0());
                    brightLineFalsingManager.mPriorResults.forEach(new BrightLineFalsingManager$$ExternalSyntheticLambda0(5));
                    if (Build.IS_ENG || Build.IS_USERDEBUG) {
                        Queue queue = BrightLineFalsingManager.RECENT_SWIPES;
                        int i2 = brightLineFalsingManager.mPriorInteractionType;
                        List list = (List) falsingDataProvider.getRecentMotionEvents().stream().map(new BrightLineFalsingManager$3$$ExternalSyntheticLambda2()).collect(Collectors.toList());
                        BrightLineFalsingManager.DebugSwipeRecord debugSwipeRecord = new BrightLineFalsingManager.DebugSwipeRecord();
                        debugSwipeRecord.mIsFalse = zAnyMatch;
                        debugSwipeRecord.mInteractionType = i2;
                        debugSwipeRecord.mRecentMotionEvents = list;
                        VarHandle.storeStoreFence();
                        queue.add(debugSwipeRecord);
                        while (true) {
                            ArrayDeque arrayDeque = (ArrayDeque) BrightLineFalsingManager.RECENT_SWIPES;
                            if (arrayDeque.size() > 40) {
                                arrayDeque.remove();
                            }
                        }
                    }
                    historyTracker.addResults(brightLineFalsingManager.mPriorResults, eventTime);
                    brightLineFalsingManager.mPriorResults = null;
                    brightLineFalsingManager.mPriorInteractionType = 7;
                    break;
                }
                break;
            default:
                ((FalsingClassifier$$ExternalSyntheticLambda0) obj).f$0.onTouchEvent((MotionEvent) obj2);
                break;
        }
    }
}
