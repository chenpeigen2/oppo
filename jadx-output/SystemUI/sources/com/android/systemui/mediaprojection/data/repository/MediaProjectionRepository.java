package com.android.systemui.mediaprojection.data.repository;

import android.app.ActivityManager;
import android.media.projection.StopReason;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaProjectionRepository {
    Flow getMediaProjectionState();

    Flow getProjectionStartedDuringCallAndActivePostCallEvent();

    Object stopProjecting(@StopReason int i, Continuation continuation);

    Object stopProjectingByPackage(String str, @StopReason int i, Continuation continuation);

    Object switchProjectedTask(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);
}
