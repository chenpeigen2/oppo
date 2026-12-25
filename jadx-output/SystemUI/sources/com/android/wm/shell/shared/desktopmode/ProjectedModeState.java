package com.android.wm.shell.shared.desktopmode;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.IDisplayWindowListener;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProjectedModeState {
    private final IDisplayWindowListener.Stub callback;
    private final DesktopState desktopState;
    private final DisplayManager displayManager;
    private boolean isProjectedMode = getProjectedMode();

    public ProjectedModeState(Context context, DesktopState desktopState) {
        this.desktopState = desktopState;
        this.displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        IDisplayWindowListener.Stub stub = new IDisplayWindowListener.Stub() { // from class: com.android.wm.shell.shared.desktopmode.ProjectedModeState$callback$1
            public void onDesktopModeEligibleChanged(int i) {
                ProjectedModeState projectedModeState = this.this$0;
                projectedModeState.isProjectedMode = projectedModeState.getProjectedMode();
            }

            public void onDisplayAddSystemDecorations(int i) {
            }

            public void onDisplayAdded(int i) {
            }

            public void onDisplayAnimationsDisabledChanged(int i, boolean z) {
            }

            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
            }

            public void onDisplayRemoveSystemDecorations(int i) {
            }

            public void onDisplayRemoved(int i) {
            }

            public void onFixedRotationFinished(int i) {
            }

            public void onFixedRotationStarted(int i, int i2) {
            }

            public void onKeepClearAreasChanged(int i, List<Rect> list, List<Rect> list2) {
            }
        };
        this.callback = stub;
        IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
        if (windowManagerService != null) {
            windowManagerService.registerDisplayWindowListener(stub);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getProjectedMode() {
        DisplayManager displayManager;
        Display[] displays;
        if (DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() && !this.desktopState.isDesktopModeSupportedOnDisplay(0) && (displayManager = this.displayManager) != null && (displays = displayManager.getDisplays()) != null) {
            for (Display display : displays) {
                if (this.desktopState.isDesktopModeSupportedOnDisplay(display)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void destroy() {
        IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
        if (windowManagerService != null) {
            windowManagerService.unregisterDisplayWindowListener(this.callback);
        }
    }

    public final IDisplayWindowListener.Stub getCallback() {
        return this.callback;
    }

    public final DesktopState getDesktopState() {
        return this.desktopState;
    }

    public final boolean isProjectedMode() {
        return this.isProjectedMode;
    }
}
