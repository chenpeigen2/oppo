package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideFullscreenUnfoldTaskAnimatorFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider shellControllerProvider;
    private final Provider unfoldBackgroundControllerProvider;

    private WMShellModule_ProvideFullscreenUnfoldTaskAnimatorFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.unfoldBackgroundControllerProvider = provider2;
        this.shellControllerProvider = provider3;
        this.displayInsetsControllerProvider = provider4;
    }

    public static WMShellModule_ProvideFullscreenUnfoldTaskAnimatorFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideFullscreenUnfoldTaskAnimatorFactory(provider, provider2, provider3, provider4);
    }

    public static FullscreenUnfoldTaskAnimator provideFullscreenUnfoldTaskAnimator(Context context, UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, DisplayInsetsController displayInsetsController) {
        FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimatorProvideFullscreenUnfoldTaskAnimator = WMShellModule.provideFullscreenUnfoldTaskAnimator(context, unfoldBackgroundController, shellController, displayInsetsController);
        fullscreenUnfoldTaskAnimatorProvideFullscreenUnfoldTaskAnimator.getClass();
        return fullscreenUnfoldTaskAnimatorProvideFullscreenUnfoldTaskAnimator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FullscreenUnfoldTaskAnimator get() {
        return provideFullscreenUnfoldTaskAnimator((Context) this.contextProvider.get(), (UnfoldBackgroundController) this.unfoldBackgroundControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get());
    }
}
