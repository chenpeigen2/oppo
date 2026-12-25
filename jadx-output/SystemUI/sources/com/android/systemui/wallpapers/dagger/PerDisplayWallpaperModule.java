package com.android.systemui.wallpapers.dagger;

import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.domain.interactor.NoOpDisplayWallpaperPresentationInteractor;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PerDisplayWallpaperModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Set<SystemUIDisplaySubcomponent.LifecycleListener> bindWallpaperPresentationManagerLifecycleListener(boolean z, Provider provider) {
            return z ? SetsKt__SetsJVMKt.setOf(provider.get()) : SetsKt__SetsKt.emptySet();
        }

        public final DisplayWallpaperPresentationInteractor bindsDisplayWallpaperPresentationInteractor(boolean z, Provider provider) {
            if (!z) {
                return NoOpDisplayWallpaperPresentationInteractor.INSTANCE;
            }
            Object obj = provider.get();
            obj.getClass();
            return (DisplayWallpaperPresentationInteractor) obj;
        }
    }
}
