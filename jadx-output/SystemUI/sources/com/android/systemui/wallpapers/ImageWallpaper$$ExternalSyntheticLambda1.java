package com.android.systemui.wallpapers;

import android.content.res.Configuration;
import android.util.Log;
import com.android.systemui.wallpapers.ImageWallpaper;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ImageWallpaper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ImageWallpaper f$0;
    public /* synthetic */ Configuration f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaper imageWallpaper = this.f$0;
        Configuration configuration = this.f$1;
        boolean z = ImageWallpaper.DEBUG;
        try {
            if (imageWallpaper.mActiveEngine.isEmpty()) {
                return;
            }
            Iterator it = imageWallpaper.mActiveEngine.iterator();
            while (it.hasNext()) {
                ((ImageWallpaper.CanvasEngine) it.next()).mEngineExt.onConfigurationChanged(configuration);
            }
        } catch (ConcurrentModificationException e) {
            Log.w("ImageWallpaper", "onConfigurationChanged ConcurrentModificationException: " + e);
        }
    }
}
