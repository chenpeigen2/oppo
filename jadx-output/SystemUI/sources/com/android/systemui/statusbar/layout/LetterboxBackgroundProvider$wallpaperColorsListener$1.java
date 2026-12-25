package com.android.systemui.statusbar.layout;

import android.app.WallpaperColors;
import android.app.WallpaperManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LetterboxBackgroundProvider$wallpaperColorsListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ LetterboxBackgroundProvider this$0;

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
        this.this$0.fetchBackgroundColorInfo();
    }
}
