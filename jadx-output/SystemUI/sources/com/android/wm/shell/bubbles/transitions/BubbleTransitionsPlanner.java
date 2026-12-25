package com.android.wm.shell.bubbles.transitions;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.ITransitionPlanner;
import com.android.wm.shell.transition.Transitions;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleTransitionsPlanner implements ITransitionPlanner {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "BubbleTransitionsPlanner";
    private final BubbleTransitions bubbleTransitions;

    public BubbleTransitionsPlanner(Transitions transitions, BubbleTransitions bubbleTransitions) {
        this.bubbleTransitions = bubbleTransitions;
    }

    private final void detachTasksLeavingBubbleMode(TransitionInfo transitionInfo, AnimationPlan animationPlan) {
    }

    private final void logTransitionChanges(String str, TransitionInfo transitionInfo) {
        transitionInfo.getDebugId();
        int i = 0;
        for (Object obj : transitionInfo.getChanges()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Objects.toString((TransitionInfo.Change) obj);
            i = i2;
        }
    }

    public static /* synthetic */ void logTransitionChanges$default(BubbleTransitionsPlanner bubbleTransitionsPlanner, String str, TransitionInfo transitionInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        bubbleTransitionsPlanner.logTransitionChanges(str, transitionInfo);
    }

    private final void planTransitionAnimations(AnimationPlan animationPlan, TransitionInfo transitionInfo, IBinder iBinder, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
        logTransitionChanges("fullInfo", transitionInfo);
        logTransitionChanges("info", transitionInfo2);
        Transitions.TransitionHandler runningEnterTransition = this.bubbleTransitions.getRunningEnterTransition(iBinder);
        ITransitionPlanner iTransitionPlanner = runningEnterTransition instanceof ITransitionPlanner ? (ITransitionPlanner) runningEnterTransition : null;
        if (iTransitionPlanner == null) {
            return;
        }
        iTransitionPlanner.plan(animationPlan, transitionInfo, iBinder, transitionInfo2, transaction);
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    public String getDebugName() {
        return TAG;
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    public void plan(AnimationPlan animationPlan, TransitionInfo transitionInfo, IBinder iBinder, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
        detachTasksLeavingBubbleMode(transitionInfo, animationPlan);
        planTransitionAnimations(animationPlan, transitionInfo, iBinder, transitionInfo2, transaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
