package com.android.wm.shell.splitscreen;

import android.annotation.Nullable;
import android.util.Slog;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreenController;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitscreenEventLogger {

    @SplitScreenConstants.SplitPosition
    private int mDragEnterPosition;

    @Nullable
    private InstanceId mEnterSessionId;
    private InstanceId mLoggerSessionId;
    private int mLastMainStagePosition = -1;
    private int mLastMainStageUid = -1;
    private int mLastSideStagePosition = -1;
    private int mLastSideStageUid = -1;
    private float mLastSplitRatio = -1.0f;

    @SplitScreenController.SplitEnterReason
    private int mEnterReason = 0;
    private final InstanceIdSequence mIdSequence = new InstanceIdSequence(Integer.MAX_VALUE);

    private int getLoggerEnterReason(boolean z) {
        int i = this.mEnterReason;
        if (i != 1) {
            return i != 2 ? i != 3 ? 0 : 6 : getDragEnterReasonFromSplitPosition(this.mDragEnterPosition, z);
        }
        return 7;
    }

    private int getLoggerExitReason(int i) {
        switch (i) {
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                return 5;
            case 4:
                return 1;
            case 5:
                return 2;
            case 6:
                return 6;
            case 7:
                return 3;
            case 8:
                return 4;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            default:
                Slog.e("SplitscreenEventLogger", "Unknown exit reason: " + i);
                return 0;
        }
    }

    private int getMainStagePositionFromSplitPosition(@SplitScreenConstants.SplitPosition int i, boolean z) {
        if (i == -1) {
            return 0;
        }
        return z ? i == 0 ? 1 : 2 : i == 0 ? 3 : 4;
    }

    private int getSideStagePositionFromSplitPosition(@SplitScreenConstants.SplitPosition int i, boolean z) {
        if (i == -1) {
            return 0;
        }
        return z ? i == 0 ? 1 : 2 : i == 0 ? 3 : 4;
    }

    private boolean updateMainStageState(int i, int i2) {
        if (this.mLastMainStagePosition == i && this.mLastMainStageUid == i2) {
            return false;
        }
        this.mLastMainStagePosition = i;
        this.mLastMainStageUid = i2;
        return true;
    }

    private boolean updateSideStageState(int i, int i2) {
        if (this.mLastSideStagePosition == i && this.mLastSideStageUid == i2) {
            return false;
        }
        this.mLastSideStagePosition = i;
        this.mLastSideStageUid = i2;
        return true;
    }

    private boolean updateSplitRatioState(float f) {
        if (Float.compare(this.mLastSplitRatio, f) == 0) {
            return false;
        }
        this.mLastSplitRatio = f;
        return true;
    }

    public void enterRequested(@Nullable InstanceId instanceId, @SplitScreenController.SplitEnterReason int i) {
        this.mEnterSessionId = instanceId;
        this.mEnterReason = i;
    }

    public void enterRequestedByDrag(@SplitScreenConstants.SplitPosition int i, InstanceId instanceId) {
        this.mDragEnterPosition = i;
        enterRequested(instanceId, 2);
    }

    public int getDragEnterReasonFromSplitPosition(@SplitScreenConstants.SplitPosition int i, boolean z) {
        return z ? i == 0 ? 2 : 4 : i == 0 ? 3 : 5;
    }

    public boolean hasStartedSession() {
        return this.mLoggerSessionId != null;
    }

    public boolean hasValidEnterSessionId() {
        return this.mEnterSessionId != null;
    }

    public boolean isEnterRequestedByDrag() {
        return this.mEnterReason == 2;
    }

    public void logEnter(float f, @SplitScreenConstants.SplitPosition int i, int i2, @SplitScreenConstants.SplitPosition int i3, int i4, boolean z) {
        float f2;
        long j;
        long id;
        if (hasStartedSession()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -188572275768151446L, 0L, null);
                return;
            }
            return;
        }
        this.mLoggerSessionId = this.mIdSequence.newInstanceId();
        int loggerEnterReason = getLoggerEnterReason(z);
        updateMainStageState(getMainStagePositionFromSplitPosition(i, z), i2);
        updateSideStageState(getSideStagePositionFromSplitPosition(i3, z), i4);
        updateSplitRatioState(f);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            long j2 = loggerEnterReason;
            f2 = f;
            double d = f2;
            long j3 = this.mLastMainStagePosition;
            long j4 = this.mLastMainStageUid;
            long j5 = this.mLastSideStagePosition;
            long j6 = this.mLastSideStageUid;
            InstanceId instanceId = this.mEnterSessionId;
            if (instanceId != null) {
                j = j6;
                id = instanceId.getId();
            } else {
                j = j6;
                id = 0;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1995399227079995721L, 95577L, Long.valueOf(j2), Double.valueOf(d), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j), Boolean.valueOf(z), Long.valueOf(id), Long.valueOf(this.mLoggerSessionId.getId()));
        } else {
            f2 = f;
        }
        int i5 = this.mLastMainStagePosition;
        int i6 = this.mLastMainStageUid;
        int i7 = this.mLastSideStagePosition;
        int i8 = this.mLastSideStageUid;
        InstanceId instanceId2 = this.mEnterSessionId;
        FrameworkStatsLog.write(388, 1, loggerEnterReason, 0, f2, i5, i6, i7, i8, instanceId2 != null ? instanceId2.getId() : 0, this.mLoggerSessionId.getId());
    }

    public void logExit(int i, @SplitScreenConstants.SplitPosition int i2, int i3, @SplitScreenConstants.SplitPosition int i4, int i5, boolean z) {
        if (this.mLoggerSessionId == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7501547534164937581L, 0L, null);
                return;
            }
            return;
        }
        if ((i2 != -1 && i4 != -1) || (i3 != 0 && i5 != 0)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5601116116111932964L, 0L, null);
            }
            Path$$ExternalSyntheticBUOutline0.m("Only main or side stage should be set");
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3521887009086780667L, 7509L, Long.valueOf(getLoggerExitReason(i)), Long.valueOf(getMainStagePositionFromSplitPosition(i2, z)), Long.valueOf(i3), Long.valueOf(getSideStagePositionFromSplitPosition(i4, z)), Long.valueOf(i5), Boolean.valueOf(z), Long.valueOf(this.mLoggerSessionId.getId()));
        }
        FrameworkStatsLog.write(388, 2, 0, getLoggerExitReason(i), 0.0f, getMainStagePositionFromSplitPosition(i2, z), i3, getSideStagePositionFromSplitPosition(i4, z), i5, 0, this.mLoggerSessionId.getId());
        this.mLoggerSessionId = null;
        this.mDragEnterPosition = -1;
        this.mEnterSessionId = null;
        this.mLastMainStagePosition = -1;
        this.mLastMainStageUid = -1;
        this.mLastSideStagePosition = -1;
        this.mLastSideStageUid = -1;
        this.mEnterReason = 0;
    }

    public void logMainStageAppChange(@SplitScreenConstants.SplitPosition int i, int i2, boolean z) {
        if (this.mLoggerSessionId != null && updateMainStageState(getMainStagePositionFromSplitPosition(i, z), i2)) {
            FrameworkStatsLog.write(388, 3, 0, 0, 0.0f, this.mLastMainStagePosition, this.mLastMainStageUid, 0, 0, 0, this.mLoggerSessionId.getId());
        }
    }

    public void logResize(float f) {
        if (this.mLoggerSessionId == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4109533377578191407L, 0L, null);
                return;
            }
            return;
        }
        if (f <= 0.0f || f >= 1.0f) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1401793980569207330L, 0L, null);
            }
        } else if (!updateSplitRatioState(f)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4749391843597404276L, 0L, null);
            }
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3839017821800023881L, 6L, Double.valueOf(this.mLastSplitRatio), Long.valueOf(this.mLoggerSessionId.getId()));
            }
            FrameworkStatsLog.write(388, 4, 0, 0, this.mLastSplitRatio, this.mLastMainStagePosition, this.mLastMainStageUid, this.mLastSideStagePosition, this.mLastSideStageUid, 0, this.mLoggerSessionId.getId());
        }
    }

    public void logSideStageAppChange(@SplitScreenConstants.SplitPosition int i, int i2, boolean z) {
        if (this.mLoggerSessionId != null && updateSideStageState(getSideStagePositionFromSplitPosition(i, z), i2)) {
            FrameworkStatsLog.write(388, 3, 0, 0, 0.0f, 0, 0, this.mLastSideStagePosition, this.mLastSideStageUid, 0, this.mLoggerSessionId.getId());
        }
    }

    public void logSwap(@SplitScreenConstants.SplitPosition int i, int i2, @SplitScreenConstants.SplitPosition int i3, int i4, boolean z) {
        if (this.mLoggerSessionId == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7942520113985172790L, 0L, null);
                return;
            }
            return;
        }
        updateMainStageState(getMainStagePositionFromSplitPosition(i, z), i2);
        updateSideStageState(getSideStagePositionFromSplitPosition(i3, z), i4);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7611404824230378646L, 341L, Long.valueOf(this.mLastMainStagePosition), Long.valueOf(this.mLastMainStageUid), Long.valueOf(this.mLastSideStagePosition), Long.valueOf(this.mLastSideStageUid), Long.valueOf(this.mLoggerSessionId.getId()));
        }
        FrameworkStatsLog.write(388, 5, 0, 0, 0.0f, this.mLastMainStagePosition, this.mLastMainStageUid, this.mLastSideStagePosition, this.mLastSideStageUid, 0, this.mLoggerSessionId.getId());
    }
}
