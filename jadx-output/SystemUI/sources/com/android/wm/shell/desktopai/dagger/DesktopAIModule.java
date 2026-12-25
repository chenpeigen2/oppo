package com.android.wm.shell.desktopai.dagger;

import android.annotation.NonNull;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.api.IUserContextService;
import com.android.wm.shell.desktopai.core.CujHandlerRegistry;
import com.android.wm.shell.desktopai.core.DesktopAiOrchestrator;
import com.android.wm.shell.desktopai.core.MockUserContextService;
import com.android.wm.shell.desktopai.core.OverviewTriggerSource;
import com.android.wm.shell.desktopai.core.TriggerManager;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.util.List;
import java.util.Optional;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DesktopAIModule {
    @WMSingleton
    public static DesktopAiOrchestrator provideDesktopAIOrchestrator(@NonNull ITriggerManager iTriggerManager, @NonNull CujHandlerRegistry cujHandlerRegistry) {
        return new DesktopAiOrchestrator(iTriggerManager, cujHandlerRegistry);
    }

    @WMSingleton
    public static Optional<DesktopAiInitializer> provideDesktopAiInitializer(Provider provider) {
        return Optional.empty();
    }

    @WMSingleton
    public static ITriggerManager provideITriggerManager(@NonNull ShellInit shellInit, @NonNull OverviewTriggerSource overviewTriggerSource) {
        return new TriggerManager(shellInit, List.of(overviewTriggerSource));
    }

    @WMSingleton
    public static OverviewTriggerSource provideOverviewTriggerSource(@NonNull ShellController shellController) {
        return new OverviewTriggerSource(shellController);
    }

    @WMSingleton
    public static IUserContextService provideUserContextService(@NonNull ITriggerManager iTriggerManager) {
        return new MockUserContextService();
    }
}
