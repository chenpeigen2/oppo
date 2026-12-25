package com.android.systemui.keyguard.data.repository;

import android.app.ActivityManager;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardOcclusionRepository {
    StateFlow getShowWhenLockedActivityInfo();

    void setOccludedFromRemoteAnimation(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo);

    void setOccludedFromWm(boolean z);
}
