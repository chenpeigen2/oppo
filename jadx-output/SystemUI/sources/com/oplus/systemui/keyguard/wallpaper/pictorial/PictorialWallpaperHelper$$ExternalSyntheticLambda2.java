package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PictorialWallpaperHelper$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PictorialWallpaperHelper$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                PictorialWallpaperHelper.$r8$lambda$63fJd0s_tT6l7eWJv_yJ0JDZAY0((PictorialWallpaperHelper) obj);
                break;
            default:
                PictorialWallpaperHelper pictorialWallpaperHelper = ((PictorialWallpaperHelper.AnonymousClass2) obj).this$0;
                if (!pictorialWallpaperHelper.mShouldUpdateUiWhenPanoramicAod) {
                    pictorialWallpaperHelper.updateAndFetchWallpaper("screen_off_p_aod", false);
                    break;
                }
                break;
        }
    }
}
