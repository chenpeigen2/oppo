package com.android.systemui.statusbar.events;

import com.android.systemui.Dumpable;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.policy.CallbackController;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SystemStatusAnimationScheduler extends CallbackController, Dumpable, SystemUIDisplaySubcomponent.LifecycleListener {
    StateFlow getAnimationState();

    void onStatusEvent(StatusEvent statusEvent);
}
