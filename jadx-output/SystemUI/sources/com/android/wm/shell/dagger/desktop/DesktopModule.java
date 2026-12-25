package com.android.wm.shell.dagger.desktop;

import android.annotation.NonNull;
import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.dagger.DynamicOverride;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopmode.DesktopModeShellCommandHandler;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DesktopModule {
    @WMSingleton
    public static DesksController provideDesksController(@NonNull ShellController shellController, @NonNull @DynamicOverride DesktopUserRepositories desktopUserRepositories, @NonNull DesktopConfig desktopConfig, @NonNull DesktopState desktopState, @NonNull DisplayController displayController, @NonNull @DynamicOverride DesksOrganizer desksOrganizer, @NonNull ShellTaskOrganizer shellTaskOrganizer) {
        return new DesksController(shellController, desktopUserRepositories, desktopConfig, desktopState, displayController, desksOrganizer, shellTaskOrganizer);
    }

    @WMSingleton
    public static DesktopModeShellCommandHandler provideDesktopModeShellCommandHandler(Optional<DesktopTasksController> optional, FocusTransitionObserver focusTransitionObserver, @DynamicOverride DesktopUserRepositories desktopUserRepositories, ShellDesktopState shellDesktopState, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellInit shellInit, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        return new DesktopModeShellCommandHandler(optional, focusTransitionObserver, desktopUserRepositories, shellController, shellDesktopState, shellCommandHandler, shellInit, desktopHomeScreenPeekController);
    }

    @WMSingleton
    public static DesktopTasksTransitionHandler provideDesktopTasksTransitionHandler(Transitions transitions, ShellInit shellInit, ShellDesktopState shellDesktopState, Optional<DesktopTasksController> optional) {
        return new DesktopTasksTransitionHandler(transitions, shellInit, shellDesktopState, optional);
    }

    @WMSingleton
    public static DesktopWallpaperActivityUtils provideDesktopWallpaperActivityUtils(ShellDesktopState shellDesktopState) {
        return new DesktopWallpaperActivityUtils(shellDesktopState);
    }

    @WMSingleton
    public static DesktopHomeScreenPeekController providePeekController(Context context, DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandler, DisplayController displayController, ShellController shellController, @DynamicOverride DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityUtils desktopWallpaperActivityUtils, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        return new DesktopHomeScreenPeekController(context, desktopHomeScreenPeekTransitionHandler, displayController, shellController, desktopUserRepositories, shellTaskOrganizer, desktopWallpaperActivityUtils, desktopWallpaperActivityTokenProvider);
    }

    @WMSingleton
    public static DesktopHomeScreenPeekTransitionHandler providePeekTransitionHandler(@ShellMainThread ShellExecutor shellExecutor, Transitions transitions, TransactionSupplier transactionSupplier, ShellController shellController, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        return new DesktopHomeScreenPeekTransitionHandler(shellExecutor, transitions, transactionSupplier, shellController, desktopUserRepositories, desktopWallpaperActivityTokenProvider);
    }

    @WMSingleton
    public static SnapController provideSnapController() {
        return new SnapController();
    }
}
