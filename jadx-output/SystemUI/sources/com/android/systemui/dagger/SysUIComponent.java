package com.android.systemui.dagger;

import android.os.Handler;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.InitController;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.people.PeopleProvider;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.appzoomout.AppZoomOut;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.displayareahelper.DisplayAreaHelper;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.scrolltotop.ScrollToTop;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.sysui.ShellInterface;
import com.android.wm.shell.taskview.TaskViewFactory;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SysUIComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        SysUIComponent build();

        Builder setAppHandles(Optional<AppHandles> optional);

        Builder setAppZoomOut(Optional<AppZoomOut> optional);

        Builder setBackAnimation(Optional<BackAnimation> optional);

        Builder setBubbles(Optional<Bubbles> optional);

        Builder setDesktopMode(Optional<DesktopMode> optional);

        Builder setDisplayAreaHelper(Optional<DisplayAreaHelper> optional);

        Builder setKeyguardTransitions(KeyguardTransitions keyguardTransitions);

        Builder setOneHanded(Optional<OneHanded> optional);

        Builder setPip(Optional<Pip> optional);

        Builder setRecentTasks(Optional<RecentTasks> optional);

        Builder setScrollToTop(Optional<ScrollToTop> optional);

        Builder setShell(ShellInterface shellInterface);

        Builder setShellTransitions(ShellTransitions shellTransitions);

        Builder setSplitScreen(Optional<SplitScreen> optional);

        Builder setStartingSurface(Optional<StartingSurface> optional);

        Builder setTaskViewFactory(Optional<TaskViewFactory> optional);
    }

    Dependency createDependency();

    DependencyEx createDependencyEx();

    DumpManager createDumpManager();

    Handler getBackgroundHandler();

    ConfigurationController getConfigurationController();

    ConfigurationForwarder getConfigurationForwarder();

    ContextComponentHelper getContextComponentHelper();

    InitController getInitController();

    LockPatternUtils getLockPatternUtils();

    Executor getMainExecutor();

    Map<Class<?>, Provider> getPerUserStartables();

    Map<Class<?>, Set<Class<? extends CoreStartable>>> getStartableDependencies();

    Map<Class<?>, Provider> getStartables();

    void inject(SystemUIAppComponentFactoryBase systemUIAppComponentFactoryBase);

    void inject(KeyguardSliceProvider keyguardSliceProvider);

    void inject(PeopleProvider peopleProvider);

    BootCompleteCacheImpl provideBootCacheImpl();
}
