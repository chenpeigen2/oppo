package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.keyguard.settings.proxy.KeyguardSettingRecoveryProxy;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialPreloadHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialPreloadHelper extends OplusPictorialPreloadHelper {
    public boolean mClickEntryClicked;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialPreloadHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final boolean needUpdatePreloadViewAtFirst(PictorialMediator pictorialMediator) {
        return true;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final void onClickEntry() {
        this.mClickEntryClicked = true;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialPreloadHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final PictorialWallpaperInfo onWallpaperChange(Context context, ImageView imageView, PictorialWallpaperHelper pictorialWallpaperHelper) {
        Drawable preloadWallpaper = pictorialWallpaperHelper.getPreloadWallpaper();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("onWallpaperChange drawable = ");
            sb.append(preloadWallpaper != null);
            KgdLogUtil.d("PictorialPreloadHelper(HK)", sb.toString());
        }
        if (preloadWallpaper != null) {
            imageView.setImageDrawable(preloadWallpaper);
        } else {
            imageView.setImageDrawable(context.getDrawable(R.drawable.vertical_pictorial_activate));
        }
        this.mPreloadViewLoadSuccessed = preloadWallpaper != null;
        return pictorialWallpaperHelper.getPreloadWallpaperInfo();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialPreloadHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final void updatePictorialSlidePageIntent(Intent intent, Context context, PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (this.mClickEntryClicked) {
            intent.setData(Uri.parse("hkmagazine://home"));
        } else {
            PictorialAppData pictorialAppData = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialAppData();
            if (pictorialAppData != null) {
                intent.setClassName(pictorialAppData.getPictorialAppPackage(), pictorialAppData.getPictorialSlideClassName());
                intent.setAction(pictorialAppData.getPictorialSlideAction());
            }
            if (pictorialWallpaperInfo != null) {
                intent.putExtra("imageId", pictorialWallpaperInfo.getImageId());
            }
        }
        this.mClickEntryClicked = false;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialPreloadHelper(HK)", "resetTipsTime");
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(KeyguardSettingRecoveryProxy.HK_TIP, 0).edit();
        editorEdit.putLong(KeyguardSettingRecoveryProxy.HK_TIP_PRE_TIME, System.currentTimeMillis());
        editorEdit.apply();
    }
}
