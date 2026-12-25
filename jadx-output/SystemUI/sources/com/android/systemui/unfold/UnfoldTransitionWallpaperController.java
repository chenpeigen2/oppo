package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.util.WallpaperController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldTransitionWallpaperController {
    private final UnfoldTransitionProgressProvider unfoldTransitionProgressProvider;
    private final WallpaperController wallpaperController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ UnfoldTransitionWallpaperController this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            this.this$0.wallpaperController.setUnfoldTransitionZoom(0.0f);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            this.this$0.wallpaperController.setUnfoldTransitionZoom(1.0f - f);
        }
    }

    public UnfoldTransitionWallpaperController(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider, WallpaperController wallpaperController) {
        this.unfoldTransitionProgressProvider = unfoldTransitionProgressProvider;
        this.wallpaperController = wallpaperController;
    }

    public final void init() {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = this.unfoldTransitionProgressProvider;
        TransitionListener transitionListener = new TransitionListener();
        transitionListener.this$0 = this;
        VarHandle.storeStoreFence();
        unfoldTransitionProgressProvider.addCallback(transitionListener);
    }
}
