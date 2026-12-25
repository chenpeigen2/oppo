package com.android.systemui.wallpapers.dagger;

import com.android.systemui.CoreStartable;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WallpaperModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CoreStartable provideWallpaperFocalAreaInteractor(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
            return wallpaperFocalAreaInteractor;
        }

        public final boolean providesWallpaperPresentationEnabled() {
            return true;
        }
    }
}
