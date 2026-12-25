package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.view.Display;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShellDesktopStateImpl implements ShellDesktopState, DesktopState {
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final FocusTransitionObserver focusTransitionObserver;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;

    public ShellDesktopStateImpl(DesktopState desktopState, DesktopUserRepositories desktopUserRepositories, FocusTransitionObserver focusTransitionObserver, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer) {
        this.desktopState = desktopState;
        this.desktopUserRepositories = desktopUserRepositories;
        this.focusTransitionObserver = focusTransitionObserver;
        this.shellController = shellController;
        this.shellTaskOrganizer = shellTaskOrganizer;
    }

    private final boolean isActiveDeskInteractive(int i) {
        Integer activeDeskId = this.desktopUserRepositories.getProfile(this.shellController.getCurrentUserId()).getActiveDeskId(i);
        if (activeDeskId != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(activeDeskId.intValue());
            if (runningTaskInfo != null) {
                return runningTaskInfo.isInteractive;
            }
        }
        return false;
    }

    private final boolean isHomeFocused(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(this.focusTransitionObserver.getFocusedTaskIdOnDisplay(i));
        return runningTaskInfo == null || runningTaskInfo.getActivityType() == 2;
    }

    private final boolean isHomeOrDesktopWallpaperInteractive(int i) {
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        runningTasks.getClass();
        if (runningTasks != null && runningTasks.isEmpty()) {
            return false;
        }
        int size = runningTasks.size();
        int i2 = 0;
        while (i2 < size) {
            ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(i2);
            i2++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
            if (runningTaskInfo2.getActivityType() == 2 || DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo2)) {
                if (runningTaskInfo2.isInteractive) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isInDesktop(int i) {
        return this.desktopUserRepositories.getProfile(this.shellController.getCurrentUserId()).getActiveDeskId(i) != null;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean canEnterDesktopMode() {
        return this.desktopState.canEnterDesktopMode();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean canEnterDesktopModeOrShowAppHandle() {
        return this.desktopState.canEnterDesktopModeOrShowAppHandle();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean canShowDesktopExperienceDevOption() {
        return this.desktopState.canShowDesktopExperienceDevOption();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean canShowDesktopModeDevOption() {
        return this.desktopState.canShowDesktopModeDevOption();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public void destroy() {
        this.desktopState.destroy();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean enableMultipleDesktops() {
        return this.desktopState.enableMultipleDesktops();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean enterDesktopByDefaultOnFreeformDisplay() {
        return this.desktopState.enterDesktopByDefaultOnFreeformDisplay();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean getShouldShowHomeBehindDesktop() {
        return this.desktopState.getShouldShowHomeBehindDesktop();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDesktopModeSupportedOnDisplay(int i) {
        return this.desktopState.isDesktopModeSupportedOnDisplay(i);
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDeviceEligibleForDesktopMode() {
        return this.desktopState.isDeviceEligibleForDesktopMode();
    }

    @Override // com.android.wm.shell.desktopmode.ShellDesktopState
    public boolean isEligibleWindowDropTarget(int i) {
        if (isActiveDeskInteractive(i)) {
            return true;
        }
        return isDesktopModeSupportedOnDisplay(i) && isHomeOrDesktopWallpaperInteractive(i);
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isFreeformEnabled() {
        return this.desktopState.isFreeformEnabled();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isProjectedMode() {
        return this.desktopState.isProjectedMode();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean overridesShowAppHandle() {
        return this.desktopState.overridesShowAppHandle();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDesktopModeSupportedOnDisplay(Display display) {
        return this.desktopState.isDesktopModeSupportedOnDisplay(display);
    }
}
