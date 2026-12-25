package com.android.wm.shell.common.split;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.internal.util.ArrayUtils;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.BranchNode;
import com.android.wm.shell.splitscreen.LayoutNode;
import com.android.wm.shell.splitscreen.LeafNode;
import com.android.wm.shell.splitscreen.StageTaskListener;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitScreenUtils {
    private static final int LARGE_SCREEN_MIN_EDGE_DP = 600;

    public static boolean allowLeftRightSplitInPortrait(Resources resources) {
        return resources.getBoolean(R.bool.config_setColorTransformAccelerated);
    }

    public static boolean allowOffscreenRatios(Resources resources) {
        return !isLargeScreen(resources) || isFoldable(resources);
    }

    public static String dumpLayoutNodeTree(LayoutNode layoutNode) {
        StringBuilder sb = new StringBuilder("Split Screen Layout:\n");
        dumpLayoutNodeTreeRecursive(layoutNode, "", true, sb);
        return sb.toString();
    }

    private static void dumpLayoutNodeTreeRecursive(LayoutNode layoutNode, String str, boolean z, StringBuilder sb) {
        sb.append(str);
        if (!str.isEmpty()) {
            sb.append(z ? "└─ " : "├─ ");
        }
        if (!(layoutNode instanceof BranchNode)) {
            if (layoutNode instanceof LeafNode) {
                LeafNode leafNode = (LeafNode) layoutNode;
                leafNode.getTaskInfo();
                sb.append("Leaf (task=");
                sb.append(leafNode.getTaskInfo().taskId);
                sb.append(", w=");
                sb.append(String.format("%.2f", Float.valueOf(leafNode.getWeight())));
                sb.append(")\n");
                return;
            }
            return;
        }
        BranchNode branchNode = (BranchNode) layoutNode;
        String str2 = branchNode.getOrientation() == 0 ? "V" : "H";
        sb.append("Branch (");
        sb.append(str2);
        sb.append(", w=");
        sb.append(String.format("%.2f", Float.valueOf(branchNode.getWeight())));
        sb.append(", off=");
        sb.append(branchNode.isOffscreen());
        sb.append(", main=");
        sb.append(branchNode.getMainChildIndex());
        sb.append(")\n");
        String strConcat = str.concat(z ? "    " : "│   ");
        for (int i = 0; i < branchNode.getChildren().size(); i++) {
            LayoutNode layoutNode2 = branchNode.getChildren().get(i);
            boolean z2 = true;
            if (i != branchNode.getChildren().size() - 1) {
                z2 = false;
            }
            dumpLayoutNodeTreeRecursive(layoutNode2, strConcat, z2, sb);
        }
    }

    @Nullable
    public static WindowContainerToken getNewParentTokenForStage(@Nullable StageTaskListener stageTaskListener, @NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        DisplayAreaInfo displayAreaInfo;
        if (!DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() || stageTaskListener == null || stageTaskListener.getRunningTaskInfo() == null || (displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(stageTaskListener.getRunningTaskInfo().displayId)) == null) {
            return null;
        }
        return displayAreaInfo.token;
    }

    public static int getTargetWindowingModeWhenExitSplit(@NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, int i) {
        DisplayAreaInfo displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        Objects.requireNonNull(displayAreaInfo);
        return displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5 ? 1 : 0;
    }

    public static int getUserId(int i, @Nullable RecentTasksController recentTasksController) {
        if (recentTasksController == null) {
            return -1;
        }
        return getUserIdFromTaskInfo(recentTasksController.findTaskInBackground(i));
    }

    private static int getUserIdFromTaskInfo(TaskInfo taskInfo) {
        if (taskInfo != null) {
            return taskInfo.userId;
        }
        return -1;
    }

    public static boolean isFoldable(Resources resources) {
        return resources.getIntArray(R.array.config_longPressVibePattern).length != 0;
    }

    public static boolean isLargeScreen(Configuration configuration) {
        return configuration.smallestScreenWidthDp >= 600;
    }

    public static boolean isLeftRightSplit(boolean z, Configuration configuration, int i) {
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        return isLeftRightSplit(z, isLargeScreen(configuration), maxBounds.width() >= maxBounds.height(), i);
    }

    public static boolean isPartiallyOffscreen(int i, @SplitScreenConstants.PersistentSnapPosition int i2) {
        if (i2 == 3) {
            return i == 1;
        }
        if (i2 != 4) {
            if (i2 == 6) {
                return i == 2;
            }
            if (i2 != 7) {
                return false;
            }
        }
        return i == 0;
    }

    public static boolean isValidToSplit(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo != null && runningTaskInfo.supportsMultiWindowWithoutConstraints && ArrayUtils.contains(com.android.wm.shell.shared.split.SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, runningTaskInfo.getActivityType()) && ArrayUtils.contains(com.android.wm.shell.shared.split.SplitScreenConstants.CONTROLLED_WINDOWING_MODES, runningTaskInfo.getWindowingMode());
    }

    @SplitScreenConstants.SplitPosition
    public static int reverseSplitPosition(@SplitScreenConstants.SplitPosition int i) {
        if (i != 0) {
            return i != 1 ? -1 : 0;
        }
        return 1;
    }

    public static String splitFailureMessage(String str, String str2) {
        return CursorUtil$$ExternalSyntheticOutline0.m("(", str, ") Splitscreen aborted: ", str2);
    }

    public static void updateSplitLayoutConfig(@NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, int i, @Nullable SplitLayout splitLayout) {
        DisplayAreaInfo displayAreaInfo;
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() && (displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i)) != null) {
            Configuration configuration = displayAreaInfo.configuration;
            if (splitLayout == null || !splitLayout.updateConfiguration(configuration, i)) {
                return;
            }
            splitLayout.update(null, false);
        }
    }

    public static boolean isLargeScreen(Resources resources) {
        return isLargeScreen(resources.getConfiguration());
    }

    public static int getUserId(int i, ShellTaskOrganizer shellTaskOrganizer) {
        return getUserIdFromTaskInfo(shellTaskOrganizer.getRunningTaskInfo(i));
    }

    public static boolean isLeftRightSplit(boolean z, boolean z2, boolean z3, int i) {
        return (z && z2 && (i == 0 || !DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue())) ? !z3 : z3;
    }
}
