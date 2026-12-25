package com.oplus.systemui.dagger;

import android.os.Handler;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.InitController;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.dagger.ContextComponentHelper;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.keyguard.CustomizationProvider;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.people.PeopleProvider;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.sysui.ShellInterface;
import com.oplus.systemui.OplusDependencyImpl;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider;
import com.oplus.systemui.keyguard.wallpaper.pictorial.OplusKeyguardRequestProvider;
import com.oplus.systemui.qs.dagger.OplusQSFragmentComponent;
import com.oplus.systemui.statusbar.seeding.SeedlingCardProvider;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusReferenceSysUIComponent extends SysUIComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder extends SysUIComponent.Builder {
        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        OplusReferenceSysUIComponent build();

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setAppHandles(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setAppZoomOut(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setBackAnimation(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setBubbles(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setDesktopMode(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setDisplayAreaHelper(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setKeyguardTransitions(KeyguardTransitions keyguardTransitions);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setOneHanded(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setPip(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setRecentTasks(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setScrollToTop(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setShell(ShellInterface shellInterface);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setShellTransitions(ShellTransitions shellTransitions);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setSplitScreen(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setStartingSurface(Optional optional);

        @Override // com.android.systemui.dagger.SysUIComponent.Builder
        /* synthetic */ SysUIComponent.Builder setTaskViewFactory(Optional optional);
    }

    @Override // com.android.systemui.dagger.SysUIComponent
    OplusDependencyImpl createDependencyEx();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ Handler getBackgroundHandler();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ ConfigurationController getConfigurationController();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ ConfigurationForwarder getConfigurationForwarder();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ ContextComponentHelper getContextComponentHelper();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ InitController getInitController();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ LockPatternUtils getLockPatternUtils();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ Executor getMainExecutor();

    OplusQSFragmentComponent.Factory getOplusQSFragmentComponentFactory();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ Map getPerUserStartables();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ Map getStartableDependencies();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ Map getStartables();

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ void inject(SystemUIAppComponentFactoryBase systemUIAppComponentFactoryBase);

    void inject(CustomizationProvider customizationProvider);

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ void inject(KeyguardSliceProvider keyguardSliceProvider);

    @Override // com.android.systemui.dagger.SysUIComponent
    /* synthetic */ void inject(PeopleProvider peopleProvider);

    void inject(PersonalityDataProvider personalityDataProvider);

    void inject(OplusKeyguardRequestProvider oplusKeyguardRequestProvider);

    void inject(SeedlingCardProvider seedlingCardProvider);
}
