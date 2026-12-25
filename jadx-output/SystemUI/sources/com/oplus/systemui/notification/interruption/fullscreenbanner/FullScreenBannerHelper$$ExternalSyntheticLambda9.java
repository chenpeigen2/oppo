package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.content.Intent;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ FullScreenBannerHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
        fullScreenBannerHelper.getClass();
        Intent intent = new Intent("oplus.intent.action.CANCEL_NOTIFICAITON");
        intent.setPackage(fullScreenBannerHelper.mContext.getPackageName());
        fullScreenBannerHelper.mContext.sendBroadcast(intent);
    }
}
