package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideShellTaskOrganizerFactory implements Factory {
    private final Provider compatUIProvider;
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider recentTasksOptionalProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider unfoldAnimationControllerProvider;

    private WMShellBaseModule_ProvideShellTaskOrganizerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.rootTaskDisplayAreaOrganizerProvider = provider4;
        this.compatUIProvider = provider5;
        this.unfoldAnimationControllerProvider = provider6;
        this.recentTasksOptionalProvider = provider7;
        this.mainExecutorProvider = provider8;
    }

    public static WMShellBaseModule_ProvideShellTaskOrganizerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellBaseModule_ProvideShellTaskOrganizerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static ShellTaskOrganizer provideShellTaskOrganizer(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Optional<CompatUIHandler> optional, Optional<UnfoldAnimationController> optional2, Optional<RecentTasksController> optional3, ShellExecutor shellExecutor) {
        ShellTaskOrganizer shellTaskOrganizerProvideShellTaskOrganizer = WMShellBaseModule.provideShellTaskOrganizer(context, shellInit, shellCommandHandler, rootTaskDisplayAreaOrganizer, optional, optional2, optional3, shellExecutor);
        shellTaskOrganizerProvideShellTaskOrganizer.getClass();
        return shellTaskOrganizerProvideShellTaskOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellTaskOrganizer get() {
        return provideShellTaskOrganizer((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (Optional) this.compatUIProvider.get(), (Optional) this.unfoldAnimationControllerProvider.get(), (Optional) this.recentTasksOptionalProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
