package com.android.systemui.statusbar.lockscreen;

import com.android.internal.colorextraction.ColorExtractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$onColorsChangedListener$1 implements ColorExtractor.OnColorsChangedListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
        if (i == 2) {
            LockscreenSmartspaceController.access$updateBackgroundColorFromWallpaper(this.this$0);
        }
    }
}
