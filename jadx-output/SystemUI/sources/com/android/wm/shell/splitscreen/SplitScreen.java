package com.android.wm.shell.splitscreen;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.window.RemoteTransition;
import android.window.WindowContainerTransaction;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes2.dex */
public interface SplitScreen {
    public static final int STAGE_TYPE_A = 2;
    public static final int STAGE_TYPE_B = 3;
    public static final int STAGE_TYPE_C = 4;
    public static final int STAGE_TYPE_MAIN = 0;
    public static final int STAGE_TYPE_SIDE = 1;
    public static final int STAGE_TYPE_UNDEFINED = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitInvocationListener {
        default void onSplitAnimationInvoked(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitScreenListener {
        default void onSplitBoundsChanged(Rect rect, Rect rect2, Rect rect3) {
        }

        default void onSplitVisibilityChanged(boolean z) {
        }

        default void onStagePositionChanged(@StageType int i, @SplitScreenConstants.SplitPosition int i2) {
        }

        default void onTaskStageChanged(int i, @StageType int i2, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitSelectListener {
        default boolean onRequestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, @Nullable WindowContainerTransaction windowContainerTransaction) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface StageType {
    }

    static String stageTypeToString(@StageType int i) {
        return i != -1 ? i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? ActionsConstraints$$ExternalSyntheticOutline0.m(i, "UNKNOWN(", ")") : "STAGE_C" : "STAGE_B" : "STAGE_A" : "SIDE" : "MAIN" : "UNDEFINED";
    }

    void goToFullscreenFromSplit();

    void onStartedGoingToSleep();

    void onStartedWakingUp();

    void registerSplitAnimationListener(@NonNull SplitInvocationListener splitInvocationListener, @NonNull Executor executor);

    void registerSplitScreenListener(@NonNull SplitScreenListener splitScreenListener, @NonNull Executor executor);

    void setSplitscreenFocus(boolean z);

    void startTasks(int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, @Nullable RemoteTransition remoteTransition, InstanceId instanceId);

    void unregisterSplitScreenListener(@NonNull SplitScreenListener splitScreenListener);
}
