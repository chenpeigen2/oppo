package com.android.wm.shell.compatui.letterbox.events;

import android.window.WindowContainerToken;
import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class ReachabilityGestureListenerFactory {
    private final LetterboxAnimationHandler animationHandler;
    private final LetterboxState letterboxState;
    private final Transitions transitions;
    private final WindowContainerTransactionSupplier wctSupplier;

    public ReachabilityGestureListenerFactory(Transitions transitions, LetterboxAnimationHandler letterboxAnimationHandler, WindowContainerTransactionSupplier windowContainerTransactionSupplier, LetterboxState letterboxState) {
        this.transitions = transitions;
        this.animationHandler = letterboxAnimationHandler;
        this.wctSupplier = windowContainerTransactionSupplier;
        this.letterboxState = letterboxState;
    }

    public final ReachabilityGestureListener createReachabilityGestureListener(int i, WindowContainerToken windowContainerToken) {
        return new ReachabilityGestureListener(i, windowContainerToken, this.transitions, this.animationHandler, this.wctSupplier, this.letterboxState);
    }
}
