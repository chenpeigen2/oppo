package com.android.systemui.classifier;

import android.view.InputEvent;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ FalsingDataProvider f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FalsingDataProvider falsingDataProvider = this.f$0;
        if (falsingDataProvider.mRecentMotionEvents.mInputEvents.isEmpty()) {
            return;
        }
        TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = falsingDataProvider.mRecentMotionEvents;
        int actionMasked = ((MotionEvent) ((InputEvent) ((ArrayList) timeLimitedInputEventBuffer.mInputEvents).get(timeLimitedInputEventBuffer.size() - 1))).getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            falsingDataProvider.completePriorGesture();
        }
    }
}
