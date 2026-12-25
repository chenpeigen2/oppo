package com.oplus.systemui.utils;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class WallpaperUtilKt {
    private static final String FEATURE_SEPARATE_WALLPAPER_FOR_MULTI_DISPLAY = "oplus.software.wallpaper.separate_wallpaper_for_multi_display";
    private static final String TAG = "WallpaperUtil";
    private static final Lazy isMTKPlatform$delegate = LazyKt__LazyJVMKt.lazy(new WallpaperUtilKt$$ExternalSyntheticLambda0());

    public static final boolean getSupportSeparateWallpaper() {
        return OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_SEPARATE_WALLPAPER_FOR_MULTI_DISPLAY);
    }

    public static final boolean isMTKPlatform() {
        return ((Boolean) isMTKPlatform$delegate.getValue()).booleanValue();
    }

    public static final Rect peekWallpaperDimensions(Context context, WallpaperManager wallpaperManager, int i, int i2, int i3) throws IOException {
        int i4;
        Rect rect;
        if ((131072 & i) != 0) {
            i4 = (-131073) & i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i4, "peekWallpaperDimensions COTA update dim source=", "WallpaperUtil-->", "SystemUi--Wallpaper");
            }
        } else {
            i4 = i;
        }
        ParcelFileDescriptor wallpaperFile = wallpaperManager.getWallpaperFile(i4 | i3, i2);
        Rect rect2 = null;
        if (wallpaperFile != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(wallpaperFile.getFileDescriptor(), null, options);
                rect = new Rect(0, 0, options.outWidth, options.outHeight);
                CloseableKt.closeFinally(wallpaperFile, null);
            } finally {
            }
        } else {
            rect = null;
        }
        if (rect != null && rect.width() != 0 && rect.height() != 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("peekWallpaperDimensions source=", i, i2, " user=", " display=");
                sbM.append(i3);
                sbM.append(" dimen=");
                sbM.append(rect);
                Log.d("SystemUi--Wallpaper", "WallpaperUtil-->".concat(sbM.toString()));
            }
            return rect;
        }
        InputStream inputStreamOpenDefaultWallpaper = WallpaperManager.openDefaultWallpaper(context, i);
        if (inputStreamOpenDefaultWallpaper != null) {
            try {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenDefaultWallpaper, null, options2);
                rect2 = new Rect(0, 0, options2.outWidth, options2.outHeight);
            } finally {
                try {
                    inputStreamOpenDefaultWallpaper.close();
                } catch (IOException unused) {
                }
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "WallpaperUtil-->".concat("peekWallpaperDimensions from default, dimen=" + rect2));
        }
        return rect2;
    }
}
