package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.pip.phone.PipMotionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1Module_ProvidePipMotionHelperFactory implements Factory {
    private final Provider contextProvider;
    private final Provider floatingContentCoordinatorProvider;
    private final Provider mainExecutorProvider;
    private final Provider menuControllerProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipPerfHintControllerOptionalProvider;
    private final Provider pipSnapAlgorithmProvider;
    private final Provider pipTaskOrganizerProvider;
    private final Provider pipTransitionControllerProvider;

    private Pip1Module_ProvidePipMotionHelperFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.pipBoundsStateProvider = provider3;
        this.pipTaskOrganizerProvider = provider4;
        this.menuControllerProvider = provider5;
        this.pipSnapAlgorithmProvider = provider6;
        this.pipTransitionControllerProvider = provider7;
        this.floatingContentCoordinatorProvider = provider8;
        this.pipPerfHintControllerOptionalProvider = provider9;
    }

    public static Pip1Module_ProvidePipMotionHelperFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new Pip1Module_ProvidePipMotionHelperFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static PipMotionHelper providePipMotionHelper(Context context, ShellExecutor shellExecutor, PipBoundsState pipBoundsState, PipTaskOrganizer pipTaskOrganizer, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, PipTransitionController pipTransitionController, FloatingContentCoordinator floatingContentCoordinator, Optional<PipPerfHintController> optional) {
        PipMotionHelper pipMotionHelperProvidePipMotionHelper = Pip1Module.providePipMotionHelper(context, shellExecutor, pipBoundsState, pipTaskOrganizer, phonePipMenuController, pipSnapAlgorithm, pipTransitionController, floatingContentCoordinator, optional);
        pipMotionHelperProvidePipMotionHelper.getClass();
        return pipMotionHelperProvidePipMotionHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipMotionHelper get() {
        return providePipMotionHelper((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipTaskOrganizer) this.pipTaskOrganizerProvider.get(), (PhonePipMenuController) this.menuControllerProvider.get(), (PipSnapAlgorithm) this.pipSnapAlgorithmProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (FloatingContentCoordinator) this.floatingContentCoordinatorProvider.get(), (Optional) this.pipPerfHintControllerOptionalProvider.get());
    }
}
