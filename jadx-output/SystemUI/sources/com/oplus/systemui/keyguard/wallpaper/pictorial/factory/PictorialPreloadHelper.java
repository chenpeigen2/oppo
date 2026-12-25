package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialPreloadHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface PictorialPreloadHelper {
    void dispatchPictorialPreloadViewLoad();

    default boolean isOnlyShowWallpaperOnLockScreen() {
        return this instanceof HKPictorialPreloadHelper;
    }

    boolean needUpdatePreloadViewAtFirst(PictorialMediator pictorialMediator);

    default void onClickEntry() {
    }

    PictorialWallpaperInfo onWallpaperChange(Context context, ImageView imageView, PictorialWallpaperHelper pictorialWallpaperHelper);

    void updatePictorialSlidePageIntent(Intent intent, Context context, PictorialWallpaperInfo pictorialWallpaperInfo);
}
