package com.android.systemui.unfold;

import com.android.systemui.unfold.util.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface UnfoldTransitionProgressProvider extends CallbackController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TransitionProgressListener {
        void onTransitionFinished();

        default void onTransitionFinishing() {
        }

        default void onTransitionProgress(float f) {
        }

        default void onTransitionStarted() {
        }
    }
}
