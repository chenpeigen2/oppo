package com.android.wm.shell.compatui.letterbox.roundedcorners;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RoundedCornersLetterboxController_Factory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider roundedCornersSurfaceBuilderProvider;
    private final Provider taskRepositoryProvider;

    private RoundedCornersLetterboxController_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.animExecutorProvider = provider;
        this.roundedCornersSurfaceBuilderProvider = provider2;
        this.taskRepositoryProvider = provider3;
    }

    public static RoundedCornersLetterboxController_Factory create(Provider provider, Provider provider2, Provider provider3) {
        return new RoundedCornersLetterboxController_Factory(provider, provider2, provider3);
    }

    public static RoundedCornersLetterboxController newInstance(ShellExecutor shellExecutor, RoundedCornersSurfaceBuilder roundedCornersSurfaceBuilder, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        return new RoundedCornersLetterboxController(shellExecutor, roundedCornersSurfaceBuilder, letterboxTaskInfoRepository);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public RoundedCornersLetterboxController get() {
        return newInstance((ShellExecutor) this.animExecutorProvider.get(), (RoundedCornersSurfaceBuilder) this.roundedCornersSurfaceBuilderProvider.get(), (LetterboxTaskInfoRepository) this.taskRepositoryProvider.get());
    }
}
