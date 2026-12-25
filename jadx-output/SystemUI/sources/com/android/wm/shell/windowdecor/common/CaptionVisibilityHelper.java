package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.view.Display;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CaptionVisibilityHelper {
    private final Optional<BubbleController> bubbleController;
    private final DesktopModeCompatPolicy desktopModeCompatPolicy;
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final LockTaskChangeListener lockTaskChangeListener;
    private SplitScreenController splitScreenController;

    public CaptionVisibilityHelper(DisplayController displayController, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, Optional<BubbleController> optional, LockTaskChangeListener lockTaskChangeListener) {
        this.displayController = displayController;
        this.desktopModeCompatPolicy = desktopModeCompatPolicy;
        this.desktopState = desktopState;
        this.bubbleController = optional;
        this.lockTaskChangeListener = lockTaskChangeListener;
    }

    private final boolean allowedForDisplay(Display display) {
        if (display.getType() != 1 && !this.displayController.isDisplayInTopology(display.getDisplayId())) {
            return false;
        }
        if (this.desktopState.isDesktopModeSupportedOnDisplay(display)) {
            return true;
        }
        return this.desktopState.overridesShowAppHandle() && display.getMinSizeDimensionDp() >= 600.0f;
    }

    private final boolean allowedForTask(ActivityManager.RunningTaskInfo runningTaskInfo, Display display, boolean z) {
        SplitScreenController splitScreenController;
        if (runningTaskInfo.getWindowingMode() == 5) {
            return true;
        }
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS;
        if (desktopExperienceFlags.isTrue() && this.lockTaskChangeListener.isTaskLocked()) {
            return false;
        }
        if (desktopExperienceFlags.isTrue() && z) {
            return false;
        }
        if ((!desktopExperienceFlags.isTrue() && (splitScreenController = this.splitScreenController) != null && splitScreenController.isTaskRootOrStageRoot(runningTaskInfo.taskId)) || this.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
            return false;
        }
        boolean z2 = display.getMinSizeDimensionDp() >= 600.0f;
        if (!this.desktopState.canEnterDesktopMode() && this.desktopState.overridesShowAppHandle() && !z2) {
            return false;
        }
        if (!BubbleFlagHelper.enableBubbleToFullscreen() || this.desktopState.isDesktopModeSupportedOnDisplay(display) || runningTaskInfo.getWindowingMode() == 1) {
            return ((!desktopExperienceFlags.isTrue() && (runningTaskInfo.getActivityType() != 1 || DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo))) || !this.desktopState.canEnterDesktopModeOrShowAppHandle() || runningTaskInfo.getWindowingMode() == 2 || runningTaskInfo.configuration.windowConfiguration.isAlwaysOnTop() || allowedForTask$isBubble(runningTaskInfo, this)) ? false : true;
        }
        return false;
    }

    private static final boolean allowedForTask$isBubble(final ActivityManager.RunningTaskInfo runningTaskInfo, CaptionVisibilityHelper captionVisibilityHelper) {
        if (!BubbleFlagHelper.enableCreateAnyBubble()) {
            return false;
        }
        Object objOrElse = captionVisibilityHelper.bubbleController.map(new Function() { // from class: com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper$allowedForTask$isBubble$1
            @Override // java.util.function.Function
            public final Boolean apply(BubbleController bubbleController) {
                return Boolean.valueOf(bubbleController.hasStableBubbleForTask(runningTaskInfo.taskId) || (BubbleFlagHelper.enableRootTaskForBubble() && bubbleController.getBubbleHelper().isAppBubbleTask(runningTaskInfo)));
            }
        }).orElse(Boolean.FALSE);
        objOrElse.getClass();
        return ((Boolean) objOrElse).booleanValue();
    }

    public final SplitScreenController getSplitScreenController() {
        return this.splitScreenController;
    }

    public final void setSplitScreenController(SplitScreenController splitScreenController) {
        this.splitScreenController = splitScreenController;
    }

    public final boolean shouldCreateCaption(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        Display display = this.displayController.getDisplay(runningTaskInfo.displayId);
        if (display == null) {
            return false;
        }
        return !DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() ? allowedForTask(runningTaskInfo, display, z) : allowedForTask(runningTaskInfo, display, z) && allowedForDisplay(display);
    }
}
