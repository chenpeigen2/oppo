package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RmPictorialLoader$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ Uri f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ PictorialMediator f$3;

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = this.f$0;
        String str = this.f$1;
        Context context = this.f$2;
        PictorialMediator pictorialMediator = this.f$3;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268470272);
        intent.putExtra("user_wallpaper_uri", uri.toString());
        intent.setAction(str + ".action.PICTORIAL_CAROUSEL");
        intent.setClassName(str, str + ".ui.carousel.PictorialCarouselActivity");
        try {
            pictorialMediator.getContext().startActivity(intent, ActivityOptions.makeCustomAnimation(context, 0, 0).toBundle());
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("RmPictorialLoader", "showWallpaperAddRotaDialog startActivity");
            }
        } catch (Exception e) {
            KgdLogUtil.i("RmPictorialLoader", "showWallpaperAddRotaDialog start activity Exception:" + e.getMessage());
        }
    }
}
