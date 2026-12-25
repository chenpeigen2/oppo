package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Interpolator;
import android.widget.EditText;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda3 implements FullScreenBanner.ReplySendListener {
    public /* synthetic */ FullScreenBannerHelper f$0;
    public /* synthetic */ Context f$1;

    public final void onSend(EditText editText) throws PendingIntent.CanceledException {
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        Context context = this.f$1;
        Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
        Bundle bundle = new Bundle();
        bundle.putString(fullScreenBannerHelper.mRemoteInput.getResultKey(), editText.getText().toString());
        Intent intentAddFlags = new Intent().addFlags(268435456);
        RemoteInput.addResultsToIntent(fullScreenBannerHelper.mRemoteInputs, intentAddFlags, bundle);
        try {
            fullScreenBannerHelper.mPendingIntent.send(context, 0, intentAddFlags);
        } catch (PendingIntent.CanceledException e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Unable to send remote input result" + e.getMessage(), e);
        }
        fullScreenBannerHelper.closeRemoteInputs();
        fullScreenBannerHelper.updateFullBanner(context, false);
        fullScreenBannerHelper.hideBanner(new Runnable[0]);
    }
}
