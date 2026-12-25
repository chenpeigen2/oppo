package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideSplitTaskUnfoldAnimatorBaseFactory implements Factory {
    private final Provider backgroundControllerProvider;
    private final Provider contextProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider executorProvider;
    private final Provider shellControllerProvider;
    private final Provider splitScreenOptionalProvider;

    private WMShellModule_ProvideSplitTaskUnfoldAnimatorBaseFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.backgroundControllerProvider = provider2;
        this.shellControllerProvider = provider3;
        this.executorProvider = provider4;
        this.splitScreenOptionalProvider = provider5;
        this.displayInsetsControllerProvider = provider6;
    }

    public static WMShellModule_ProvideSplitTaskUnfoldAnimatorBaseFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvideSplitTaskUnfoldAnimatorBaseFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static Optional<SplitTaskUnfoldAnimator> provideSplitTaskUnfoldAnimatorBase(Context context, UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, ShellExecutor shellExecutor, Lazy lazy, DisplayInsetsController displayInsetsController) {
        Optional<SplitTaskUnfoldAnimator> optionalProvideSplitTaskUnfoldAnimatorBase = WMShellModule.provideSplitTaskUnfoldAnimatorBase(context, unfoldBackgroundController, shellController, shellExecutor, lazy, displayInsetsController);
        optionalProvideSplitTaskUnfoldAnimatorBase.getClass();
        return optionalProvideSplitTaskUnfoldAnimatorBase;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<SplitTaskUnfoldAnimator> get() {
        return provideSplitTaskUnfoldAnimatorBase((Context) this.contextProvider.get(), (UnfoldBackgroundController) this.backgroundControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellExecutor) this.executorProvider.get(), DoubleCheck.lazy(this.splitScreenOptionalProvider), (DisplayInsetsController) this.displayInsetsControllerProvider.get());
    }
}
