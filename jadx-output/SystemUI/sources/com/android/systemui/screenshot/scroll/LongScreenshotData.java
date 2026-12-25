package com.android.systemui.screenshot.scroll;

import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class LongScreenshotData {
    public final AtomicReference mLongScreenshot = new AtomicReference();
    public final AtomicReference mTransitionDestinationCallback = new AtomicReference();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TransitionDestination {
    }

    public void setLongScreenshot(ScrollCaptureController.LongScreenshot longScreenshot) {
        this.mLongScreenshot.set(longScreenshot);
    }

    public void setTransitionDestinationCallback(TransitionDestination transitionDestination) {
        this.mTransitionDestinationCallback.set(transitionDestination);
    }
}
