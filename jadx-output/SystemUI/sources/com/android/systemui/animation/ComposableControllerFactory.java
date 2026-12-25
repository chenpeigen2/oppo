package com.android.systemui.animation;

import android.content.ComponentName;
import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ComposableControllerFactory extends ActivityTransitionAnimator.ControllerFactory {
    private final MutableStateFlow expandable;

    public ComposableControllerFactory(ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num, Integer num2) {
        super(transitionCookie, componentName, num, num2);
        this.expandable = StateFlowKt.MutableStateFlow(null);
    }

    public final MutableStateFlow getExpandable() {
        return this.expandable;
    }

    public final void onCompose(Expandable expandable) {
        Log.d("ComposableControllerFactory", "Composable entered composition (expandable=" + expandable);
        this.expandable.setValue(expandable);
    }

    public final void onDispose() {
        Log.d("ComposableControllerFactory", "Composable left composition (expandable=" + this.expandable.getValue());
        this.expandable.setValue(null);
    }
}
