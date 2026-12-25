package com.oplus.systemui.keyguard.wallpaper.pictorial.taboola;

import android.graphics.drawable.Drawable;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TbPictorialLoader$$ExternalSyntheticLambda0 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TbPictorialLoader f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ TbPictorialLoader$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        switch (this.$r8$classId) {
            case 0:
                TbPictorialLoader tbPictorialLoader = this.f$0;
                boolean z = this.f$1;
                StringBuilder sb = new StringBuilder("preloadNextWallpaper, isLoadSuccess = ");
                sb.append(drawable != null);
                sb.append(", request = ");
                sb.append(wallpaperLoadRequest.getCacheKey());
                sb.append(", mEnable = ");
                UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", isLockScreen = ", "TbPictorialLoader", sb, tbPictorialLoader.mEnable, z);
                if (drawable != null) {
                    if (tbPictorialLoader.mEnable || !z) {
                        TbPictorialLoader$$ExternalSyntheticLambda3 tbPictorialLoader$$ExternalSyntheticLambda3 = new TbPictorialLoader$$ExternalSyntheticLambda3();
                        tbPictorialLoader$$ExternalSyntheticLambda3.f$0 = tbPictorialLoader;
                        tbPictorialLoader$$ExternalSyntheticLambda3.f$1 = z;
                        tbPictorialLoader$$ExternalSyntheticLambda3.f$2 = wallpaperLoadRequest;
                        tbPictorialLoader$$ExternalSyntheticLambda3.f$3 = drawable;
                        VarHandle.storeStoreFence();
                        SystemUIThreadUtil.runOnUiThread(tbPictorialLoader$$ExternalSyntheticLambda3);
                        break;
                    }
                }
                break;
            default:
                TbPictorialLoader tbPictorialLoader2 = this.f$0;
                boolean z2 = this.f$1;
                if (drawable != null) {
                    if (!tbPictorialLoader2.mEnable && z2) {
                        KgdLogUtil.i("TbPictorialLoader", "asyncUpdateWallpaper mEnable is false and is in lock screen, key is" + wallpaperLoadRequest.getCacheKey());
                        break;
                    }
                } else {
                    KgdLogUtil.i("TbPictorialLoader", "asyncUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
                    break;
                }
                break;
        }
    }
}
