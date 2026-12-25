package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.AlwaysOnTopMode;
import com.android.wm.shell.hierarchy.experimental.HandheldRootMode;
import com.android.wm.shell.hierarchy.experimental.MultiContainerMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.PipMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModes;
import com.android.wm.shell.sysui.ShellInit;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule {
    @WMSingleton
    public final AlwaysOnTopMode provideAlwaysOnTopMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        return new AlwaysOnTopMode(context, containerHierarchy, handheldModeRequester);
    }

    @WMSingleton
    public final HandheldModeRequester provideHandheldModeRequester(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        return new HandheldModeRequester(lazy, lazy2, lazy3, lazy4);
    }

    @WMSingleton
    public final HandheldRootMode provideHandheldRootMode() {
        return new HandheldRootMode();
    }

    @WMSingleton
    public final MultiContainerMode provideMultiContainerMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        return new MultiContainerMode(context, containerHierarchy, handheldModeRequester);
    }

    @WMSingleton
    public final FormFactorModes provideOverrideFormFactorModes(ContainerHierarchy containerHierarchy, HandheldRootMode handheldRootMode, AlwaysOnTopMode alwaysOnTopMode, MultiContainerMode multiContainerMode, SplitMode splitMode, PipMode pipMode, ShellInit shellInit) {
        return new HandheldModes(containerHierarchy, handheldRootMode, alwaysOnTopMode, multiContainerMode, splitMode, pipMode, shellInit);
    }

    @WMSingleton
    public final PipMode providePipMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        return new PipMode(context, containerHierarchy, handheldModeRequester);
    }

    @WMSingleton
    public final SplitMode provideSplitMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        return new SplitMode(context, containerHierarchy, handheldModeRequester);
    }
}
