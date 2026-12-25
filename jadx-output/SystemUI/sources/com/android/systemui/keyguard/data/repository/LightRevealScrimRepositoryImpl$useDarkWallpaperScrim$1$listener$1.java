package com.android.systemui.keyguard.data.repository;

import android.app.WallpaperColors;
import com.android.internal.colorextraction.ColorExtractor;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1$listener$1 implements ColorExtractor.OnColorsChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ LightRevealScrimRepositoryImpl this$0;

    public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
        LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl = this.this$0;
        ProducerScope producerScope = this.$$this$callbackFlow;
        WallpaperColors wallpaperColors = lightRevealScrimRepositoryImpl.colorExtractor.getWallpaperColors(2);
        if (wallpaperColors != null) {
            producerScope.mo11133trySendJP2dKIU(Boolean.valueOf((wallpaperColors.getColorHints() & 1) > 0));
        }
    }
}
