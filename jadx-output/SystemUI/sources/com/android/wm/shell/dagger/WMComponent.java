package com.android.wm.shell.dagger;

import android.os.HandlerThread;
import com.android.wm.shell.appzoomout.AppZoomOut;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.displayareahelper.DisplayAreaHelper;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.scrolltotop.ScrollToTop;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.sysui.ShellInterface;
import com.android.wm.shell.taskview.TaskViewFactory;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public interface WMComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        WMComponent build();

        Builder setShellMainThread(@ShellMainThread HandlerThread handlerThread);
    }

    @WMSingleton
    Optional<AppHandles> getAppHandles();

    @WMSingleton
    Optional<AppZoomOut> getAppZoomOut();

    @WMSingleton
    Optional<BackAnimation> getBackAnimation();

    @WMSingleton
    Optional<com.android.wm.shell.bubbles.Bubbles> getBubbles();

    @WMSingleton
    Optional<DesktopMode> getDesktopMode();

    @WMSingleton
    Optional<DisplayAreaHelper> getDisplayAreaHelper();

    @WMSingleton
    KeyguardTransitions getKeyguardTransitions();

    @WMSingleton
    Optional<OneHanded> getOneHanded();

    @WMSingleton
    Optional<Pip> getPip();

    @WMSingleton
    Optional<RecentTasks> getRecentTasks();

    @WMSingleton
    Optional<ScrollToTop> getScrollToTop();

    @WMSingleton
    ShellInterface getShell();

    @WMSingleton
    ShellTransitions getShellTransitions();

    @WMSingleton
    Optional<SplitScreen> getSplitScreen();

    @WMSingleton
    Optional<StartingSurface> getStartingSurface();

    @WMSingleton
    Optional<TaskViewFactory> getTaskViewFactory();

    default void init() {
        getShell().onInit();
    }

    void inject(BubbleBarExpandedView bubbleBarExpandedView);
}
