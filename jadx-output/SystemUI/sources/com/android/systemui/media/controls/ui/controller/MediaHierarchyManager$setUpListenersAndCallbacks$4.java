package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$4 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        this.this$0.setGoingToSleep(false);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.setGoingToSleep(false);
        mediaHierarchyManager.setFullyAwake(true);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.setGoingToSleep(true);
        mediaHierarchyManager.setFullyAwake(false);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        this.this$0.setGoingToSleep(false);
    }
}
