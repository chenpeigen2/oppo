package com.android.systemui.classifier.domain.interactor;

import android.view.MotionEvent;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.plugins.FalsingManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FalsingInteractor {
    private final FalsingCollector collector;
    private final FalsingManager manager;

    public FalsingInteractor(FalsingCollector falsingCollector, FalsingManager falsingManager) {
        this.collector = falsingCollector;
        this.manager = falsingManager;
    }

    public final void avoidGesture() {
        this.collector.avoidGesture();
    }

    public final boolean isFalseTap(int i) {
        return this.manager.isFalseTap(i);
    }

    public final boolean isFalseTouch(int i) {
        return this.manager.isFalseTouch(i);
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        this.collector.onTouchEvent(motionEvent);
    }

    public final void updateFalseConfidence(FalsingClassifier.Result result) {
        this.collector.updateFalseConfidence(result);
    }
}
