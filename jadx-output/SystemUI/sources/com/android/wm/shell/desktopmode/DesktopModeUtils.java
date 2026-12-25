package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.util.Size;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.DesktopModeCompatUtils;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopTaskPosition;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeUtils {
    public static final float DESKTOP_MODE_INITIAL_BOUNDS_SCALE = SystemProperties.getInt("persist.wm.debug.desktop_mode_initial_bounds_scale", 72) / 100.0f;
    private static final int DESKTOP_MODE_LANDSCAPE_APP_PADDING = SystemProperties.getInt("persist.wm.debug.desktop_mode_landscape_app_padding", 25);

    public static final float calculateAspectRatio(TaskInfo taskInfo) {
        Rect appBounds;
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        float f = appCompatTaskInfo.topNonResizableActivityAspectRatio;
        if (f > 0.0f) {
            return f;
        }
        if (appCompatTaskInfo.topActivityAppBounds.isEmpty()) {
            appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
            if (appBounds == null) {
                appBounds = taskInfo.configuration.windowConfiguration.getBounds();
            }
        } else {
            appBounds = taskInfo.appCompatTaskInfo.topActivityAppBounds;
            appBounds.getClass();
        }
        return Math.max(appBounds.height(), appBounds.width()) / Math.min(appBounds.height(), appBounds.width());
    }

    public static final Rect calculateDefaultDesktopTaskBounds(DisplayLayout displayLayout) {
        float fWidth = displayLayout.width();
        float f = DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
        int i = (int) (fWidth * f);
        int iHeight = (int) (displayLayout.height() * f);
        int iHeight2 = (displayLayout.height() - iHeight) / 2;
        int iWidth = (displayLayout.width() - i) / 2;
        return new Rect(iWidth, iHeight2, i + iWidth, iHeight + iHeight2);
    }

    private static final int calculateDropPositionOffset(float f, int i, int i2) {
        return (int) (i2 * (f / i));
    }

    private static final Size calculateIdealSize(Rect rect, float f) {
        return new Size((int) (rect.width() * f), (int) (rect.height() * f));
    }

    public static final Rect calculateInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo, float f, int i, Integer num) {
        ActivityInfo activityInfo;
        Rect rect = new Rect(0, 0, displayLayout.width(), displayLayout.height());
        float fCalculateAspectRatio = calculateAspectRatio(taskInfo);
        Size sizeCalculateIdealSize = calculateIdealSize(rect, f);
        Rect rect2 = new Rect();
        displayLayout.getStableBoundsForDesktopMode(rect2);
        if (!hasFullscreenOverride(taskInfo) && (activityInfo = taskInfo.topActivityInfo) != null) {
            int iIntValue = num != null ? num.intValue() : activityInfo.screenOrientation;
            int iComputeConfigOrientation = DesktopModeCompatUtils.computeConfigOrientation(rect2);
            if (iComputeConfigOrientation == 1) {
                int iWidth = rect.width() - (DESKTOP_MODE_LANDSCAPE_APP_PADDING * 2);
                if (!getCanChangeAspectRatio(taskInfo)) {
                    sizeCalculateIdealSize = ActivityInfo.isFixedOrientationLandscape(iIntValue) ? maximizeSizeGivenAspectRatio(taskInfo, new Size(iWidth, sizeCalculateIdealSize.getHeight()), fCalculateAspectRatio, i, Integer.valueOf(iIntValue)) : maximizeSizeGivenAspectRatio(taskInfo, sizeCalculateIdealSize, fCalculateAspectRatio, i, Integer.valueOf(iIntValue));
                } else if (ActivityInfo.isFixedOrientationLandscape(iIntValue)) {
                    sizeCalculateIdealSize = new Size(iWidth, taskInfo.appCompatTaskInfo.topActivityAppBounds.height());
                }
            } else if (iComputeConfigOrientation == 2) {
                if (!getCanChangeAspectRatio(taskInfo)) {
                    sizeCalculateIdealSize = maximizeSizeGivenAspectRatio(taskInfo, sizeCalculateIdealSize, fCalculateAspectRatio, i, Integer.valueOf(iIntValue));
                } else if (ActivityInfo.isFixedOrientationPortrait(iIntValue)) {
                    sizeCalculateIdealSize = new Size(taskInfo.appCompatTaskInfo.topActivityAppBounds.width(), sizeCalculateIdealSize.getHeight());
                }
            }
            return positionInScreen(sizeCalculateIdealSize, rect2);
        }
        return positionInScreen(sizeCalculateIdealSize, rect2);
    }

    public static /* synthetic */ Rect calculateInitialBounds$default(DisplayLayout displayLayout, TaskInfo taskInfo, float f, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        return calculateInitialBounds(displayLayout, taskInfo, f, i, num);
    }

    public static final Rect calculateMaximizeBounds(DisplayLayout displayLayout, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        if (runningTaskInfo.isResizeable) {
            return new Rect(rect);
        }
        return centerInArea(maximizeSizeGivenAspectRatio$default(runningTaskInfo, new Size(rect.width(), rect.height()), calculateAspectRatio(runningTaskInfo), freeformCaptionInsets(runningTaskInfo, displayLayout), null, 16, null), rect, rect.left, rect.top);
    }

    public static final void cascadeWindow(Context context, RecentTasksController recentTasksController, DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, Rect rect, DisplayLayout displayLayout, int i, Rect rect2, boolean z) {
        Rect rect3;
        Object next;
        if (rect2.isEmpty()) {
            displayLayout.getStableBoundsForDesktopMode(rect2);
        }
        Iterator<T> it = desktopRepository.getExpandedTasksIdsInDeskOrdered(i).iterator();
        while (true) {
            rect3 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (!desktopRepository.isClosingTask(((Number) next).intValue())) {
                    break;
                }
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            int iIntValue = num.intValue();
            TaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(iIntValue);
            if (runningTaskInfo == null) {
                runningTaskInfo = recentTasksController != null ? recentTasksController.findTaskInBackground(iIntValue) : null;
            }
            if (runningTaskInfo != null) {
                Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
                if (!bounds.isEmpty() || ((runningTaskInfo instanceof ActivityManager.RecentTaskInfo) && (bounds = runningTaskInfo.lastNonFullscreenBounds) != null && !bounds.isEmpty())) {
                    rect3 = bounds;
                }
                if (rect3 != null) {
                    DesktopTaskPositionKt.cascadeWindow(context.getResources(), rect2, rect3, rect, z);
                }
            }
        }
    }

    public static /* synthetic */ void cascadeWindow$default(Context context, RecentTasksController recentTasksController, DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, Rect rect, DisplayLayout displayLayout, int i, Rect rect2, boolean z, int i2, Object obj) {
        cascadeWindow(context, recentTasksController, desktopRepository, shellTaskOrganizer, rect, displayLayout, i, (i2 & 128) != 0 ? new Rect() : rect2, (i2 & 256) != 0 ? false : z);
    }

    public static final Rect centerInArea(Size size, Rect rect, int i, int i2) {
        int iHeight = (rect.height() - size.getHeight()) / 2;
        int iWidth = ((rect.width() - size.getWidth()) / 2) + i;
        int i3 = i2 + iHeight;
        return new Rect(iWidth, i3, size.getWidth() + iWidth, size.getHeight() + i3);
    }

    public static final ActivityOptions createActivityOptionsForStartTask(int i, DesksOrganizer desksOrganizer) {
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(5);
        activityOptionsMakeBasic.setSplashScreenStyle(1);
        if (i != -1) {
            desksOrganizer.addLaunchDeskToActivityOptions(activityOptionsMakeBasic, i);
        }
        return activityOptionsMakeBasic;
    }

    public static /* synthetic */ ActivityOptions createActivityOptionsForStartTask$default(int i, DesksOrganizer desksOrganizer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return createActivityOptionsForStartTask(i, desksOrganizer);
    }

    public static final Rect decideDesktopTaskPlacementBounds(Context context, RecentTasksController recentTasksController, DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2, Rect rect) {
        DisplayLayout displayLayout;
        if (rect != null && !rect.isEmpty()) {
            DisplayLayout displayLayout2 = displayController.getDisplayLayout(i);
            if (displayLayout2 == null) {
                return rect;
            }
            Rect rect2 = new Rect();
            displayLayout2.getStableBounds(rect2);
            Rect rect3 = new Rect(rect);
            rect3.offset(Math.max(rect2.left - rect3.left, 0), 0);
            rect3.offset(Math.min(rect2.right - rect3.right, 0), 0);
            rect3.offset(0, Math.max(rect2.top - rect3.top, 0));
            rect3.offset(0, Math.min(rect2.bottom - rect3.bottom, 0));
            rect3.intersect(rect2);
            return rect3;
        }
        Rect inheritedExistingTaskBounds = getInheritedExistingTaskBounds(desktopRepository, shellTaskOrganizer, runningTaskInfo, i2);
        if (!desktopRepository.isActiveTask(runningTaskInfo.taskId) && inheritedExistingTaskBounds != null) {
            return inheritedExistingTaskBounds;
        }
        if (desktopRepository.isVisibleTask(runningTaskInfo.taskId) || (displayLayout = displayController.getDisplayLayout(i)) == null) {
            return null;
        }
        Rect rect4 = new Rect();
        displayLayout.getStableBounds(rect4);
        Rect rect5 = new Rect(runningTaskInfo.configuration.windowConfiguration.getBounds());
        if (!runningTaskInfo.leafTaskBoundsFromOptions) {
            cascadeWindow$default(context, recentTasksController, desktopRepository, shellTaskOrganizer, rect5, displayLayout, i2, rect4, false, 256, null);
        }
        return rect5;
    }

    public static final int freeformCaptionInsets(TaskInfo taskInfo, DisplayLayout displayLayout) {
        if (taskInfo.appCompatTaskInfo.hasIsExcludeCaptionInsets()) {
            return displayLayout.captionBarHeight();
        }
        return 0;
    }

    private static final boolean getCanChangeAspectRatio(TaskInfo taskInfo) {
        return taskInfo.isResizeable && !taskInfo.appCompatTaskInfo.hasMinAspectRatioOverride();
    }

    public static final ComponentName getComponentNameForRememberedBounds(TaskInfo taskInfo) {
        ComponentName componentName = taskInfo.realActivity;
        return componentName == null ? taskInfo.baseActivity : componentName;
    }

    public static final int getDESKTOP_MODE_LANDSCAPE_APP_PADDING() {
        return DESKTOP_MODE_LANDSCAPE_APP_PADDING;
    }

    public static final int getFreeformCaptionInsets(TaskInfo taskInfo) {
        Rect appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
        if (appBounds != null) {
            return appBounds.top - taskInfo.configuration.windowConfiguration.getBounds().top;
        }
        return 0;
    }

    public static final Rect getInheritedExistingTaskBounds(DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, TaskInfo taskInfo, int i) {
        Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) desktopRepository.getExpandedTasksIdsInDeskOrdered(i));
        if (num == null) {
            return null;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(num.intValue());
        ComponentName componentName = runningTaskInfo != null ? runningTaskInfo.topActivity : null;
        ComponentName componentName2 = taskInfo.topActivity;
        int flags = taskInfo.baseIntent.getFlags();
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        int i2 = activityInfo != null ? activityInfo.launchMode : 0;
        if (componentName != null && componentName2 != null && Intrinsics.areEqual(componentName.getPackageName(), componentName2.getPackageName()) && taskInfo.userId == runningTaskInfo.userId && isLaunchingNewSingleTask(i2) && isClosingExitingInstance(flags)) {
            return runningTaskInfo.configuration.windowConfiguration.getBounds();
        }
        return null;
    }

    private static final boolean hasFullscreenOverride(TaskInfo taskInfo) {
        return taskInfo.appCompatTaskInfo.isUserFullscreenOverrideEnabled() || taskInfo.appCompatTaskInfo.isSystemFullscreenOverrideEnabled();
    }

    private static final boolean hasPortraitTopActivity(TaskInfo taskInfo, Integer num) {
        int iIntValue = num != null ? num.intValue() : -1;
        Rect appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
        return iIntValue != -1 ? ActivityInfo.isFixedOrientationPortrait(iIntValue) : taskInfo.appCompatTaskInfo.isTopActivityLetterboxed() ? taskInfo.appCompatTaskInfo.isTopActivityPillarboxShaped() : appBounds != null ? appBounds.height() > appBounds.width() : taskInfo.configuration.orientation == 1;
    }

    private static final boolean isClosingExitingInstance(int i) {
        return (32768 & i) != 0 || (i & 134217728) == 0;
    }

    private static final boolean isLaunchingNewSingleTask(int i) {
        return i == 2 || i == 3 || i == 4;
    }

    public static final boolean isTaskBoundsEqual(Rect rect, Rect rect2) {
        return Intrinsics.areEqual(rect, rect2);
    }

    public static final boolean isTaskMaximized(ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout) {
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        return runningTaskInfo.isResizeable ? isTaskBoundsEqual(bounds, rect) : isTaskWidthOrHeightEqual(bounds, rect);
    }

    public static final boolean isTaskWidthOrHeightEqual(Rect rect, Rect rect2) {
        return rect.width() == rect2.width() || rect.height() == rect2.height();
    }

    public static final Size maximizeSizeGivenAspectRatio(TaskInfo taskInfo, Size size, float f, int i, Integer num) {
        int iCeil;
        double dCeil;
        int height = size.getHeight() - i;
        int width = size.getWidth();
        if (num == null) {
            ActivityInfo activityInfo = taskInfo.topActivityInfo;
            num = activityInfo != null ? Integer.valueOf(activityInfo.screenOrientation) : null;
        }
        if (hasPortraitTopActivity(taskInfo, num)) {
            iCeil = (int) Math.ceil(height / f);
            if (iCeil > width) {
                dCeil = Math.ceil(width * f);
                height = (int) dCeil;
            }
            width = iCeil;
        } else {
            iCeil = (int) Math.ceil(height * f);
            if (iCeil > width) {
                dCeil = Math.ceil(width / f);
                height = (int) dCeil;
            }
            width = iCeil;
        }
        return new Size(width, height + i);
    }

    public static /* synthetic */ Size maximizeSizeGivenAspectRatio$default(TaskInfo taskInfo, Size size, float f, int i, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        return maximizeSizeGivenAspectRatio(taskInfo, size, f, i, num);
    }

    public static final void positionDragAndDropBounds(Rect rect, DragEvent dragEvent) {
        SurfaceControl dragSurface = dragEvent.getDragSurface();
        if (!DesktopExperienceFlags.ENABLE_INTERACTION_DEPENDENT_TAB_TEARING_BOUNDS.isTrue() || dragSurface == null || !dragSurface.isValid() || dragSurface.getWidth() == 0) {
            rect.offsetTo(((int) dragEvent.getX()) - (rect.width() / 2), (int) dragEvent.getY());
        } else {
            rect.offsetTo(((int) dragEvent.getX()) - calculateDropPositionOffset(dragEvent.getOffsetX(), dragSurface.getWidth(), rect.width()), (int) dragEvent.getY());
        }
    }

    private static final Rect positionInScreen(Size size, Rect rect) {
        Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
        Point topLeftCoordinates = DesktopTaskPosition.Center.INSTANCE.getTopLeftCoordinates(rect, rect2);
        rect2.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
        return rect2;
    }

    public static final Rect calculateInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo, float f) {
        return calculateInitialBounds$default(displayLayout, taskInfo, f, 0, null, 24, null);
    }

    public static final Rect calculateInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo, float f, int i) {
        return calculateInitialBounds$default(displayLayout, taskInfo, f, i, null, 16, null);
    }

    public static final Rect calculateInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo) {
        return calculateInitialBounds$default(displayLayout, taskInfo, 0.0f, 0, null, 28, null);
    }
}
