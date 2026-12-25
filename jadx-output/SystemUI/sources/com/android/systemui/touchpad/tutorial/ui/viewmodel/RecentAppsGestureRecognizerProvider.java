package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.touchpad.tutorial.ui.gesture.VelocityTracker;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecentAppsGestureRecognizerProvider implements GestureRecognizerProvider {
    private final Flow recognizer;
    private final TouchpadGestureResources resources;
    private final VelocityTracker velocityTracker;

    public RecentAppsGestureRecognizerProvider(TouchpadGestureResources touchpadGestureResources, VelocityTracker velocityTracker) {
        this.resources = touchpadGestureResources;
        this.velocityTracker = velocityTracker;
        Flow flowFlowCombine = FlowKt.flowCombine(touchpadGestureResources.distanceThreshold(), touchpadGestureResources.velocityThreshold(R.dimen.touchpad_home_gesture_velocity_threshold), new RecentAppsGestureRecognizerProvider$recognizer$1(3, null));
        RecentAppsGestureRecognizerProvider$special$$inlined$map$1 recentAppsGestureRecognizerProvider$special$$inlined$map$1 = new RecentAppsGestureRecognizerProvider$special$$inlined$map$1();
        recentAppsGestureRecognizerProvider$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowCombine;
        recentAppsGestureRecognizerProvider$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.recognizer = recentAppsGestureRecognizerProvider$special$$inlined$map$1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerProvider
    public Flow getRecognizer() {
        return this.recognizer;
    }

    public final TouchpadGestureResources getResources() {
        return this.resources;
    }

    public final VelocityTracker getVelocityTracker() {
        return this.velocityTracker;
    }
}
