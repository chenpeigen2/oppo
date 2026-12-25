package com.android.wm.shell.common.pip;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.util.TypedValue;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import java.io.PrintWriter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PipUtils {
    private static final float EPSILON = 0.05f;
    public static final PipUtils INSTANCE = new PipUtils();
    private static final String TAG = "PipUtils";

    private PipUtils() {
    }

    public static final boolean aspectRatioChanged(float f, float f2) {
        return Math.abs(f - f2) > EPSILON;
    }

    public static final void calcEndTransform(TransitionInfo.Change change, TransitionInfo.Change change2, PointF pointF, PointF pointF2) {
        PictureInPictureParams pictureInPictureParams;
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect endAbsBounds2 = change2.getEndAbsBounds();
        ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
        Rect sourceRectHint = (taskInfo == null || (pictureInPictureParams = taskInfo.pictureInPictureParams) == null) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null) {
            sourceRectHint = new Rect(startAbsBounds);
            sourceRectHint.offsetTo(0, 0);
        }
        float fWidth = endAbsBounds.width() / sourceRectHint.width();
        float fHeight = endAbsBounds.height() / sourceRectHint.height();
        pointF.set(fWidth, fHeight);
        pointF2.set((endAbsBounds.left - endAbsBounds2.left) - (sourceRectHint.left * fWidth), (endAbsBounds.top - endAbsBounds2.top) - (sourceRectHint.top * fHeight));
    }

    public static final void calcStartTransform(TransitionInfo.Change change, PointF pointF, PointF pointF2, Rect rect) {
        PictureInPictureParams pictureInPictureParams;
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        Rect sourceRectHint = (taskInfo == null || (pictureInPictureParams = taskInfo.pictureInPictureParams) == null) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null) {
            sourceRectHint = new Rect(startAbsBounds);
            sourceRectHint.offsetTo(0, 0);
        }
        float fWidth = endAbsBounds.width() / sourceRectHint.width();
        float fHeight = endAbsBounds.height() / sourceRectHint.height();
        float f = 1.0f / fWidth;
        float f2 = 1.0f / fHeight;
        pointF.set(f, f2);
        pointF2.set(((-0) * f) + startAbsBounds.left + sourceRectHint.left, ((-0) * f2) + startAbsBounds.top + sourceRectHint.top);
        PipUtils pipUtils = INSTANCE;
        rect.left = pipUtils.roundOut(0 - (sourceRectHint.left * fWidth));
        rect.top = pipUtils.roundOut(0 - (sourceRectHint.top * fHeight));
        rect.right = pipUtils.roundOut((startAbsBounds.width() * fWidth) + rect.left);
        rect.bottom = pipUtils.roundOut((startAbsBounds.height() * fHeight) + rect.top);
    }

    public static final int dpToPx(float f, DisplayMetrics displayMetrics) {
        return (int) TypedValue.applyDimension(1, f, displayMetrics);
    }

    public static final void dump(PrintWriter printWriter, String str) {
        printWriter.println(str + TAG);
        String str2 = str + "  ";
        String strConcat = str2.concat("  ");
        PipFlags.Companion companion = PipFlags.Companion;
        printWriter.println(str2 + "isPipUmoExperienceEnabled=" + companion.isPipUmoExperienceEnabled());
        printWriter.println(str2 + "isPip2ExperimentEnabled=" + companion.isPip2ExperimentEnabled());
        printWriter.println(strConcat.concat("enablePip2=true"));
        printWriter.println(strConcat.concat("enablePip2OnTv=false"));
    }

    public static final Rect getPseudoSourceRectHint(Rect rect, float f) {
        int iWidth;
        int iRoundToInt;
        float fWidth = rect.width() / rect.height();
        int iWidth2 = rect.left;
        int iHeight = rect.top;
        if (fWidth < f) {
            iWidth = rect.width();
            iRoundToInt = MathKt.roundToInt(iWidth / f);
            iHeight = rect.top + ((rect.height() - iRoundToInt) / 2);
        } else {
            int iHeight2 = rect.height();
            int iRoundToInt2 = MathKt.roundToInt(iHeight2 * f);
            iWidth2 = rect.left + ((rect.width() - iRoundToInt2) / 2);
            iWidth = iRoundToInt2;
            iRoundToInt = iHeight2;
        }
        return new Rect(iWidth2, iHeight, iWidth + iWidth2, iRoundToInt + iHeight);
    }

    public static final TaskSnapshot getTaskSnapshot(int i, boolean z) {
        if (i <= 0) {
            return null;
        }
        try {
            return TaskSnapshotManager.getInstance().getTaskSnapshot(i, TaskSnapshotManager.convertRetrieveFlag(z));
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to get task snapshot, taskId=" + i, e);
            return null;
        }
    }

    public static final Pair<ComponentName, Integer> getTopPipActivity(Context context) {
        int length;
        try {
            String packageName = context.getPackageName();
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if ((rootTaskInfo != null ? rootTaskInfo.childTaskIds : null) != null) {
                if (!(rootTaskInfo.childTaskIds.length == 0) && rootTaskInfo.childTaskNames.length - 1 >= 0) {
                    while (true) {
                        int i = length - 1;
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(rootTaskInfo.childTaskNames[length]);
                        if (componentNameUnflattenFromString != null && !Intrinsics.areEqual(componentNameUnflattenFromString.getPackageName(), packageName)) {
                            return new Pair<>(componentNameUnflattenFromString, Integer.valueOf(rootTaskInfo.childTaskUserIds[length]));
                        }
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    }
                }
            }
        } catch (RemoteException unused) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "PipUtils: Unable to get pinned stack.", new Object[0]);
        }
        return new Pair<>(null, 0);
    }

    public static final boolean isContentPip(TaskInfo taskInfo) {
        return (taskInfo == null || taskInfo.launchIntoPipHostTaskId == -1) ? false : true;
    }

    public static final boolean isDarkSystemTheme(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean remoteActionsChanged(List<RemoteAction> list, List<RemoteAction> list2) {
        if (list == null && list2 == null) {
            return false;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return true;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!remoteActionsMatch(list.get(i), list2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean remoteActionsMatch(RemoteAction remoteAction, RemoteAction remoteAction2) {
        if (remoteAction == remoteAction2) {
            return true;
        }
        return remoteAction != null && remoteAction2 != null && remoteAction.isEnabled() == remoteAction2.isEnabled() && remoteAction.shouldShowIcon() == remoteAction2.shouldShowIcon() && Intrinsics.areEqual(remoteAction.getTitle(), remoteAction2.getTitle()) && Intrinsics.areEqual(remoteAction.getContentDescription(), remoteAction2.getContentDescription()) && Intrinsics.areEqual(remoteAction.getActionIntent(), remoteAction2.getActionIntent());
    }

    private final int roundOut(float f) {
        return (int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f));
    }
}
