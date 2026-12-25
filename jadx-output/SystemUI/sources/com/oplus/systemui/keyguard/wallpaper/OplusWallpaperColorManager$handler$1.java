package com.oplus.systemui.keyguard.wallpaper;

import android.os.Message;
import com.oplus.dispatch.OCDHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperColorManager$handler$1 extends OCDHandler {
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            OplusWallpaperColorManager.wallpaperLargeScreenCache.reset();
        } else {
            if (i != 2) {
                return;
            }
            OplusWallpaperColorManager.wallpaperSmallScreenCache.reset();
        }
    }
}
