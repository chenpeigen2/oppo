package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NoOpDisplayWallpaperPresentationInteractor implements DisplayWallpaperPresentationInteractor {
    public static final NoOpDisplayWallpaperPresentationInteractor INSTANCE = new NoOpDisplayWallpaperPresentationInteractor();
    private static final StateFlow presentationFactoryFlow = StateFlowKt.MutableStateFlow(DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE);

    @Override // com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor
    public StateFlow getPresentationFactoryFlow() {
        return presentationFactoryFlow;
    }
}
