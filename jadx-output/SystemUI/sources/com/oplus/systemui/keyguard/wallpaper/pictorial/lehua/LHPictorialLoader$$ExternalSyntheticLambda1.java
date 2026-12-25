package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class LHPictorialLoader$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ LHPictorialLoader f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ PictorialMediator f$4;

    @Override // java.lang.Runnable
    public final void run() {
        LHPictorialLoader lHPictorialLoader = this.f$0;
        Uri uri = this.f$1;
        String str = this.f$2;
        Context context = this.f$3;
        PictorialMediator pictorialMediator = this.f$4;
        lHPictorialLoader.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268470272);
        intent.putExtra("user_wallpaper_uri", uri.toString());
        intent.setAction(str + ".action.PICTORIAL_CAROUSEL");
        intent.setClassName(str, str + ".ui.carousel.PictorialCarouselActivity");
        try {
            pictorialMediator.getContext().startActivity(intent, ActivityOptions.makeCustomAnimation(context, 0, 0).toBundle());
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d(lHPictorialLoader.TAG, "showWallpaperAddRotaDialog start activity Exception:" + e.getMessage());
            }
        }
    }
}
