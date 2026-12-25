package com.android.systemui.shade;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubContainerController$touchLifecycleLogger$1 implements LifecycleEventObserver {
    public /* synthetic */ GlanceableHubContainerController this$0;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        GlanceableHubContainerController glanceableHubContainerController = this.this$0;
        Logger logger = glanceableHubContainerController.logger;
        GlanceableHubContainerController$$ExternalSyntheticLambda0 glanceableHubContainerController$$ExternalSyntheticLambda0 = new GlanceableHubContainerController$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, glanceableHubContainerController$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(event.toString());
        logMessageObtain.setBool1(glanceableHubContainerController.hubShowing);
        logMessageObtain.setBool2(glanceableHubContainerController.shadeShowingAndConsumingTouches);
        logMessageObtain.setBool3(glanceableHubContainerController.anyBouncerShowing);
        logMessageObtain.setBool4(glanceableHubContainerController.inEditModeTransition);
        logger.getBuffer().commit(logMessageObtain);
    }
}
